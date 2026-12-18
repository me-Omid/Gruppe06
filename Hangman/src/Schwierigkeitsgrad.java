/**
 * Schwierigkeitsstufen des Spiels.
 *
 * anzahlVorgaben = Anzahl der Buchstaben, die zu Rundenbeginn bereits
 * aufgedeckt sind (je schwerer, desto weniger Hilfe).
 */
public enum Schwierigkeitsgrad {

    EASY("Easy", 2),
    MEDIUM("Medium", 1),
    HARD("Hard", 0);

    private final String bezeichnung;
    private final int anzahlVorgaben;

    Schwierigkeitsgrad(String bezeichnung, int anzahlVorgaben) {
        this.bezeichnung = bezeichnung;
        this.anzahlVorgaben = anzahlVorgaben;
    }

    /** Liefert die Anzahl der zu Beginn aufgedeckten Buchstaben. */
    public int gibAnzahlVorgaben() {
        return anzahlVorgaben;
    }

    /** Liefert den lesbaren Namen (fuer die Buttons der Levelauswahl). */
    public String gibBezeichnung() {
        return bezeichnung;
    }
}
