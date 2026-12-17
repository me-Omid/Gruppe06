package logik;

import daten.NachrichtenKatalog;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpezialnachrichtTest {

    // Bis zur Spezialnachricht spielen
    private Spielrunde erstelleSpezialrunde() {

        NachrichtenKatalog katalog =
                new NachrichtenKatalog();

        assertTrue(katalog.laden("/nachrichten.txt"));

        Spielrunde runde = new Spielrunde(
                katalog, Schwierigkeitsgrad.LEICHT);

        for (int i = 0; i < runde.getAnzahlNachrichten(); i++) {

            if (runde.isSpezialnachricht()) {
                return runde;
            }

            assertTrue(runde.starteAktuelleNachricht());

            Antwort loesung =
                    runde.getAktuelleNachricht().getLoesung();

            assertTrue(runde.beantworteNachricht(loesung));

            assertTrue(runde.weiter());
        }

        fail("Keine Spezialnachricht gefunden.");

        return runde;
    }

    // Test 1: Doppelte Punkte
    @Test
    public void spezialnachrichtVerdoppeltPunkte() {

        Spielrunde runde = erstelleSpezialrunde();

        int punkteVorher = runde.getPunkte();
        int lebenVorher = runde.getLeben();

        assertTrue(runde.isSpezialnachricht());

        assertTrue(runde.starteAktuelleNachricht());

        // Vier Sekunden verstreichen lassen
        for (int i = 0; i < 4; i++) {
            runde.sekundeVergangen();
        }

        assertEquals(16, runde.getRestzeit());

        Antwort loesung =
                runde.getAktuelleNachricht().getLoesung();

        assertTrue(runde.beantworteNachricht(loesung));

        assertEquals(Spielrunde.Ergebnis.RICHTIG,
                runde.getErgebnis());

        assertEquals(punkteVorher + 28, runde.getPunkte());

        assertEquals(lebenVorher, runde.getLeben());
    }

    // Test 2: Falsche Antwort
    @Test
    public void spezialnachrichtFalscheAntwort() {

        Spielrunde runde = erstelleSpezialrunde();

        int punkteVorher = runde.getPunkte();
        int lebenVorher = runde.getLeben();

        assertTrue(runde.isSpezialnachricht());

        assertTrue(runde.starteAktuelleNachricht());

        Antwort loesung =
                runde.getAktuelleNachricht().getLoesung();

        Antwort falsch;

        if (loesung == Antwort.ECHT) {
            falsch = Antwort.BETRUG;
        } else {
            falsch = Antwort.ECHT;
        }

        assertTrue(runde.beantworteNachricht(falsch));

        assertEquals(Spielrunde.Ergebnis.FALSCH,
                runde.getErgebnis());

        assertEquals(punkteVorher, runde.getPunkte());

        assertEquals(lebenVorher - 1, runde.getLeben());

        assertTrue(runde.isAntwortBewertet());
    }

    // Test 3: Zeitablauf
    @Test
    public void spezialnachrichtZeitablauf() {

        Spielrunde runde = erstelleSpezialrunde();

        int punkteVorher = runde.getPunkte();
        int lebenVorher = runde.getLeben();

        assertTrue(runde.isSpezialnachricht());

        assertTrue(runde.starteAktuelleNachricht());

        // Gesamte Spielzeit verstreichen lassen
        for (int i = 0; i < 20; i++) {
            runde.sekundeVergangen();
        }

        assertEquals(0, runde.getRestzeit());

        assertEquals(Spielrunde.Ergebnis.ZEIT_ABGELAUFEN,
                runde.getErgebnis());

        assertEquals(punkteVorher, runde.getPunkte());

        assertEquals(lebenVorher - 1, runde.getLeben());

        // Keine doppelte Bestrafung
        runde.sekundeVergangen();

        assertEquals(lebenVorher - 1, runde.getLeben());

        assertFalse(runde.beantworteNachricht(Antwort.ECHT));
    }
}