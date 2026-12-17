package daten;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import logik.Schwierigkeitsgrad;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NachrichtenKatalogTest {

    // Test 1: Fehlende Datei ablehnen
    @Test
    public void fehlendeDateiWirdAbgelehnt() {

        NachrichtenKatalog katalog = new NachrichtenKatalog();

        assertTrue(katalog.laden("/nachrichten.txt"));

        assertFalse(katalog.laden("/nichtvorhanden.txt"));

        for (Schwierigkeitsgrad stufe :
                Schwierigkeitsgrad.values()) {

            assertTrue(katalog.getNachrichten(stufe).isEmpty());
        }
    }

    // Test 2: Leere Datei ablehnen
    @Test
    public void leereDateiWirdAbgelehnt() {

        NachrichtenKatalog katalog = new NachrichtenKatalog();

        assertNotNull(
                NachrichtenKatalogTest.class.getResource(
                        "/tests/leer.txt"));

        assertFalse(katalog.laden("/tests/leer.txt"));

        for (Schwierigkeitsgrad stufe :
                Schwierigkeitsgrad.values()) {

            assertTrue(katalog.getNachrichten(stufe).isEmpty());
        }
    }

    // Test 3: Erneutes Laden ohne Verdopplung
    @Test
    public void erneutesLadenVerdoppeltNachrichtenNicht() {

        NachrichtenKatalog katalog = new NachrichtenKatalog();

        assertTrue(katalog.laden("/nachrichten.txt"));

        int leichtVorher = katalog.getNachrichten(
                Schwierigkeitsgrad.LEICHT).size();

        int mittelVorher = katalog.getNachrichten(
                Schwierigkeitsgrad.MITTEL).size();

        int schwerVorher = katalog.getNachrichten(
                Schwierigkeitsgrad.SCHWER).size();

        assertTrue(katalog.laden("/nachrichten.txt"));

        assertEquals(leichtVorher, katalog.getNachrichten(
                Schwierigkeitsgrad.LEICHT).size());

        assertEquals(mittelVorher, katalog.getNachrichten(
                Schwierigkeitsgrad.MITTEL).size());

        assertEquals(schwerVorher, katalog.getNachrichten(
                Schwierigkeitsgrad.SCHWER).size());
    }

    // Test 4: Zehn unterschiedliche Nachrichten auswählen
    @Test
    public void nachrichtenauswahlOhneWiederholung() {

        NachrichtenKatalog katalog = new NachrichtenKatalog();

        assertTrue(katalog.laden("/nachrichten.txt"));

        for (Schwierigkeitsgrad stufe :
                Schwierigkeitsgrad.values()) {

            assertTrue(katalog.hatGenugNachrichten(stufe, 10));

            List<Nachricht> original =
                    katalog.getNachrichten(stufe);

            List<Nachricht> auswahl =
                    katalog.waehleNachrichten(stufe, 10);

            assertEquals(10, auswahl.size());

            Set<String> betreffs = new HashSet<>();

            for (Nachricht nachricht : auswahl) {

                assertEquals(stufe,
                        nachricht.getSchwierigkeitsgrad());

                assertTrue(betreffs.add(
                        nachricht.getBetreff()));
            }

            assertEquals(original,
                    katalog.getNachrichten(stufe));
        }
    }
}