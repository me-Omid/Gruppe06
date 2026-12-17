package logik;

/**
 * Beschreibt die beiden möglichen Einstufungen einer Nachricht.
 * Die Einstufung wird sowohl für die Antwort des Spielers
 * als auch für die richtige Lösung verwendet.
 */
public enum Antwort {

    /**
     * Die Nachricht wird als echt eingestuft.
     */
    ECHT,

    /**
     * Die Nachricht wird als Betrugsversuch eingestuft.
     */
    BETRUG

}
