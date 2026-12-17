package logik;

import daten.NachrichtenKatalog;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpielTest {

    @Test
    public void erneutSpielenUndZurueckkehren() {

        NachrichtenKatalog katalog =
                new NachrichtenKatalog();

        assertTrue(katalog.laden("/nachrichten.txt"));

        AtomicInteger rueckkehrAufrufe =
                new AtomicInteger(0);

        Spiel spiel = new Spiel(
                "Testspieler",
                katalog,
                () -> rueckkehrAufrufe.incrementAndGet());

        assertEquals("Testspieler", spiel.getSpielername());
        assertNull(spiel.getAktuelleRunde());

        assertTrue(spiel.starteNeueRunde(
                Schwierigkeitsgrad.SCHWER));

        Spielrunde ersteRunde =
                spiel.getAktuelleRunde();

        assertFalse(spiel.starteNeueRunde(
                Schwierigkeitsgrad.LEICHT));

        for (int i = 0; i < 2; i++) {

            assertTrue(ersteRunde.starteAktuelleNachricht());

            for (int j = 0; j < 10; j++) {
                ersteRunde.sekundeVergangen();
            }

            assertTrue(ersteRunde.weiter());
        }

        assertTrue(ersteRunde.isRundeBeendet());

        assertTrue(spiel.starteNeueRunde(
                Schwierigkeitsgrad.LEICHT));

        Spielrunde zweiteRunde =
                spiel.getAktuelleRunde();

        assertNotSame(ersteRunde, zweiteRunde);

        assertEquals(3, zweiteRunde.getLeben());
        assertEquals(0, zweiteRunde.getPunkte());
        assertEquals(0, zweiteRunde.getRichtigeAntworten());
        assertEquals(0, zweiteRunde.getAktuellerIndex());

        assertFalse(zweiteRunde.isRundeBeendet());

        assertEquals(0, rueckkehrAufrufe.get());

        spiel.zurueckZurSammlung();

        assertEquals(1, rueckkehrAufrufe.get());
        assertNull(spiel.getAktuelleRunde());

        spiel.zurueckZurSammlung();

        assertEquals(1, rueckkehrAufrufe.get());

        assertFalse(spiel.starteNeueRunde(
                Schwierigkeitsgrad.LEICHT));
    }

    // Eine Runde darf mit nur neun Nachrichten nicht starten
    @Test
    public void rundeStartetNichtMitNeunNachrichten() {

        NachrichtenKatalog katalog =
                new NachrichtenKatalog();

        // Testdatei mit neun gültigen Nachrichten laden
        assertTrue(katalog.laden(
                "/tests/neun_nachrichten.txt"));

        Schwierigkeitsgrad stufe =
                Schwierigkeitsgrad.LEICHT;

        // Anzahl der Nachrichten überprüfen
        assertEquals(9, katalog.getNachrichten(stufe).size());

        // Grenzwerte überprüfen
        assertTrue(katalog.hatGenugNachrichten(stufe, 9));
        assertFalse(katalog.hatGenugNachrichten(stufe, 10));

        // Auswahl von zehn Nachrichten muss fehlschlagen
        assertThrows(IllegalArgumentException.class,
                () -> katalog.waehleNachrichten(stufe, 10));

        // Spiel mit dem unvollständigen Katalog erstellen
        Spiel spiel = new Spiel(
                "Testspieler",
                katalog,
                () -> {});

        // Die Runde darf nicht gestartet werden
        assertFalse(spiel.starteNeueRunde(stufe));

        // Es darf keine aktive Runde existieren
        assertNull(spiel.getAktuelleRunde());
    }
}
