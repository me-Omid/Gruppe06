package logik;

import daten.NachrichtenKatalog;
import logik.Spielrunde.Ergebnis;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpielrundeZustandTest {

    private Spielrunde neueRunde() {
        NachrichtenKatalog katalog = new NachrichtenKatalog();
        assertTrue(katalog.laden("/nachrichten.txt"));
        return new Spielrunde(katalog, Schwierigkeitsgrad.LEICHT);
    }

    @Test
    public void richtigeAntwortUndNaechsteNachricht() {
        Spielrunde runde = neueRunde();

        assertEquals(Ergebnis.OFFEN, runde.getErgebnis());
        assertTrue(runde.starteAktuelleNachricht());

        Antwort loesung = runde.getAktuelleNachricht().getLoesung();
        assertTrue(runde.beantworteNachricht(loesung));
        assertEquals(Ergebnis.RICHTIG, runde.getErgebnis());

        assertTrue(runde.weiter());
        assertEquals(2, runde.getNachrichtenNummer());
        assertEquals(Ergebnis.OFFEN, runde.getErgebnis());
        assertFalse(runde.isAntwortBewertet());
        assertFalse(runde.isErklaerungSichtbar());
    }

    @Test
    public void falscheAntwortBleibtFalsch() {
        Spielrunde runde = neueRunde();
        assertTrue(runde.starteAktuelleNachricht());

        Antwort loesung = runde.getAktuelleNachricht().getLoesung();
        Antwort falsch = loesung == Antwort.ECHT
                ? Antwort.BETRUG : Antwort.ECHT;

        assertTrue(runde.beantworteNachricht(falsch));
        assertEquals(Ergebnis.FALSCH, runde.getErgebnis());

        assertFalse(runde.beantworteNachricht(loesung));
        assertEquals(Ergebnis.FALSCH, runde.getErgebnis());
        assertEquals(2, runde.getLeben());
    }

    @Test
    public void zeitablaufHatEigenesErgebnis() {
        Spielrunde runde = neueRunde();
        assertTrue(runde.starteAktuelleNachricht());

        for (int i = 0; i < 20; i++) {
            runde.sekundeVergangen();
        }

        assertEquals(Ergebnis.ZEIT_ABGELAUFEN, runde.getErgebnis());
        assertTrue(runde.isErklaerungSichtbar());
        assertFalse(runde.pausieren());
        assertFalse(runde.fortsetzen());
    }

    @Test
    public void pauseStopptZeitUndVerhindertAntwort() {
        Spielrunde runde = neueRunde();
        assertTrue(runde.starteAktuelleNachricht());

        runde.sekundeVergangen();
        assertEquals(19, runde.getRestzeit());

        assertTrue(runde.pausieren());
        assertTrue(runde.istPausiert());
        runde.sekundeVergangen();

        Antwort loesung = runde.getAktuelleNachricht().getLoesung();

        assertFalse(runde.beantworteNachricht(loesung));
        assertEquals(19, runde.getRestzeit());
        assertEquals(Ergebnis.OFFEN, runde.getErgebnis());
        assertEquals(0, runde.getPunkte());
        assertEquals(3, runde.getLeben());

        assertTrue(runde.fortsetzen());
        assertFalse(runde.istPausiert());

        runde.sekundeVergangen();
        assertEquals(18, runde.getRestzeit());

        assertTrue(runde.beantworteNachricht(loesung));
        assertEquals(Ergebnis.RICHTIG, runde.getErgebnis());
    }

    @Test
    public void ungueltigePausenwechselAblehnen() {
        Spielrunde runde = neueRunde();

        assertFalse(runde.pausieren());
        assertFalse(runde.fortsetzen());

        assertTrue(runde.starteAktuelleNachricht());
        assertFalse(runde.fortsetzen());
        assertTrue(runde.pausieren());
        assertFalse(runde.pausieren());
        assertTrue(runde.fortsetzen());
        assertFalse(runde.fortsetzen());
    }
}