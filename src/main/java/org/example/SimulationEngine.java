package org.example;

import org.example.city.CityState;
import org.example.city.ICity;
import org.example.enums.ElementType;
import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InvalidPositionException;
import org.example.grid.Grid;
import org.example.grid.Cell;
import org.example.enums.PolicyType;
import org.example.policy.Policy;
import org.example.grid.element.ElementFactory;
import org.example.grid.element.ICityElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * System Controller GRASP del simulatore.
 *
 * SimulationEngine rappresenta il punto di ingresso principale
 * verso il Model per le operazioni della simulazione.
 *
 * Il Controller/UI deve comunicare con il Model attraverso questa classe,
 * senza manipolare direttamente City, Grid o CityState.
 */
public class SimulationEngine {

    /*
     * Città attualmente gestita dal motore.
     *
     * Non è final perché, quando verrà implementato il load,
     * la città corrente potrà essere sostituita.
     */
    private ICity city;

    /*
     * Factory utilizzata per creare gli elementi urbani.
     */
    private final ElementFactory elementFactory;

    /*
     * Observer interessati ai cambiamenti dello stato della città.
     *
     * La loro gestione verrà completata nella Fase D.
     */
    private final List<ICityObserver> observers;
    /*
     * Effetti complessivi prodotti dagli elementi
     * durante il tick corrente.
     *
     * Vengono azzerati all'inizio di ogni advanceTick().
     */
    private int tickBudgetDelta;
    private int tickPopulationDelta;
    private int tickPollutionDelta;
    private int tickHappinessDelta;

    /**
     * Costruisce il SimulationEngine.
     *
     * @param city città iniziale da gestire
     * @param elementFactory factory degli elementi urbani
     *
     * @throws NullPointerException se city o elementFactory sono null
     */
    public SimulationEngine(
            ICity city,
            ElementFactory elementFactory
    ) {
        this.city = Objects.requireNonNull(
                city,
                "city must not be null"
        );

        this.elementFactory = Objects.requireNonNull(
                elementFactory,
                "elementFactory must not be null"
        );

        this.observers = new ArrayList<>();
    }

    /**
     * Crea e posiziona un nuovo elemento nella griglia.
     *
     * Se il placement viene completato correttamente,
     * vengono applicati al CityState gli effetti iniziali
     * dell'elemento.
     *
     * @param x coordinata x della cella
     * @param y coordinata y della cella
     * @param type tipo di elemento da costruire
     *
     * @throws InvalidPositionException
     *         se la posizione non appartiene alla griglia
     *
     * @throws CellAlreadyOccupiedException
     *         se la cella contiene già un elemento
     *
     * @throws NullPointerException
     *         se type è null
     */
    public void placeElement(
            int x,
            int y,
            ElementType type
    ) throws InvalidPositionException, CellAlreadyOccupiedException {

        // La creazione dell'elemento è delegata alla Factory.
        ICityElement element = elementFactory.create(type);

        Grid grid = city.getGrid();

        /*
         * Prima tentiamo il placement.
         *
         * Se Grid.placeElement(...) lancia un'eccezione,
         * il metodo termina qui e CityState NON viene modificato.
         */
        grid.placeElement(x, y, element);

        /*
         * Il placement è riuscito:
         * possiamo applicare gli effetti iniziali dell'elemento.
         */
        CityState cityState = city.getCityState();

        cityState.applyBudgetDelta(
                -element.getBaseCost() //- perchè il metodo restituisce +40 ma quando viene posizionato l'oggetto il budget deve diminuire
        );

        cityState.applyPopulationDelta(
                element.getBasePopulation()
        );

        cityState.applyPollutionDelta(
                element.getBasePollution()
        );

        cityState.applyHappinessDelta(
                element.getBaseHappiness()
        );
    }

    /**
     * Aggiunge agli effetti complessivi del tick
     * il contributo periodico di un CityElement.
     *
     * Il CityState non viene modificato direttamente:
     * vengono aggiornati solamente gli accumulatori.
     *
     * @param element elemento di cui considerare gli effetti periodici
     */
    private void computeElementContribution(ICityElement element) {

        tickBudgetDelta += element.getBudgetDelta();

        tickPopulationDelta += element.getPopulationDelta();

        tickPollutionDelta += element.getPollutionDelta();

        tickHappinessDelta += element.getHappinessDelta();
    }

    /**
     * Avanza la simulazione di una unità temporale.
     *
     * Ad ogni tick:
     * 1. vengono azzerati gli effetti accumulati;
     * 2. vengono analizzate tutte le celle occupate;
     * 3. vengono calcolati gli effetti complessivi degli elementi;
     * 4. gli effetti vengono applicati al CityState;
     * 5. currentTick viene incrementato di uno.
     */
    public void advanceTick() {

        /*
         * Ogni tick parte da zero.
         *
         * Senza questo reset, gli effetti del tick precedente
         * verrebbero conteggiati nuovamente.
         */
        tickBudgetDelta = 0;
        tickPopulationDelta = 0;
        tickPollutionDelta = 0;
        tickHappinessDelta = 0;

        /*
         * Analizziamo tutte le celle occupate della Grid.
         *
         * Per ora utilizziamo solamente l'elemento contenuto.
         * Al punto 16 useremo anche x e y della Cell
         * per implementare la regola della PowerPlant.
         */
        for (Cell cell : city.getGrid().getOccupiedCells()) {

            ICityElement element = cell.getElement();

            /*
             * Prima raccogliamo normalmente tutti gli effetti
             * prodotti dall'elemento.
             */
            computeElementContribution(element);

            /*
             * Un Residential senza una PowerPlant vicina
             * non può crescere.
             *
             * Viene quindi annullato solamente il suo
             * populationDelta.
             *
             * Gli eventuali altri effetti dell'elemento
             * rimangono invece validi.
             */
            if (element.getType() == ElementType.RESIDENTIAL
                    && !hasPowerPlantNearby(cell.getX(), cell.getY())
                    && element.getPopulationDelta() > 0) {

                tickPopulationDelta -= element.getPopulationDelta();
            }
        }

        /*
         * Recuperiamo la Strategy attualmente attiva.
         *
         * City garantisce sempre una Policy valida:
         * quando non è attiva una vera ordinanza viene usata NonePolicy.
         */
        Policy activePolicy = city.getActivePolicy();

        /*
         * La Policy modifica dinamicamente gli effetti complessivi
         * prodotti dagli elementi durante il tick.
         */
        tickBudgetDelta =
                activePolicy.modifyBudgetDelta(tickBudgetDelta);

        tickPopulationDelta =
                activePolicy.modifyPopulationDelta(tickPopulationDelta);

        tickPollutionDelta =
                activePolicy.modifyPollutionDelta(tickPollutionDelta);

        tickHappinessDelta =
                activePolicy.modifyHappinessDelta(tickHappinessDelta);

        /*
         * Applichiamo al CityState i risultati finali,
         * dopo l'intervento della Strategy.
         */
        CityState cityState = city.getCityState();

        cityState.applyBudgetDelta(tickBudgetDelta);
        cityState.applyPopulationDelta(tickPopulationDelta);
        cityState.applyPollutionDelta(tickPollutionDelta);
        cityState.applyHappinessDelta(tickHappinessDelta);

        /*
         * Il tick è completato.
         */
        cityState.applyTickDelta(1);
    }

    /**
     * Verifica se nelle celle vicine alla posizione indicata
     * è presente almeno una PowerPlant.
     *
     * Le coordinate ricevute provengono da una Cell già
     * contenuta nella Grid, quindi una InvalidPositionException
     * indicherebbe uno stato interno incoerente del sistema.
     *
     * @param x coordinata x della cella
     * @param y coordinata y della cella
     *
     * @return true se almeno una PowerPlant è presente
     *         nelle celle vicine, false altrimenti
     */
    private boolean hasPowerPlantNearby(int x, int y) {

        try {

            for (ICityElement nearbyElement :
                    city.getGrid().getNearbyElements(x, y)) {

                if (nearbyElement.getType() == ElementType.POWER_PLANT) {
                    return true;
                }
            }

            return false;

        } catch (InvalidPositionException e) {

            throw new IllegalStateException(
                    "A cell belonging to the grid has invalid coordinates",
                    e
            );
        }
    }

    /**
     * Cambia la Policy attiva della città.
     *
     * SimulationEngine funge da System Controller:
     * delega a City la responsabilità di sostituire
     * la Strategy attualmente attiva.
     *
     * @param type tipo della nuova Policy
     *
     * @throws NullPointerException se type è null
     */
    public void switchPolicyTo(PolicyType type) {
        city.switchPolicyTo(type);
    }
}