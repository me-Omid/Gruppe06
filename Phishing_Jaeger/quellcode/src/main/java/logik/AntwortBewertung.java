package logik;

import daten.Nachricht;
import java.util.Objects;

/**
 * Bewertet die Antworten des Spielers und berechnet die Punkte
 * sowie die verbleibenden Leben.
 * Alle Methoden dieser Klasse sind statisch.
 */
public final class AntwortBewertung {

    /**
     * Grundpunkte für eine richtige Antwort.
     */
    private static final int GRUNDPUNKTE = 10;

    /**
     * Maximaler Zeitbonus für eine richtige Antwort.
     */
    private static final int MAX_ZEITBONUS = 5;

    /**
     * Verhindert die Erstellung von Objekten dieser Klasse.
     */
    private AntwortBewertung() {
    }

    /**
     * Prüft, ob die Antwort des Spielers mit der Lösung
     * der Nachricht übereinstimmt.
     *
     * @param nachricht die zu bewertende Nachricht
     * @param antwort die Antwort des Spielers oder {@code null}
     * @return {@code true}, wenn die Antwort richtig ist,
     *         andernfalls {@code false}
     * @throws NullPointerException wenn die Nachricht {@code null} ist
     */
    public static boolean istRichtig(Nachricht nachricht, Antwort antwort) {
        Objects.requireNonNull(nachricht, "Nachricht darf nicht null sein.");
        return antwort != null && antwort == nachricht.getLoesung();
    }

    /**
     * Prüft die Antwort unter Berücksichtigung der verbleibenden Zeit.
     * Nach Ablauf der Zeit gilt die Antwort als falsch.
     *
     * @param nachricht die zu bewertende Nachricht
     * @param antwort die Antwort des Spielers oder {@code null}
     * @param restzeit die verbleibende Zeit in Sekunden
     * @return {@code true}, wenn die Antwort richtig und
     *         die Restzeit größer als null ist
     * @throws NullPointerException wenn die Nachricht {@code null} ist
     */
    public static boolean istRichtig(Nachricht nachricht, Antwort antwort, int restzeit) {
        return istRichtig(nachricht, antwort) && restzeit > 0;
    }

    /**
     * Berechnet die Anzahl der verbleibenden Leben.
     * Bei einer falschen Antwort verliert der Spieler ein Leben.
     * Die Anzahl der Leben fällt dabei nicht unter null.
     *
     * @param leben die aktuelle Anzahl der Leben
     * @param richtig gibt an, ob die Antwort richtig ist
     * @return die verbleibende Anzahl der Leben
     * @throws IllegalArgumentException wenn die Anzahl der Leben negativ ist
     */
    public static int berechneVerbleibendeLeben(int leben, boolean richtig) {
        if (leben < 0) {
            throw new IllegalArgumentException("Leben darf nicht negativ sein.");
        }

        if (richtig || leben == 0) {
            return leben;
        }

        return leben - 1;
    }

    /**
     * Berechnet die Grundpunkte ohne Zeitbonus.
     *
     * @param richtig gibt an, ob die Antwort richtig ist
     * @return 10 Punkte bei einer richtigen Antwort,
     *         andernfalls 0 Punkte
     */
    public static int berechneGrundpunkte(boolean richtig) {
        if (richtig) {
            return GRUNDPUNKTE;
        }

        return 0;
    }

    /**
     * Berechnet die Punkte für eine Antwort einschließlich des Zeitbonus.
     * Der Zeitbonus beträgt höchstens 5 Punkte und wird abhängig
     * vom Anteil der verbleibenden Zeit abgerundet.
     * Bei einer falschen Antwort oder abgelaufener Zeit
     * erhält der Spieler keine Punkte.
     *
     * @param richtig gibt an, ob die Antwort richtig ist
     * @param restzeit die verbleibende Zeit in Sekunden
     * @param gesamtzeit die ursprünglich verfügbare Zeit in Sekunden
     * @return die erreichte Punktzahl zwischen 0 und 15
     * @throws IllegalArgumentException wenn die Gesamtzeit nicht positiv
     *         oder die Restzeit größer als die Gesamtzeit ist
     */
    public static int berechnePunkte(boolean richtig, int restzeit, int gesamtzeit) {
        if (gesamtzeit <= 0 || restzeit > gesamtzeit) {
            throw new IllegalArgumentException("Ungueltige Zeitangaben.");
        }

        if (!richtig || restzeit <= 0) {
            return 0;
        }

        int zeitbonus = (int) (MAX_ZEITBONUS * (long) restzeit / gesamtzeit);

        return berechneGrundpunkte(richtig) + zeitbonus;
    }
}
