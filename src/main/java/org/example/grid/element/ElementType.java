package org.example.grid.element;

public enum ElementType {

    //Costanti dell'enum in forma: COSTANTE("DISPLAY_NAME")
    RESIDENTIAL("Residential House"),
    INDUSTRIAL("Industrial Factory"),
    COMMERCIAL("Commercial Shop"),
    PARK("Park"),
    ROAD("Road"),
    POWER_PLANT("Power Plant");

    //Il campo "displayName" rappresenta il nome "USER-FRIENDLY". Esso non è accessibile
    //da fuori l'enum se non col metodo GETTER getName() (private) e non è modificabile in esecuzione (final)
    private final String displayName;

    //Ogni costante dell'enum viene trattata come un oggetto il cui costruttore è:
    ElementType(String displayName) {
        this.displayName = displayName;
    }
    //In tal modo è possibile attribuire a ciascuna costante dell'enum uno o più campi diversi
    //(in questo caso "displayName")

    //Metodo GETTER per ricevere in output la String "displayName"
    public String getName() {
        return this.displayName;
    }

    //NOTA: essendo il displayName dipendente dal TIPO di CityElement e non dalla singola istanza
    //è coerente che la responsabilità di avere e fornire i displayName sia data all'enum stesso
    //(in quanto contenitore di tutti i TIPI) e non ai singoli oggetti CityElement.
}