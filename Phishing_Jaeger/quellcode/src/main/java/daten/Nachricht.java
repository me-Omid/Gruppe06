package daten;

import logik.Antwort;
import logik.Schwierigkeitsgrad;

/**
 * Stellt eine einzelne Nachricht im Spiel dar.
 * Eine Nachricht enthält den Absender, den Betreff,
 * den Inhalt, die richtige Lösung, eine Erklärung
 * und den zugehörigen Schwierigkeitsgrad.
 *
 * @see Antwort
 * @see Schwierigkeitsgrad
 */
public class Nachricht {

    /**
     * Absender der Nachricht.
     */
    private String absender;

    /**
     * Betreff der Nachricht.
     */
    private String betreff;

    /**
     * Textinhalt der Nachricht.
     */
    private String inhalt;

    /**
     * Richtige Einstufung der Nachricht als Echt oder Betrug.
     */
    private Antwort loesung;

    /**
     * Erklärung zur richtigen Einstufung der Nachricht.
     */
    private String erklaerung;

    /**
     * Schwierigkeitsgrad der Nachricht.
     */
    private Schwierigkeitsgrad schwierigkeitsgrad;

    /**
     * Gibt den Absender der Nachricht zurück.
     *
     * @return der Absender
     */
    public String getAbsender() {
        return absender;
    }

    /**
     * Gibt den Betreff der Nachricht zurück.
     *
     * @return der Betreff
     */
    public String getBetreff() {
        return betreff;
    }

    /**
     * Gibt den Textinhalt der Nachricht zurück.
     *
     * @return der vollständige Nachrichtentext
     */
    public String getInhalt() {
        return inhalt;
    }

    /**
     * Gibt die richtige Einstufung der Nachricht zurück.
     *
     * @return die richtige Lösung
     */
    public Antwort getLoesung() {
        return loesung;
    }

    /**
     * Gibt die Erklärung zur richtigen Lösung zurück.
     *
     * @return die Erklärung zur Einstufung der Nachricht
     */
    public String getErklaerung() {
        return erklaerung;
    }

    /**
     * Gibt den Schwierigkeitsgrad der Nachricht zurück.
     *
     * @return der zugehörige Schwierigkeitsgrad
     */
    public Schwierigkeitsgrad getSchwierigkeitsgrad() {
        return schwierigkeitsgrad;
    }

    /**
     * Erstellt eine neue Nachricht mit den angegebenen Daten.
     *
     * @param absender der Absender der Nachricht
     * @param betreff der Betreff der Nachricht
     * @param inhalt der Textinhalt der Nachricht
     * @param loesung die richtige Einstufung der Nachricht
     * @param erklaerung die Erklärung zur richtigen Lösung
     * @param schwierigkeitsgrad der Schwierigkeitsgrad der Nachricht
     */
    public Nachricht(String absender,
                     String betreff,
                     String inhalt,
                     Antwort loesung,
                     String erklaerung,
                     Schwierigkeitsgrad schwierigkeitsgrad) {

        this.absender = absender;
        this.betreff = betreff;
        this.inhalt = inhalt;
        this.loesung = loesung;
        this.erklaerung = erklaerung;
        this.schwierigkeitsgrad = schwierigkeitsgrad;
    }
}
