package org.example.model.simulationEngine;

import org.example.model.city.CityState;
import org.example.model.city.ICity;
import org.example.enums.ElementType;
import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InsufficientBudgetException;
import org.example.exceptions.InvalidPositionException;
import org.example.exceptions.SaveLoadException;
import org.example.model.grid.Grid;
import org.example.model.grid.Cell;
import org.example.enums.PolicyType;
import org.example.helpers.CellData;
import org.example.helpers.Snapshot;
import org.example.model.policy.Policy;
import org.example.model.grid.element.ElementFactory;
import org.example.model.grid.element.ICityElement;
import org.example.helpers.TickContribution;
import org.example.model.saving.ISaveLoadManager;
import org.example.view.ICityObserver;

import java.util.*;

/**
 * System Controller GRASP del simulatore. </br>
 *
 * SimulationEngine rappresenta il punto di ingresso principale verso il Model per le operazioni della simulazione. </br>
 *
 * Il Controller/UI deve comunicare con il Model attraverso questa classe, senza manipolare direttamente City, Grid o
 * CityState
 */
public class SimulationEngine implements ISimulationEngine {

    // Non final dato che la città corrente potrà essere sostituita durante il load
    private ICity city;
    private final ISaveLoadManager saveLoadManager;
    private final ElementFactory elementFactory;

    // Observer interessati ai cambiamenti dello stato della città. Abbiamo scelto un Set rispetto ad una List standard
    // in quanto così facendo evitiamo la possibilità di duplicazione degli observers all'interno
    private final Set<ICityObserver> observers;

    /**
     * Costruisce il SimulationEngine
     *
     * @param city città iniziale da gestire
     * @param saveLoadManager oggetto coordinatore del sistema di save e load
     * @param elementFactory factory degli elementi urbani
     *
     * @throws NullPointerException se city, saveLoadManager o elementFactory sono null
     */
    public SimulationEngine(ICity city, ISaveLoadManager saveLoadManager, ElementFactory elementFactory) {
        this.city = Objects.requireNonNull(
                city,
                "city must not be null"
        );

        this.saveLoadManager = Objects.requireNonNull(
                saveLoadManager,
                "saveLoadManager must not be null"
        );

        this.elementFactory = Objects.requireNonNull(
                elementFactory,
                "elementFactory must not be null"
        );

        // NOTA: la struttura dati LinkedHashSat, a differenza del HashSet, permette di mantenere l'ordine di iscrizione
        // degli observers (potrebbe essere utile in futuro)
        this.observers = new LinkedHashSet<>();
    }

    /**
     * Crea e posiziona un nuovo elemento nella griglia. </br>
     *
     * Se il placement viene completato correttamente, vengono applicati al CityState gli effetti iniziali dell'elemento
     *
     * @throws InvalidPositionException se la posizione non appartiene alla griglia
     * @throws CellAlreadyOccupiedException se la cella contiene già un elemento
     * @throws InsufficientBudgetException se il costo della struttura eccede il budget posseduto
     * @throws NullPointerException se type è null
     */
    @Override
    public void placeElement(int x, int y, ElementType type)
            throws InvalidPositionException, CellAlreadyOccupiedException, InsufficientBudgetException {

        ICityElement element = elementFactory.create(type);
        CityState cityState = city.getCityState();

        // Verifichiamo che il budget sia sufficiente
        // Budget insufficiente, allora il metodo termina lanciando un'eccezione checked senza modificare lo stato di City
        if (cityState.getBudget() < element.getBaseCost()) throw new InsufficientBudgetException();

        Grid grid = city.getGrid();

        // Se Grid.placeElement(...) lancia un'eccezione, il metodo termina qui e CityState NON viene modificato
        grid.placeElement(x, y, element);

        // - perchè il metodo restituisce +40 ma quando viene posizionato l'oggetto il budget deve diminuire
        cityState.applyBudgetDelta(
                -element.getBaseCost()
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

        // Notifichiamo il cambiamento delle metriche agli observers
        notifyObservers();

        CellData placed = new CellData(x, y, type);

        // Notifichiamo ANCHE il placement agli observers (il metodo sarà "no-op" solo per gli observers che non
        // implementano onElementPlaced)
        for (ICityObserver observer : observers) {
            observer.onElementPlaced(placed);
        }
    }

    /**
     * Aggiunge agli effetti complessivi del tick il contributo periodico di un CityElement. </br>
     *
     * Il metodo restituisce un DTO immutabile (record) contenente tutti i delta dell'elemento
     *
     * @param element elemento di cui considerare gli effetti periodici
     */
    private TickContribution computeElementContribution(ICityElement element) {
        return new TickContribution(element.getBudgetDelta(), element.getPopulationDelta(),
                element.getPollutionDelta(), element.getHappinessDelta()) ;
    }

    /**
     * Avanza la simulazione di una unità temporale. </br>
     *
     * Ad ogni tick:
     * <ol>
     *  <li> vengono azzerati gli effetti accumulati
     *  <li> vengono analizzate tutte le celle occupate
     *  <li> vengono calcolati gli effetti complessivi degli elementi
     *  <li> gli effetti vengono applicati al CityState
     *  <li> currentTick viene incrementato di uno
     * <ol>
     */
    @Override
    public void advanceTick() {

        // Ogni tick pare da 0
        int tickBudgetDelta = 0;
        int tickPopulationDelta = 0;
        int tickPollutionDelta = 0;
        int tickHappinessDelta = 0;

        for (Cell cell : city.getGrid().getOccupiedCells()) {

            ICityElement element = cell.getElement();

            // Raccogliamo normalmente tutti gli effetti prodotti dall'elemento
            TickContribution contribution = computeElementContribution(element);

            tickBudgetDelta += contribution.budgetContribution();
            tickPopulationDelta += contribution.populationContribution();
            tickPollutionDelta += contribution.pollutionContribution();
            tickHappinessDelta += contribution.happinessContribution();

            /*
             * Un Residential senza una PowerPlant vicina non può crescere.
             *
             * Viene quindi annullato solamente il suo populationDelta.
             *
             * Gli eventuali altri effetti dell'elemento rimangono invece validi
             */
            if (element.getType() == ElementType.RESIDENTIAL
                    && !hasPowerPlantNearby(cell.getX(), cell.getY())
                    && element.getPopulationDelta() > 0) {

                tickPopulationDelta -= element.getPopulationDelta();
            }
        }

        /*
         * Recuperiamo la Policy attualmente attiva.
         *
         * City garantisce sempre una Policy valida: quando non vi è una attiva, viene usata NonePolicy
         */
        Policy activePolicy = city.getActivePolicy();

        // La Policy modifica dinamicamente gli effetti complessivi prodotti dagli elementi durante il tick.
        tickBudgetDelta = activePolicy.modifyBudgetDelta(tickBudgetDelta);
        tickPopulationDelta = activePolicy.modifyPopulationDelta(tickPopulationDelta);
        tickPollutionDelta = activePolicy.modifyPollutionDelta(tickPollutionDelta);
        tickHappinessDelta = activePolicy.modifyHappinessDelta(tickHappinessDelta);

        // Applichiamo al CityState i risultati finali
        CityState cityState = city.getCityState();

        cityState.applyBudgetDelta(tickBudgetDelta);
        cityState.applyPopulationDelta(tickPopulationDelta);
        cityState.applyPollutionDelta(tickPollutionDelta);
        cityState.applyHappinessDelta(tickHappinessDelta);

        // Il tick è completato
        cityState.incrementTick();

        // Notifichiamo il cambiamento delle metriche agli observers
        notifyObservers();
    }

    /**
     * Verifica se nelle celle vicine alla posizione indicata è presente almeno una PowerPlant
     *
     * Le coordinate ricevute provengono da una Cell già contenuta nella Grid, quindi una InvalidPositionException
     * indicherebbe uno stato interno incoerente del sistema
     *
     * @return true se almeno una PowerPlant è presente nelle celle vicine, false altrimenti
     */
    private boolean hasPowerPlantNearby(int x, int y) {

        try {
            for (ICityElement nearbyElement : city.getGrid().getNearbyElements(x, y)) {
                if (nearbyElement.getType() == ElementType.POWER_PLANT) {
                    return true;
                }
            }

            return false;
        } catch (InvalidPositionException e) {
            throw new IllegalStateException("A cell belonging to the grid has invalid coordinates", e);
        }
    }

    /**
     * Cambia la Policy attiva della città.
     *
     * SimulationEngine delega a City la responsabilità di sostituire la Policy attualmente attiva
     *
     * @throws NullPointerException se type è null
     */
    @Override
    public void switchPolicyTo(PolicyType type) {
        city.switchPolicyTo(type);

        // Notifichiamo gli observers del cambio di policy
        notifyObservers();
    }

    /**
     * Usato dal metodo notify() per implementare il sistema di notifiche "pull"
     * @return lo Snapshot attuale, ossia la collezione (record) di tutti i parametri della città
     */
    @Override
    public Snapshot getSnapshot() {
        return new Snapshot(city.getCityState().getBudget(),  //budget
                            city.getCityState().getPopulation(),  //population
                            city.getCityState().getPollution(),  //pollution
                            city.getCityState().getHappiness(),  //happiness
                            city.getCityState().getCurrentTick(),  //currentTick
                            city.getActivePolicy().getType());  //activePolicyType
    }

    /**
     * Serve per implementare il sistema di notifica "push" del sistema di load (durante il load la View deve essere
     * caricata delle celle riempite in precedenza)
     * @return la lista dei DTO (records) CellData, che contengono tutte le informazioni (View-friendly) riguardanti la
     * cella della griglia.
     */
    @Override
    public List<CellData> getOccupiedCellsData() {

        List<CellData> result = new ArrayList<>() ;
        for (Cell cell : city.getGrid().getOccupiedCells()) {
            CellData temp = new CellData(cell.getX(), cell.getY(), cell.getElement().getType());
            result.add(temp);
        }
        return result;
    }

    /**
     * Notifica gli observers iscritti che i parametri della città sono cambiati (non necessariamente a causa di un
     * placement)
     */
    @Override
    public void notifyObservers() {
        Snapshot snapshot = getSnapshot();
        for (ICityObserver observer : observers) {
            observer.update(snapshot);
        }
    }

    /**
     * Registra un nuovo observer
     */
    @Override
    public void registerObserver(ICityObserver observer) {
        Objects.requireNonNull(observer, "observer must not be null");
        observers.add(observer);
    }

    /**
     * Rimuove dalla lista degli iscritti un observer
     */
    @Override
    public void removeObserver(ICityObserver observer) {
        observers.remove(observer);
    }

    // NOTA: I prossimi due metodi (save e load) PROPAGANO L'ECCEZIONE SaveLoadException, che il controller poi gestirà
    // insieme alla View per far visualizzare un messaggio di warning.

    /**
     * Salva lo stato attuale della città su un file JSON
     * @throws SaveLoadException eccezione propagata
     */
    @Override
    public void save(String path) throws SaveLoadException {
        saveLoadManager.saveToFile(this.city, path);
    }

    // NOTA: il controller, chiamando il load, dovrà anche ricevere la lista di celle occupate
    // (tramite getOccupiedCellsData) da restituire alla View per ripopolare il grafico della griglia

    /**
     * Carica una partita da un file JSON (viene deserializzato solo l'oggetto City)
     * @throws SaveLoadException eccezione propagata
     */
    @Override
    public void load(String path) throws SaveLoadException {
        this.city = saveLoadManager.loadFromFile(path);

        // Dopo il load (qualora non abbia lanciato eccezioni) notifichiamo agli observers che
        // "il load è avvenuto con successo"
        for(ICityObserver observer : observers) {
            observer.onGameLoaded();
        }

        // Successivamente, notifichiamo gli observers anche del nuovo stato della simulazione (metriche)
        notifyObservers();
    }
}