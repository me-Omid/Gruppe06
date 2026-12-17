
package logik;

import daten.Nachricht;
import daten.NachrichtenKatalog;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpielrundeTest {

    @Test
    public void kompletteRundeMitRichtigenAntworten() {

        NachrichtenKatalog katalog =
                new NachrichtenKatalog();

        assertTrue(katalog.laden("/nachrichten.txt"));

        Spielrunde runde = new Spielrunde(
                katalog, Schwierigkeitsgrad.LEICHT);

        Set<Nachricht> geseheneNachrichten =
                new HashSet<>();

        int spezialNachrichten = 0;

        for (int i = 0; i < 10; i++) {

            assertEquals(i, runde.getAktuellerIndex());

            Nachricht nachricht =
                    runde.getAktuelleNachricht();

            assertTrue(geseheneNachrichten.add(nachricht));

            if (runde.isSpezialnachricht()) {
                spezialNachrichten++;
            }

            assertTrue(runde.starteAktuelleNachricht());

            assertTrue(runde.beantworteNachricht(
                    nachricht.getLoesung()));

            assertTrue(runde.isAntwortBewertet());
            assertTrue(runde.isErklaerungSichtbar());
            assertFalse(runde.isRundeBeendet());

            assertTrue(runde.weiter());
        }

        assertTrue(runde.isRundeBeendet());

        assertEquals(10, runde.getRichtigeAntworten());
        assertEquals(10, geseheneNachrichten.size());
        assertEquals(3, runde.getLeben());
        assertEquals(1, spezialNachrichten);
        assertEquals(165, runde.getPunkte());
    }
    @Test
public void falscheAntwortNurEinmalBewerten() {

    NachrichtenKatalog katalog =
            new NachrichtenKatalog();

    assertTrue(katalog.laden("/nachrichten.txt"));

    Spielrunde runde = new Spielrunde(
            katalog, Schwierigkeitsgrad.LEICHT);

    Antwort loesung =
            runde.getAktuelleNachricht().getLoesung();

    Antwort falsch = loesung == Antwort.ECHT
            ? Antwort.BETRUG : Antwort.ECHT;

    assertTrue(runde.starteAktuelleNachricht());

    assertTrue(runde.beantworteNachricht(falsch));

    assertEquals(2, runde.getLeben());
    assertEquals(0, runde.getPunkte());
    assertEquals(0, runde.getRichtigeAntworten());

    assertFalse(runde.beantworteNachricht(falsch));

    assertEquals(2, runde.getLeben());
    assertEquals(0, runde.getPunkte());

    assertTrue(runde.isErklaerungSichtbar());
}
 @Test
public void zeitablaufNurEinmalBewerten() {

    NachrichtenKatalog katalog =
            new NachrichtenKatalog();

    assertTrue(katalog.laden("/nachrichten.txt"));

    Spielrunde runde = new Spielrunde(
            katalog, Schwierigkeitsgrad.LEICHT);

    assertTrue(runde.starteAktuelleNachricht());

    assertEquals(20, runde.getRestzeit());

    for (int i = 0; i < 20; i++) {
        runde.sekundeVergangen();
    }

    assertEquals(0, runde.getRestzeit());
    assertEquals(2, runde.getLeben());
    assertEquals(0, runde.getPunkte());
    assertEquals(0, runde.getRichtigeAntworten());

    assertTrue(runde.isAntwortBewertet());
    assertTrue(runde.isErklaerungSichtbar());

    runde.sekundeVergangen();

    assertEquals(2, runde.getLeben());

    assertFalse(runde.beantworteNachricht(
            runde.getAktuelleNachricht().getLoesung()));

    assertEquals(2, runde.getLeben());
    assertEquals(0, runde.getPunkte());
}
@Test
public void letztesLebenUndRundenende() {

    NachrichtenKatalog katalog =
            new NachrichtenKatalog();

    assertTrue(katalog.laden("/nachrichten.txt"));

    Spielrunde runde = new Spielrunde(
            katalog, Schwierigkeitsgrad.LEICHT);

    assertEquals(3, runde.getLeben());

    for (int i = 0; i < 3; i++) {

        assertFalse(runde.weiter());

        assertTrue(runde.starteAktuelleNachricht());

        Antwort loesung =
                runde.getAktuelleNachricht().getLoesung();

        Antwort falsch = loesung == Antwort.ECHT
                ? Antwort.BETRUG : Antwort.ECHT;

        assertTrue(runde.beantworteNachricht(falsch));

        assertEquals(2 - i, runde.getLeben());

        assertTrue(runde.isErklaerungSichtbar());

        assertFalse(runde.isRundeBeendet());

        assertTrue(runde.weiter());
    }

    assertEquals(0, runde.getLeben());
    assertEquals(0, runde.getPunkte());
    assertEquals(0, runde.getRichtigeAntworten());
    assertEquals(3, runde.getNachrichtenNummer());

    assertTrue(runde.isRundeBeendet());
    assertFalse(runde.isErklaerungSichtbar());

    assertFalse(runde.weiter());
    assertFalse(runde.starteAktuelleNachricht());
    assertFalse(runde.beantworteNachricht(Antwort.ECHT));
}
@Test
public void schwierigkeitsgradeKorrektInitialisieren() {

    NachrichtenKatalog katalog =
            new NachrichtenKatalog();

    assertTrue(katalog.laden("/nachrichten.txt"));

    Spielrunde leicht = new Spielrunde(
            katalog, Schwierigkeitsgrad.LEICHT);

    Spielrunde mittel = new Spielrunde(
            katalog, Schwierigkeitsgrad.MITTEL);

    Spielrunde schwer = new Spielrunde(
            katalog, Schwierigkeitsgrad.SCHWER);

    assertEquals(3, leicht.getLeben());
    assertEquals(3, mittel.getLeben());
    assertEquals(2, schwer.getLeben());

    assertTrue(leicht.starteAktuelleNachricht());
    assertTrue(mittel.starteAktuelleNachricht());
    assertTrue(schwer.starteAktuelleNachricht());

    assertEquals(20, leicht.getRestzeit());
    assertEquals(15, mittel.getRestzeit());
    assertEquals(10, schwer.getRestzeit());

    assertEquals(10, leicht.getAnzahlNachrichten());
    assertEquals(10, mittel.getAnzahlNachrichten());
    assertEquals(10, schwer.getAnzahlNachrichten());

    assertFalse(leicht.starteAktuelleNachricht());
    assertFalse(mittel.starteAktuelleNachricht());
    assertFalse(schwer.starteAktuelleNachricht());
}

@Test
public void verspaeteteEreignisseIgnorieren() {

    NachrichtenKatalog katalog =
            new NachrichtenKatalog();

    assertTrue(katalog.laden("/nachrichten.txt"));

    Spielrunde runde = new Spielrunde(
            katalog, Schwierigkeitsgrad.LEICHT);

    int alterIndex = runde.getAktuellerIndex();

    assertTrue(runde.starteAktuelleNachricht());

    assertTrue(runde.beantworteNachricht(
            runde.getAktuelleNachricht().getLoesung(),
            alterIndex));

    assertTrue(runde.weiter());

    assertTrue(runde.starteAktuelleNachricht());

    int neuerIndex = runde.getAktuellerIndex();

    assertEquals(1, neuerIndex);
    assertEquals(20, runde.getRestzeit());

    runde.sekundeVergangen(alterIndex);

    assertEquals(20, runde.getRestzeit());

    assertFalse(runde.beantworteNachricht(
            Antwort.ECHT, alterIndex));

    assertFalse(runde.isAntwortBewertet());
    assertEquals(3, runde.getLeben());

    runde.sekundeVergangen(neuerIndex);

    assertEquals(19, runde.getRestzeit());

    assertTrue(runde.beantworteNachricht(
            runde.getAktuelleNachricht().getLoesung(),
            neuerIndex));

    assertEquals(2, runde.getRichtigeAntworten());
    assertEquals(3, runde.getLeben());
}

}
