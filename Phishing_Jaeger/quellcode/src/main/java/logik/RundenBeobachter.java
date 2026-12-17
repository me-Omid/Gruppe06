package logik;

/**
 * Definiert eine Schnittstelle für die Benachrichtigung
 * über Änderungen der verbleibenden Spielzeit.
 * Der Countdown informiert den Beobachter über die aktuelle
 * Restzeit und den Ablauf der Zeit.
 *
 * @see Countdown
 */
public interface RundenBeobachter {

    /**
     * Wird beim Start des Countdowns und nach jeder
     * vergangenen Sekunde aufgerufen.
     *
     * @param restzeit die verbleibende Zeit in Sekunden
     */
    void zeitAktualisiert(int restzeit);

    /**
     * Wird aufgerufen, sobald die Restzeit null erreicht.
     * Die Benachrichtigung erfolgt nach der Aktualisierung
     * der Restzeit auf null.
     */
    void zeitAbgelaufen();
}