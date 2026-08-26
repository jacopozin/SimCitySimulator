# SimCitySimulator

# Introduzione

SimCitySimulator è un simulation engine attraverso cui l'utente gestisce una città ed i suoi bisogni, usando politiche 
mirate ed edifici/infrastrutture piazzabili in una tabella/griglia bidimensionale, la quale avanza nel tempo. Questi elementi
influenzano la griglia e l'obbiettivo principale è monitorare i parametri della città, ovvero budget, population, 
happiness, pollution, attraverso la desktop GUI

---

## 2. Installazione

### 2.1. Prerequisiti

Il progetto è un semplice Maven project e viene configurato attraverso il `pom.xml`. Servirà avere installato
localmente i seguenti:

| Requisiti                  | Note                                                                                                                                                                 |
|----------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Java Development Kit (JDK) | Usare la versione dichiarata dal progetto (vedi Sezione 2.2). Un JDK compatibile con JavaFX o più recente deve essere installato e selezionato come SDK del progetto |
| Apache Maven               | Qualsiasi versione 3.x recente. Usato per trovare le dipendenze dichiarate in `pom.xml` (JavaFX, Jackson, JUnit 5, Mockito)                                          |
| IDE                        | IntelliJ IDEA è il modo più semplice per eseguire il progetto, dato che si occuperà in maniera automatica della configurazione                                       |

> **Nota:** Dato che non vengono usati `<build>` plugins, eseguire l'applicazione direttamente da terminale con un
> singolo comando "mvn run" non è supportato. E' consigliato eseguire il progetto con un IDE (2.3), o seguire le 
> indicazioni per l'esecuzione da terminale riportare sotto (2.4)

### 2.2. Versionamento

| Componente                     | Versione specificata in `pom.xml` | Note                                                                                  |
|--------------------------------|-----------------------------------|---------------------------------------------------------------------------------------|
| Java                           | 26                                | https://jdk.java.net/26/                                                              |
| Apache Maven                   | 3.9+                              | Versione più recente e compatibile con Java 26 JVM è Maven 3.9.16                     |
| JavaFX                         | 26.0.1                            | GUI toolkit. Maven scaricherà l'artifact per il tuo sistema operativo automaticamente |
| Jackson Databind               | 2.20.0                            | Serializzazione JSON per i sistemi di save/load                                       |
| JUnit Jupiter                  | 5.14.4                            | Usato per tutti gli unit test in `src/test`                                           |
| Mockito (core + junit-jupiter) | 5.18.0                            | Usato negli unit test per emulare collaboratori                                       |


### 2.3. Consigliato: Esecuzione da IntelliJ IDEA

1. Clona o scarica il repository ed apri la cartella del progetto in in IntelliJ IDEA 
(File > Open… > seleziona cartella contenente `pom.xml`)
2. IntelliJ si occuperà di importare il progetto Maven, scaricando automaticamente le dipendenze dichiarate in `pom.xml`
3. Conferma che la versione dell'SDK del progetto (File > Project Structure > Project) combacia con la versione 
specificata nella Sezione 3
4. Apri `src/main/java/org/example/SimCitySimulator.java` ed esegui il metodo `main` 
(tasto destro > Run 'SimCitySimulator.main()')

Al lancio, una finestra chiamata "Sim City Simulator" verrà aperta con due opzioni: **New Game** e **Load Game**

### 2.4. Alternativa: Esecuzione da terminale

Questo progetto necessita di un manual classpath build:

```bash
# 1  Dalla root del progetto, compila e trova le dipendenze
mvn compile
mvn dependency:build-classpath -Dmdep.outputFile=cp.txt

# 2  Esegui l'app, mettendo i jars delle dipendenze trovate nel classpath
#    (per Linux e macOS usare ; invece di :)
java -cp "target/classes:$(cat cp.txt)" org.example.SimCitySimulator
```

---

## 3. Utilizzo

### 3.1 Usare l'applicazione

- **New Game** > la schermata di gioco appare
- **Load Game** > scegliere un file di salvataggio JSON per caricare una partita precedente
- Nella schermata di gioco, selezionare una cella (o inserire le coordinate) nella griglia, ed usare il dropdown per 
costruire uno degli elementi possibili (Residential, Industrial, Commercial, Park, Road, Power Plant). Il costo di 
costruzione viene sotratto al budget automaticamente
- Cambia Policy nell'interfaccia ed applica
- Avanza il tempo del simulation engine (simulation tick) con il bottone dedicato per vedere Budget, Population, 
Pollution e Happiness mutare
- I quattro bottoni **Show/Hide** permettono di mostrare o nascondere in tempo reale i grafici di Budget,
Population, Pollution e Happiness
- **Save Game** scrive l'attuale griglia e parametri della città su un file JSON locato e nominato da te. **Load Game**
  legge un file JSON precedentemente salvato



### 3.2. Eseguire i test automatici

Il progetto ha una test suite realizzata con JUnit 5 (city, grid, elements, policies, enums and the simulation engine),
che conta circa 200 unit test

E' consigliato eseguirla da IntelliJ, aprendo sul menù a destra Maven > Lifecycle > test

Per eseguirla da terminale:


```bash
mvn test
```
> **Nota:** E' necessario avere Maven installato sul sistema per utilizzare questo comando, consultare 2.2 per la
> versione appropriata

---


## 4. Principali funzioni da librerie esterne

Oltre alla libreria standard del JDK e ai tool di testing come JUnit e Mockito, il progetto si affida a due principali 
librerie:

### 4.1. JavaFX (`org.openjfx:javafx-controls`)

Usata in modo estensivo per costruire la dekstop GUI:

- `javafx.application.Application` / `Platform`: application lifecycle: `Application.launch(...)` inizializza l'UI, 
`Platform.exit()` la chiude nel close handler

- `javafx.scene.chart.LineChart`, `NumberAxis`, `XYChart`: usate per disegnare i grafici in real-time per le metriche
della città

- `javafx.scene.control` (`Button`, `Label`, `TextField`, `ScrollPane`): widget interattivi: ad esempio, un singolo
`Button` per cella nella griglia (usato sia per piazzare elementi che per rifletterne lo stato corrente) e campi
`TextField` per dimensione della griglia, locazione del salvataggio e nome del salvataggio

- `javafx.scene.control.ComboBox`: dropdown per selezionare il tipo di elemento da piazzare e per selezionare la
policy

- `javafx.scene.layout` (`BorderPane`, `GridPane`, `HBox`, `VBox`): container per le layout. `GridPane` viene usato per 
disegnare la griglia della città come una griglia di bottoni

- `javafx.stage.FileChooser`: finestre di dialogo native del sistema operativo usate per scegliere il file da cui
caricare una partita (`Load Game`) e dove salvarla (`Save Game`)

- `javafx.stage.Stage` e `javafx.scene.Scene`: gestione della finestra e delle scene: l'app ne presenta due
(menu principale e simulazione) e la navigazione avviene attraverso `SceneNavigator`

### 4.2. Jackson Databind (`com.fasterxml.jackson.core:jackson-databind`)

Usato esclusivamente nella layer di persistenza per implementare il sistema di salvataggio e caricamento:

- `ObjectMapper`: legge e scrive JSON file (`mapper.readTree(...)` per caricare, `mapper.writeValue(...)` per salvare)

- `ObjectNode` / `JsonNode`: construisce un albero JSON in memoria (dimensione della griglia e i parametri `CityState`: 
budget, population, happiness, pollution, currentTick) che viene poi scritto sul disco al salvataggio, e che puo' essere 
letto in un nuovo `CityState`/`Grid`/`City` al caricamento


### 4.3. Librerie di testing (non parte della running application)

- **JUnit Jupiter** (`org.junit.jupiter:junit-jupiter`): unit test attraverso annotation (`@Test`, assertions) per 
`City`, `CityState`, `Grid`, `Cell`, ciascun building/infrastructure type, ciascuna Policy, 
`ElementFactory`/`PolicyFactory` e `SimulationEngine`
- **Mockito** (`org.mockito:mockito-core`, `mockito-junit-jupiter`) — crea mock collaborators 
(ad esempio, mocked `ICity` o `ISaveLoadManager`) per unit test di `SimulationEngine` in isolamento

---

## 5. Principali API esterne utilizzate

Il progetto non chiama alcune network/web API. Qui per "external API" si intendono le API pubbliche fornite dalle due 
librerie esterne su cui il codice si basa

### 5.1. JavaFX Application/UI API

| API                                                                    | Usato per                                                                                     |
|------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------|
| `javafx.application.Application.launch(Class)`                         | Bootstrap per il JavaFX runtime ed inizializza `Bootstrap` come entry point dell'applicazione |
| `javafx.stage.Stage` / `Scene`                                         | Gestione della finestra e delle scene                                                         |
| `javafx.scene.layout.*` (`BorderPane`, `GridPane`, `VBox`)             | Layout dei menù e della griglia della città                                                   |
| `javafx.scene.control.*` (`Button`, `Label`, `TextArea`, `ScrollPane`) | Widget per input/output, incluso i bottoni interagibili della griglia                         |
| `javafx.animation.AnimationTimer`                                      | Callback usato per il main loop dell'applicazione                                             |
| `javafx.application.Platform.exit()`                                   | JavaFX runtime shutdown quando la finestra viene chiusa                                       |

### 5.2. Jackson Databind (JSON) API

| API                                              | Usato per                                                                                                   |
|--------------------------------------------------|-------------------------------------------------------------------------------------------------------------|
| `com.fasterxml.jackson.databind.ObjectMapper`    | Entry point per leggere/scrivere JSON: `createObjectNode()`, `writeValue(File, ...)`, `readTree(File)`.     |
| `com.fasterxml.jackson.databind.node.ObjectNode` | Costruisce il documento JSON che viene scritto al salvataggio parametro per parametro attraverso `put(...)` |
| `com.fasterxml.jackson.databind.JsonNode`        | Legge il documento JSON al caricamento, i valori vengono estratti con `get(field).asInt()`.                 |

### 5.3. Java SE API di nota

Alcune API della standard library sono usate deliberatamente e supportano l'applicazione:

- `java.util.function.Function`: usata in View/Controller (`Controller`, `IController`, `SimulationView`, `MenuView`)
per passare operazioni del model/view come callback funzionali tra layer, mantenendo View separato dalle classi concrete 
Controller/Model
- **Java records** (`Snapshot`, `CellData`, `TickContribution`, `GameSaveDTO`, `CellDTO`, `CityStateDTO`): classi helper
DTO (data transfer object) per portare informazione tra layer del sistema
- **Eccezioni** (`org.example.exceptions.*`) — `InvalidPositionException`, `CellAlreadyOccupiedException`, 
`InsufficientBudgetException`, `NoPowerPlantNearbyException`, `SaveLoadException`: usate per reinforzare le regole
descritte nel domain model

---

## 6. Strumenti IA utilizzati

Durante lo sviluppo di questo progetto sono stati utilizzati Claude e ChatGPT come supporto:

- **Generazione codice**: generazione di codice iniziale/boilerplate sul quale poi espandere ed integrare
- **Chiarimenti tecnici**: comprendere il funzionamento di alcune API di JavaFX e come integrarle correttamente 
nel progetto
- **Commenti nel codice**: generazione di commenti esplicativi nel codice e su alcune classi di test, per rendere più 
chiaro cosa ciascun test verifica