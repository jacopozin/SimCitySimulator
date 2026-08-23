package org.example.model.saving;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.example.model.city.City;
import org.example.model.city.CityState;
import org.example.model.city.ICity;

import org.example.exceptions.CellAlreadyOccupiedException;
import org.example.exceptions.InvalidPositionException;
import org.example.exceptions.SaveLoadException;

import org.example.model.grid.Cell;
import org.example.model.grid.Grid;

import org.example.model.grid.element.ElementFactory;
import org.example.model.grid.element.ICityElement;

import org.example.helpers.CellDTO;
import org.example.helpers.CityStateDTO;
import org.example.helpers.GameSaveDTO;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.databind.DeserializationFeature;

public final class SaveLoadManager implements ISaveLoadManager {

    private final ObjectMapper mapper;
    private final ElementFactory elementFactory;

    /**
     * Costruisce il manager del sistema di salvataggio/caricamento.
     *
     * @param elementFactory factory utilizzata durante il load
     *                       per ricostruire i CityElement concreti
     * @param mapper mapper Jackson utilizzato per il data binding JSON
     *
     * @throws NullPointerException se uno dei parametri è null
     */
    public SaveLoadManager(
            ElementFactory elementFactory,
            ObjectMapper mapper
    ) {
        this.elementFactory = Objects.requireNonNull(
                elementFactory,
                "elementFactory must not be null"
        );

        this.mapper = Objects.requireNonNull(
                mapper,
                "mapper must not be null"
        );
    }

    /**
     * Salva lo stato completo della City nel file indicato.
     *
     * Questo metodo si occupa solamente del filesystem:
     * la trasformazione City -> JSON è delegata a serializeCity().
     */
    @Override
    public void saveToFile(
            ICity city,
            String path
    ) throws SaveLoadException {

        Objects.requireNonNull(
                city,
                "city must not be null"
        );

        Objects.requireNonNull(
                path,
                "path must not be null"
        );

        if(!path.toLowerCase().endsWith(".json"))
        {
            throw new SaveLoadException("File is not .json", new InvalidPathException(path, "File is not .json"));
        }

        /*
         * Prima serializziamo interamente la City.
         *
         * Se la serializzazione fallisce, serializeCity()
         * genera SaveLoadException e nessun file viene scritto.
         */
        String json = serializeCity(city);

        try {

            /*
             * Files.writeString crea il file se non esiste
             * e sovrascrive il contenuto precedente se esiste.
             */
            Files.writeString(
                    Path.of(path),
                    json
            );

        } catch (InvalidPathException e) {

            throw new SaveLoadException(
                    "Invalid save path: " + path,
                    e
            );

        } catch (IOException e) {

            throw new SaveLoadException(
                    "Unable to write save file: " + path,
                    e
            );
        }
    }

    /**
     * Carica una City dal file indicato.
     *
     * Questo metodo si occupa solamente della lettura del file:
     * la ricostruzione JSON -> City è delegata a deserializeCity().
     */
    @Override
    public ICity loadFromFile(
            String path
    ) throws SaveLoadException {

        Objects.requireNonNull(
                path,
                "path must not be null"
        );

        if(!path.toLowerCase().endsWith(".json"))
        {
            throw new SaveLoadException("File is not .json", new InvalidPathException(path, "File is not .json"));
        }

        final String json;

        try {

            json = Files.readString(
                    Path.of(path)
            );

        } catch (InvalidPathException e) {

            throw new SaveLoadException(
                    "Invalid load path: " + path,
                    e
            );

        } catch (IOException e) {

            throw new SaveLoadException(
                    "Unable to read save file: " + path,
                    e
            );
        }

        /*
         * Se il file è stato letto correttamente,
         * deleghiamo la ricostruzione della City.
         */
        return deserializeCity(json);
    }

    /**
     * Converte una City nel corrispondente JSON.
     *
     * Non serializziamo direttamente City, Grid, Policy,
     * ICityElement ecc.
     *
     * Creiamo invece dei DTO contenenti esclusivamente
     * i dati necessari per ricostruire successivamente la città.
     */
    private String serializeCity(
            ICity city
    ) throws SaveLoadException {

        try {

            CityState cityState =
                    city.getCityState();

            Grid grid =
                    city.getGrid();

            /*
             * 1. Serializziamo lo stato numerico della città.
             */
            CityStateDTO cityStateDTO =
                    new CityStateDTO(
                            cityState.getBudget(),
                            cityState.getPopulation(),
                            cityState.getPollution(),
                            cityState.getHappiness(),
                            cityState.getCurrentTick()
                    );

            /*
             * 2. Serializziamo solamente le celle occupate.
             *
             * Non salviamo gli oggetti concreti Residential,
             * Industrial, Park, ecc.
             *
             * Salviamo solamente:
             *
             * x
             * y
             * ElementType
             */
            List<CellDTO> occupiedCells =
                    new ArrayList<>();

            for (Cell cell :
                    grid.getOccupiedCells()) {

                CellDTO cellDTO =
                        new CellDTO(
                                cell.getX(),
                                cell.getY(),
                                cell.getElement().getType()
                        );

                occupiedCells.add(cellDTO);
            }

            /*
             * 3. Creiamo il DTO root del salvataggio.
             */
            GameSaveDTO gameSave =
                    new GameSaveDTO(
                            cityStateDTO,
                            city.getActivePolicy().getType(),
                            occupiedCells
                    );

            /*
             * 4. Jackson esegue il data binding
             * GameSaveDTO -> JSON.
             */
            return mapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(gameSave);

        } catch (JsonProcessingException e) {

            /*
             * L'esterno non deve conoscere
             * JsonProcessingException/Jackson.
             */
            throw new SaveLoadException(
                    "Unable to serialize city state",
                    e
            );
        }
    }

    /**
     * Ricostruisce una City a partire dal JSON del salvataggio.
     *
     * La ricostruzione avviene in due fasi:
     *
     * 1. JSON -> GameSaveDTO
     * 2. GameSaveDTO -> oggetti del dominio
     */
    private ICity deserializeCity(
            String json
    ) throws SaveLoadException {

        final GameSaveDTO gameSave;

        /*
         * =====================================
         * FASE 1: JSON -> DTO
         * =====================================
         */
        try {

            gameSave = mapper
                    .readerFor(GameSaveDTO.class)

                    // Un campo obbligatorio mancante rende il save invalido.
                    .with(
                            DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES
                    )

                    // Un campo object esplicitamente null
                    // non deve essere accettato.
                    .with(
                            DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES
                    )

                    // Evita che "null" diventi automaticamente 0
                    // per i campi primitivi int.
                    .with(
                            DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES
                    )

                    // Gli enum devono essere salvati con il loro nome,
                    // non tramite valore numerico/ordinal.
                    .with(
                            DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS
                    )

                    .readValue(json);

        } catch (JsonProcessingException e) {

            /*
             * JSON sintatticamente errato,
             * enum non riconosciuto,
             * struttura incompatibile con GameSaveDTO, ecc.
             */
            throw new SaveLoadException(
                    "Save file has invalid or incomplete JSON data",
                    e
            );
        }

        /*
         * =====================================
         * FASE 2: DTO -> DOMAIN MODEL
         * =====================================
         */
        try {

            /*
             * Validazioni strutturali minime.
             *
             * I valori numerici vengono poi validati
             * direttamente dai costruttori del dominio.
             */
            if (gameSave == null) {
                throw new IllegalArgumentException(
                        "Save data must not be null"
                );
            }

            if (gameSave.cityState() == null) {
                throw new IllegalArgumentException(
                        "CityState data is missing"
                );
            }

            if (gameSave.activePolicyType() == null) {
                throw new IllegalArgumentException(
                        "Active policy type is missing"
                );
            }

            if (gameSave.occupiedCells() == null) {
                throw new IllegalArgumentException(
                        "Occupied cells data is missing"
                );
            }

            CityStateDTO stateDTO =
                    gameSave.cityState();

            /*
             * CityState valida già i propri invarianti.
             *
             * Per esempio valori negativi nel file
             * provocano IllegalArgumentException.
             */
            CityState cityState =
                    new CityState(
                            stateDTO.budget(),
                            stateDTO.population(),
                            stateDTO.pollution(),
                            stateDTO.happiness(),
                            stateDTO.currentTick()
                    );

            /*
             * La Grid ha dimensione fissa.
             *
             * Le dimensioni non vengono quindi salvate nel file:
             * durante il load viene sempre ricostruita
             * la Grid standard dell'applicazione.
             */
            Grid grid = new Grid();

            /*
             * Creiamo inizialmente una City normale.
             *
             * Il costruttore imposta NonePolicy.
             */
            City city =
                    new City(
                            cityState,
                            grid
                    );

            /*
             * Ripristiniamo poi la Policy realmente
             * presente nel salvataggio.
             *
             * City delega internamente la creazione
             * alla PolicyFactory.
             */
            city.switchPolicyTo(
                    gameSave.activePolicyType()
            );

            /*
             * Ricostruiamo gli elementi della Grid.
             */
            for (CellDTO cellDTO :
                    gameSave.occupiedCells()) {

                if (cellDTO == null) {
                    throw new IllegalArgumentException(
                            "Occupied cells must not contain null values"
                    );
                }

                if (cellDTO.type() == null) {
                    throw new IllegalArgumentException(
                            "Cell element type is missing"
                    );
                }

                /*
                 * Non istanziamo direttamente:
                 *
                 * new Residential()
                 * new Industrial()
                 * ...
                 *
                 * Ricostruiamo attraverso ElementFactory.
                 */
                ICityElement element =
                        elementFactory.create(
                                cellDTO.type()
                        );

                /*
                 * Grid si occupa di validare:
                 *
                 * - coordinate
                 * - eventuali celle duplicate
                 */
                grid.placeElement(
                        cellDTO.x(),
                        cellDTO.y(),
                        element
                );
            }

            return city;

        } catch (
                InvalidPositionException |
                CellAlreadyOccupiedException |
                IllegalArgumentException e
        ) {

            /*
             * Il JSON era leggibile, ma rappresentava
             * uno stato impossibile/inconsistente.
             *
             * Esempi:
             *
             * - valori negativi nel CityState
             * - dimensioni Grid non valide
             * - cella fuori dalla Grid
             * - due elementi nella stessa cella
             * - ElementType null
             * - PolicyType null
             */
            throw new SaveLoadException(
                    "Save file contains invalid or inconsistent simulation data",
                    e
            );
        }
    }
}