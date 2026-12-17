package gui;

import java.util.Objects;
import javax.swing.Timer;
import logik.Antwort;
import logik.Spielrunde;

/**
 * Verbindet den Countdown der Spielrunde mit der
 * grafischen Benutzeroberfläche.
 * Ein Swing-Timer meldet der Spielrunde jede vergangene
 * Sekunde und veranlasst die Aktualisierung der Ansicht.
 * Die Klasse steuert außerdem das Pausieren, Fortsetzen
 * und Stoppen des Timers.
 *
 * @see Spielrunde
 * @see Timer
 */
public class CountdownSteuerung {

    /**
     * Spielrunde, deren Countdown gesteuert wird.
     */
    private final Spielrunde runde;

    /**
     * Aktion zur Aktualisierung der grafischen Benutzeroberfläche.
     */
    private final Runnable ansichtAktualisieren;

    /**
     * Swing-Timer zur regelmäßigen Ausführung der Zeitereignisse.
     */
    private Timer timer;

    /**
     * Erstellt eine Countdown-Steuerung für die angegebene Spielrunde.
     *
     * @param runde die zu steuernde Spielrunde
     * @param ansichtAktualisieren die Aktion zur Aktualisierung
     *                             der Benutzeroberfläche
     * @throws NullPointerException wenn einer der Parameter
     *         {@code null} ist
     */
    public CountdownSteuerung(Spielrunde runde,
                             Runnable ansichtAktualisieren) {

        this.runde = Objects.requireNonNull(runde);

        this.ansichtAktualisieren =
                Objects.requireNonNull(ansichtAktualisieren);
    }

    /**
     * Startet die aktuelle Nachricht und den zugehörigen Swing-Timer.
     *
     * @return {@code true}, wenn die Nachricht und der Timer
     *         gestartet wurden, andernfalls {@code false}
     */
    public boolean starten() {
        if (!runde.starteAktuelleNachricht()) {
            return false;
        }

        timerStarten();
        return true;
    }

    /**
     * Stoppt einen eventuell vorhandenen Timer und erstellt
     * einen neuen Swing-Timer mit einem Intervall von einer Sekunde.
     * Der Timer informiert die Spielrunde über den Zeitablauf
     * und aktualisiert die Ansicht.
     * Ereignisse eines bereits ersetzten Timers werden ignoriert.
     * Nach einer Bewertung, einem Nachrichtenwechsel oder dem
     * Ende der Spielrunde wird der Timer gestoppt.
     */
    private void timerStarten() {
        stoppen();

        int index = runde.getAktuellerIndex();

        timer = new Timer(1000, e -> {

            if (e.getSource() != timer) {
                return;
            }

            runde.sekundeVergangen(index);

            if (runde.isAntwortBewertet()
                    || runde.isRundeBeendet()
                    || index != runde.getAktuellerIndex()) {

                stoppen();
            }

            ansichtAktualisieren.run();
        });

        timer.start();
        ansichtAktualisieren.run();
    }

    /**
     * Übergibt die Antwort des Spielers an die Spielrunde.
     * Wird die Antwort angenommen, wird der Timer gestoppt
     * und die Ansicht aktualisiert.
     *
     * @param antwort die Antwort des Spielers
     * @param index der Index der zugehörigen Nachricht
     * @return {@code true}, wenn die Antwort angenommen wurde,
     *         andernfalls {@code false}
     * @throws NullPointerException wenn ein Timer vorhanden ist
     *         und die Antwort {@code null} ist
     */
    public boolean antwortAnnehmen(Antwort antwort, int index) {

        if (timer == null
                || !runde.beantworteNachricht(antwort, index)) {
            return false;
        }

        stoppen();
        ansichtAktualisieren.run();

        return true;
    }

    /**
     * Pausiert den Countdown der Spielrunde und stoppt
     * den Swing-Timer. Die verbleibende Zeit bleibt erhalten.
     * Anschließend wird die Ansicht aktualisiert.
     *
     * @return {@code true}, wenn die Pause erfolgreich
     *         aktiviert wurde, andernfalls {@code false}
     */
    public boolean pausieren() {
        if (timer == null || !runde.pausieren()) {
            return false;
        }

        stoppen();
        ansichtAktualisieren.run();

        return true;
    }

    /**
     * Setzt den pausierten Countdown mit der bisherigen
     * Restzeit fort und startet einen neuen Swing-Timer.
     *
     * @return {@code true}, wenn der Countdown fortgesetzt
     *         wurde, andernfalls {@code false}
     */
    public boolean fortsetzen() {
        if (!runde.fortsetzen()) {
            return false;
        }

        timerStarten();
        return true;
    }

    /**
     * Stoppt den vorhandenen Swing-Timer und entfernt
     * die Referenz auf ihn.
     * Der Zustand der Spielrunde bleibt unverändert.
     */
    public void stoppen() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }
}