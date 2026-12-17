package logik;

/**
 * Definiert die drei Schwierigkeitsgrade des Spiels.
 * Jeder Schwierigkeitsgrad legt fest, wie viele Sekunden
 * dem Spieler pro Nachricht zur Verfügung stehen.
 */
public enum Schwierigkeitsgrad {

    /**
     * Leichte Stufe mit 20 Sekunden pro Nachricht.
     */
    LEICHT(20),

    /**
     * Mittlere Stufe mit 15 Sekunden pro Nachricht.
     */
    MITTEL(15),

    /**
     * Schwere Stufe mit 10 Sekunden pro Nachricht.
     */
    SCHWER(10);

    /**
     * Verfügbare Zeit pro Nachricht in Sekunden.
     */
    private final int sekunden;

    /**
     * Erstellt einen Schwierigkeitsgrad mit der angegebenen Zeit.
     *
     * @param sekunden verfügbare Zeit pro Nachricht in Sekunden
     */
    Schwierigkeitsgrad(int sekunden) {
        this.sekunden = sekunden;
    }

    /**
     * Gibt die verfügbare Zeit pro Nachricht zurück.
     *
     * @return verfügbare Zeit in Sekunden
     */
    public int getSekunden() {
        return sekunden;
    }
}


