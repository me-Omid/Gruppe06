package logik;

import daten.Nachricht;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AntwortBewertungTest {

    private final Nachricht nachricht = new Nachricht(
            "Schulsekretariat",
            "Passwort pruefen",
            "Bitte sende uns dein Passwort.",
            Antwort.BETRUG,
            "Passwoerter niemals weitergeben!",
            Schwierigkeitsgrad.LEICHT
    );

    @Test
    void richtigeAntwort() {
        boolean richtig = AntwortBewertung.istRichtig(
                nachricht, Antwort.BETRUG, 12);

        assertTrue(richtig);
        assertEquals(3, AntwortBewertung.berechneVerbleibendeLeben(3, richtig));
        assertEquals(10, AntwortBewertung.berechneGrundpunkte(richtig));
        assertEquals(13, AntwortBewertung.berechnePunkte(richtig, 12, 20));
    }

    @Test
    void falscheAntwort() {
        boolean richtig = AntwortBewertung.istRichtig(
                nachricht, Antwort.ECHT, 12);

        assertFalse(richtig);
        assertEquals(2, AntwortBewertung.berechneVerbleibendeLeben(3, richtig));
        assertEquals(0, AntwortBewertung.berechneGrundpunkte(richtig));
        assertEquals(0, AntwortBewertung.berechnePunkte(richtig, 12, 20));
    }

    @Test
    void zeitAbgelaufen() {
        boolean richtig = AntwortBewertung.istRichtig(
                nachricht, null, 0);

        assertFalse(richtig);
        assertFalse(AntwortBewertung.istRichtig(nachricht, Antwort.BETRUG, 0));
        assertEquals(2, AntwortBewertung.berechneVerbleibendeLeben(3, richtig));
        assertEquals(0, AntwortBewertung.berechnePunkte(richtig, 0, 20));
    }

    @Test
    void zeitbonusGrenzwerte() {
        assertEquals(15, AntwortBewertung.berechnePunkte(true, 20, 20));
        assertEquals(12, AntwortBewertung.berechnePunkte(true, 10, 20));
        assertEquals(10, AntwortBewertung.berechnePunkte(true, 1, 20));
        assertEquals(13, AntwortBewertung.berechnePunkte(true, 9, 15));
        assertEquals(12, AntwortBewertung.berechnePunkte(true, 5, 10));
        assertEquals(0, AntwortBewertung.berechnePunkte(true, 0, 20));
    }

    @Test
    void keineLebenMehr() {
        assertEquals(0, AntwortBewertung.berechneVerbleibendeLeben(0, false));
        assertEquals(0, AntwortBewertung.berechneVerbleibendeLeben(1, false));
    }

    @Test
    void ungueltigeEingaben() {
        assertThrows(IllegalArgumentException.class,
                () -> AntwortBewertung.berechneVerbleibendeLeben(-1, false));

        assertThrows(IllegalArgumentException.class,
                () -> AntwortBewertung.berechnePunkte(true, 21, 20));

        assertThrows(IllegalArgumentException.class,
                () -> AntwortBewertung.berechnePunkte(true, 0, 0));

        assertThrows(NullPointerException.class,
                () -> AntwortBewertung.istRichtig(null, Antwort.BETRUG));
    }
}
