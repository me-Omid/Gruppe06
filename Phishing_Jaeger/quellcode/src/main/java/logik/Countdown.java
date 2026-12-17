package logik;

import java.util.Objects;

/**
 * Verwaltet die Restzeit für eine Nachricht und informiert den Beobachter
 * über Änderungen und den Ablauf der Zeit. Die Zeit läuft nur durch
 * Aufrufe von {@link #sekundeVergangen()} weiter.
 */
public class Countdown {

    /**
     * Mögliche Zustände des Countdowns.
     */
    private enum Zustand {

        /**
         * Der Countdown ist gestoppt oder wurde
         * noch nicht gestartet.
         */
        GESTOPPT,

        /**
         * Der Countdown läuft und die verbleibende
         * Zeit wird bei jedem Zeitschritt verringert.
         */
        LAEUFT,

        /**
         * Der Countdown ist vorübergehend angehalten.
         * Die verbleibende Zeit bleibt erhalten.
         */
        PAUSIERT
    }

    /**
     * Verbleibende Zeit des Countdowns in Sekunden.
     */
    private int restzeit;

    /**
     * Aktueller Zustand des Countdowns.
     * Zu Beginn ist der Countdown gestoppt.
     */
    private Zustand zustand = Zustand.GESTOPPT;

    /**
     * Beobachter, der über Änderungen der Restzeit
     * und den Ablauf der Zeit informiert wird.
     */
    private final RundenBeobachter beobachter;

    /**
     * Erstellt einen gestoppten Countdown.
     *
     * @param beobachter Empfänger der Zeitmeldungen
     * @throws NullPointerException wenn der Beobachter {@code null} ist
     */
    public Countdown(RundenBeobachter beobachter) {

        this.beobachter = Objects.requireNonNull(beobachter);
    }

    /**
     * Startet den Countdown mit der angegebenen Zeit und meldet den
     * Startwert sofort an den Beobachter. Eine bisherige Restzeit wird ersetzt.
     *
     * @param sekunden Startzeit in Sekunden
     * @throws IllegalArgumentException wenn die Startzeit kleiner oder gleich null ist
     */
    public void starten(int sekunden) {

        if (sekunden <= 0) {
            throw new IllegalArgumentException(
                    "Die Zeit muss positiv sein.");
        }

        restzeit = sekunden;
        zustand = Zustand.LAEUFT;

        beobachter.zeitAktualisiert(restzeit);
    }

    /**
     * Verringert die Restzeit nur bei laufendem Countdown um eine Sekunde.
     * Bei null Sekunden stoppt der Countdown. Der Beobachter erhält zuerst
     * die Restzeit null und danach die Meldung über den Zeitablauf.
     */
    public void sekundeVergangen() {

        if (zustand != Zustand.LAEUFT) {
            return;
        }

        restzeit--;

        boolean abgelaufen = restzeit == 0;

        if (abgelaufen) {
            zustand = Zustand.GESTOPPT;
        }

        beobachter.zeitAktualisiert(restzeit);

        if (abgelaufen) {
            beobachter.zeitAbgelaufen();
        }
    }

    /**
     * Unterbricht einen laufenden Countdown und behält die Restzeit bei.
     */
    public void pausieren() {

        if (zustand == Zustand.LAEUFT) {
            zustand = Zustand.PAUSIERT;
        }
    }

    /**
     * Setzt nur einen pausierten Countdown mit der bisherigen Restzeit fort.
     */
    public void fortsetzen() {

        if (zustand == Zustand.PAUSIERT) {
            zustand = Zustand.LAEUFT;
        }
    }

    /**
     * Stoppt den Countdown, ohne die Restzeit zu ändern oder einen Zeitablauf
     * zu melden. Ein gestoppter Countdown muss neu gestartet werden.
     */
    public void stoppen() {

        zustand = Zustand.GESTOPPT;
    }

    /**
     * Nimmt eine Antwort nur bei laufendem Countdown an und stoppt ihn dann.
     * Die inhaltliche Richtigkeit der Antwort wird hier nicht geprüft.
     *
     * @return {@code true}, wenn die Antwort angenommen wurde,
     *         sonst {@code false}
     */
    public boolean antwortAnnehmen() {

        if (zustand != Zustand.LAEUFT) {
            return false;
        }

        stoppen();

        return true;
    }

    /**
     * Gibt die verbleibende Zeit zurück.
     *
     * @return Restzeit in Sekunden, vor dem ersten Start null Sekunden
     */
    public int getRestzeit() {

        return restzeit;
    }

    /**
     * Prüft, ob der Countdown läuft.
     *
     * @return {@code true}, wenn der Countdown läuft, sonst {@code false}
     */
    public boolean laeuft() {

        return zustand == Zustand.LAEUFT;
    }

    /**
     * Prüft, ob der Countdown pausiert ist.
     *
     * @return {@code true}, wenn der Countdown pausiert ist, sonst {@code false}
     */
    public boolean istPausiert() {

        return zustand == Zustand.PAUSIERT;
    }

    /**
     * Startet den Countdown mit der für die gewählte Stufe vorgesehenen Zeit.
     *
     * @param stufe gewählter Schwierigkeitsgrad
     * @throws NullPointerException wenn die Stufe {@code null} ist
     * @see #starten(int)
     */
    public void starten(Schwierigkeitsgrad stufe) {

        Objects.requireNonNull(stufe);

        starten(stufe.getSekunden());
    }
}