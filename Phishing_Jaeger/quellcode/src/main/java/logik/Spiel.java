package logik;

import daten.NachrichtenKatalog;
import java.util.Objects;

/**
 * Verwaltet das Spiel und die aktuelle Spielrunde.
 * Die Klasse speichert den Spielernamen, den Nachrichtenkatalog
 * und die Aktion zur Rückkehr in die Spielesammlung.
 * Sie ermöglicht den Start neuer Spielrunden und verhindert
 * den gleichzeitigen Start mehrerer Runden.
 *
 * @see Spielrunde
 * @see NachrichtenKatalog
 */
public class Spiel {

    /**
     * Name des aktuellen Spielers.
     */
    private final String spielername;

    /**
     * Katalog mit den verfügbaren Nachrichten.
     */
    private final NachrichtenKatalog katalog;

    /**
     * Aktion zur Rückkehr in die Spielesammlung.
     */
    private final Runnable rueckkehraktion;

    /**
     * Aktuelle Spielrunde oder {@code null}, wenn keine
     * Runde vorhanden ist.
     */
    private Spielrunde aktuelleRunde;

    /**
     * Gibt an, ob das Spiel bereits verlassen wurde.
     */
    private boolean verlassen = false;

    /**
     * Erstellt ein neues Spiel ohne aktive Spielrunde.
     *
     * @param spielername der Name des Spielers
     * @param katalog der Nachrichtenkatalog des Spiels
     * @param rueckkehraktion die Aktion zur Rückkehr
     *                        in die Spielesammlung
     * @throws NullPointerException wenn einer der Parameter
     *         {@code null} ist
     */
    public Spiel(String spielername,
                 NachrichtenKatalog katalog,
                 Runnable rueckkehraktion) {

        this.spielername =
                Objects.requireNonNull(spielername);

        this.katalog =
                Objects.requireNonNull(katalog);

        this.rueckkehraktion =
                Objects.requireNonNull(rueckkehraktion);

        this.aktuelleRunde = null;
    }

    /**
     * Gibt den Namen des Spielers zurück.
     *
     * @return der Spielername
     */
    public String getSpielername() {
        return spielername;
    }

    /**
     * Gibt die aktuelle Spielrunde zurück.
     *
     * @return die aktuelle Spielrunde oder {@code null},
     *         wenn keine Runde vorhanden ist
     */
    public Spielrunde getAktuelleRunde() {
        return aktuelleRunde;
    }

    /**
     * Versucht, eine neue Spielrunde mit dem gewählten
     * Schwierigkeitsgrad zu starten.
     * Der Start ist nur möglich, wenn das Spiel noch nicht
     * verlassen wurde und keine laufende Runde vorhanden ist.
     * Für die gewählte Stufe müssen genügend Nachrichten
     * verfügbar sein.
     *
     * @param schwierigkeitsgrad der gewählte Schwierigkeitsgrad
     * @return {@code true}, wenn die Runde erfolgreich gestartet
     *         wurde, andernfalls {@code false}
     */
    public boolean starteNeueRunde(
            Schwierigkeitsgrad schwierigkeitsgrad) {

        if (verlassen || schwierigkeitsgrad == null) {
            return false;
        }

        if (aktuelleRunde != null
                && !aktuelleRunde.isRundeBeendet()) {
            return false;
        }

        try {
            aktuelleRunde = new Spielrunde(
                    katalog, schwierigkeitsgrad);

            return true;

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Verlässt das Spiel und führt die Rückkehraktion aus.
     * Die Referenz auf die aktuelle Spielrunde wird entfernt.
     * Die Rückkehraktion wird nur einmal ausgeführt.
     * Danach können keine neuen Runden mehr gestartet werden.
     */
    public void zurueckZurSammlung() {

        if (verlassen) {
            return;
        }

        verlassen = true;
        aktuelleRunde = null;

        rueckkehraktion.run();
    }
}
