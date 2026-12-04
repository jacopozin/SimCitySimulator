
# SimCitySimulator

Simulatore urbano sviluppato in Java nell'ambito del corso di Software Engineering presso l'Università degli Studi di Padova, A.A. 2025/2026.

Il progetto consiste nella realizzazione di un motore di simulazione ispirato a SimCity, attraverso il quale l'utente può gestire lo sviluppo di una città, costruire edifici e infrastrutture, applicare politiche urbane e monitorare l'evoluzione dei principali indicatori della città.

## Obiettivi del progetto

- Progettazione e sviluppo di un'applicazione orientata agli oggetti.
- Applicazione dei principi di ingegneria del software.
- Utilizzo di design pattern e architetture modulari.
- Separazione tra logica applicativa e interfaccia grafica.
- Validazione del software mediante unit test e system test.

## Funzionalità principali

- Gestione di una griglia urbana 20 × 20.
- Posizionamento di edifici residenziali, commerciali e industriali.
- Costruzione di strade, parchi e centrali elettriche.
- Simulazione temporale attraverso un sistema basato su tick.
- Gestione del budget, della popolazione, dell'inquinamento e della felicità dei cittadini.
- Applicazione dinamica di politiche ambientali e industriali.
- Gestione dei vincoli di costruzione e delle interazioni tra gli elementi urbani.
- Visualizzazione dell'evoluzione degli indicatori mediante grafici dinamici.
- Salvataggio e caricamento dello stato della simulazione tramite file JSON.

## Tecnologie utilizzate

| Tecnologia | Utilizzo |
|---|---|
| Java 26 | Linguaggio di programmazione |
| JavaFX 26.0.1 | Interfaccia grafica desktop |
| Apache Maven | Build e gestione delle dipendenze |
| Jackson Databind | Serializzazione e deserializzazione JSON |
| JUnit 5 | Unit testing |
| Mockito | Testing isolato dei componenti |
| UML e PlantUML | Modellazione e progettazione software |
| Git e GitHub | Versionamento e collaborazione |
| IntelliJ IDEA | Ambiente di sviluppo |

## Architettura software

L'applicazione è organizzata secondo il pattern architetturale Model-View-Controller (MVC).

- **Model:** rappresentazione della città, della griglia, degli edifici, delle infrastrutture, delle politiche urbane e del motore di simulazione.
- **View:** interfaccia grafica JavaFX, gestione delle interazioni con l'utente e visualizzazione degli indicatori.
- **Controller:** coordinamento delle operazioni tra interfaccia grafica e logica applicativa.

La struttura del progetto utilizza interfacce, astrazioni e dependency injection per ridurre l'accoppiamento tra i componenti e facilitare la manutenzione e il testing.

## Design pattern

Nel progetto sono stati applicati diversi design pattern:

- **Factory:** creazione centralizzata degli elementi urbani e delle politiche.
- **Strategy:** modifica dinamica del comportamento della simulazione in funzione della politica attiva.
- **Observer:** aggiornamento dell'interfaccia grafica e dei grafici in seguito alle variazioni dello stato della città.

Sono inoltre utilizzati Data Transfer Object (DTO) e Java Records per il trasferimento dei dati tra i componenti e per la persistenza dello stato applicativo.

## Testing e validazione

Il progetto è accompagnato da una suite di test automatici e da una documentazione di system testing.

| Indicatore | Risultato |
|---|---:|
| Unit test eseguiti | 255 |
| Unit test superati | 255 |
| User stories | 12 |
| Acceptance criteria verificati | 77 |
| Acceptance criteria soddisfatti | 77 |

I risultati si riferiscono ai report della versione finale del progetto universitario.

I test verificano il comportamento delle principali componenti software, delle strutture dati, delle politiche urbane, del motore di simulazione e del sistema di persistenza.

## Installazione ed esecuzione

### Prerequisiti

- Java Development Kit (JDK) 26
- Apache Maven 3.9+
- IntelliJ IDEA (consigliato)

### Avvio dell'applicazione

1. Clonare la repository.
2. Aprire il progetto con IntelliJ IDEA.
3. Importare il progetto Maven e attendere il caricamento delle dipendenze.
4. Configurare il JDK 26.
5. Eseguire il metodo main della classe:

`src/main/java/org/example/SimCitySimulator.java`

### Esecuzione dei test

```bash
mvn test
```

## Documentazione

La documentazione della versione finale comprende:

- Manuale di installazione e utilizzo.
- Domain Model.
- Design Class Diagrams.
- System Sequence Diagrams.
- Internal Sequence Diagrams.
- Report di system testing.
- Report dei test automatici.

## Competenze sviluppate

- Programmazione orientata agli oggetti.
- Analisi dei requisiti software.
- Modellazione UML.
- Progettazione di architetture modulari.
- Applicazione dei design pattern.
- Sviluppo di interfacce grafiche.
- Persistenza e gestione dei dati.
- Software testing e validazione.
- Sviluppo collaborativo e versionamento del codice.

## Contesto accademico

Università degli Studi di Padova

Corso di laurea in Ingegneria Informatica

Software Engineering – A.A. 2025/2026

Progetto universitario sviluppato in gruppo.
