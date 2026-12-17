package gui;

import java.io.IOException;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import logik.Spielrunde;

/**
 * Verwaltet die Soundeffekte für die Bewertung der Antworten.
 * Die Klasse ermöglicht das Ein- und Ausschalten des Tons,
 * das Abspielen von Audiodateien und das Beenden der Wiedergabe.
 * Fehlende oder nicht verfügbare Audiodateien werden gemeldet.
 *
 * @see Spielrunde.Ergebnis
 * @see Clip
 * @see AudioSystem
 */
public class Tonsteuerung {

    /**
     * Gibt an, ob die Tonwiedergabe aktiviert ist.
     * Der Ton ist standardmäßig ausgeschaltet.
     */
    private boolean tonAn = false;

    /**
     * Aktuell verwendeter Audio-Clip oder {@code null},
     * wenn kein Clip vorhanden ist.
     */
    private Clip aktuellerTon;

    /**
     * Erstellt eine neue Tonsteuerung.
     * Die Tonwiedergabe ist zu Beginn ausgeschaltet.
     * Es wird zunächst keine Audiodatei geladen.
     */
    public Tonsteuerung() {
    }

    /**
     * Prüft, ob die Tonwiedergabe aktiviert ist.
     *
     * @return {@code true}, wenn der Ton eingeschaltet ist,
     *         andernfalls {@code false}
     */
    public boolean istTonAn() {
        return tonAn;
    }

    /**
     * Aktiviert oder deaktiviert die Tonwiedergabe.
     * Beim Ausschalten wird eine laufende Wiedergabe
     * sofort beendet.
     *
     * @param an {@code true} zum Einschalten des Tons,
     *           {@code false} zum Ausschalten
     */
    public void setTonAn(boolean an) {

        tonAn = an;

        if (!tonAn) {
            stoppen();
        }
    }

    /**
     * Spielt den passenden Soundeffekt für das Ergebnis
     * der aktuellen Nachricht ab.
     * Bei einer richtigen Antwort, einer falschen Antwort
     * oder einem Zeitablauf wird jeweils eine andere
     * Audiodatei verwendet.
     * Bei ausgeschaltetem Ton, einem offenen Ergebnis
     * oder {@code null} wird kein neuer Ton abgespielt.
     *
     * @param ergebnis das Bewertungsergebnis der Nachricht
     * @see Spielrunde.Ergebnis
     */
    public void abspielen(Spielrunde.Ergebnis ergebnis) {

        if (!tonAn || ergebnis == null) {
            return;
        }

        switch (ergebnis) {

            case RICHTIG -> spieleDatei("richtig.wav");

            case FALSCH -> spieleDatei("falsch.wav");

            case ZEIT_ABGELAUFEN ->
                    spieleDatei("zeitAbgelaufen.wav");

            case OFFEN -> {
                // Noch keine Antwort bewertet.
            }
        }
    }

    /**
     * Lädt eine Audiodatei aus dem Verzeichnis
     * {@code /sounds/} im Classpath und startet die Wiedergabe.
     * Ein bereits vorhandener Audio-Clip wird vorher geschlossen.
     * Bei einer fehlenden Datei oder einem Fehler während
     * des Ladens oder der Wiedergabe wird eine Fehlermeldung
     * ausgegeben.
     *
     * @param dateiname der Name der abzuspielenden Audiodatei
     */
    private void spieleDatei(String dateiname) {

        stoppen();

        URL quelle = Tonsteuerung.class.getResource(
                "/sounds/" + dateiname);

        if (quelle == null) {

            System.err.println("Tondatei fehlt: " + dateiname);

            return;
        }

        try (AudioInputStream eingabe =
                     AudioSystem.getAudioInputStream(quelle)) {

            aktuellerTon = AudioSystem.getClip();

            aktuellerTon.open(eingabe);

            aktuellerTon.start();

        } catch (IOException | UnsupportedAudioFileException
                 | LineUnavailableException | IllegalArgumentException
                 | IllegalStateException | SecurityException e) {

            stoppen();

            System.err.println("Ton nicht verf\u00FCgbar: "
                    + dateiname + " - " + e.getMessage());
        }
    }

    /**
     * Beendet die aktuelle Tonwiedergabe und schließt
     * den vorhandenen Audio-Clip.
     * Dabei werden die zugehörigen Ressourcen freigegeben
     * und die Referenz auf den Clip entfernt.
     */
    public void stoppen() {

        if (aktuellerTon != null) {

            aktuellerTon.close();

            aktuellerTon = null;
        }
    }
}