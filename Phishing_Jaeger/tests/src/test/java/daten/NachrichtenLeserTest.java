package daten;

import java.util.List;

import logik.Antwort;
import logik.Schwierigkeitsgrad;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NachrichtenLeserTest {

    // Ungültige Nachrichten überspringen und gültige Nachrichten laden
    @Test
    public void ungueltigeNachrichtenWerdenUebersprungen() {

        NachrichtenLeser leser = new NachrichtenLeser();

        // Existenz der Testdatei überprüfen
        assertNotNull(
                NachrichtenLeserTest.class.getResource(
                        "/tests/ungueltig.txt"));

        // Nachrichten aus der Testdatei laden
        List<Nachricht> nachrichten =
                leser.ladeNachrichten("/tests/ungueltig.txt");

        // Nur zwei Nachrichten sind gültig
        assertEquals(2, nachrichten.size());

        // Erste gültige Nachricht überprüfen
        Nachricht erste = nachrichten.get(0);

        assertEquals("Schule", erste.getAbsender());
        assertEquals("Gültige Nachricht", erste.getBetreff());
        assertEquals("Die Prüfung beginnt morgen.",
                erste.getInhalt());

        assertEquals(Antwort.ECHT, erste.getLoesung());

        assertEquals("Bekannter Absender",
                erste.getErklaerung());

        assertEquals(Schwierigkeitsgrad.LEICHT,
                erste.getSchwierigkeitsgrad());

        // Zweite gültige Nachricht überprüfen
        Nachricht zweite = nachrichten.get(1);

        assertEquals("Bibliothek", zweite.getAbsender());
        assertEquals("Bücher zurückgeben", zweite.getBetreff());
        assertEquals("Grüße aus der Bücherei.",
                zweite.getInhalt());

        assertEquals(Antwort.ECHT, zweite.getLoesung());

        assertEquals("Bekannter Absender",
                zweite.getErklaerung());

        assertEquals(Schwierigkeitsgrad.MITTEL,
                zweite.getSchwierigkeitsgrad());
    }
}