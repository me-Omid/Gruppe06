package logik;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CountdownTest {

    private Countdown countdown;
    private List<Integer> zeitwerte;
    private int ablaufAnzahl;

    @BeforeEach
    void vorbereiten() {
        zeitwerte = new ArrayList<>();
        ablaufAnzahl = 0;

        countdown = new Countdown(new RundenBeobachter() {

            @Override
            public void zeitAktualisiert(int restzeit) {
                zeitwerte.add(restzeit);
            }

            @Override
            public void zeitAbgelaufen() {
                ablaufAnzahl++;
            }
        });
    }

    @Test
    void testSchwierigkeitsgrade() {
        countdown.starten(Schwierigkeitsgrad.LEICHT);
        assertEquals(20, countdown.getRestzeit());

        countdown.starten(Schwierigkeitsgrad.MITTEL);
        assertEquals(15, countdown.getRestzeit());

        countdown.starten(Schwierigkeitsgrad.SCHWER);
        assertEquals(10, countdown.getRestzeit());
    }

    @Test
    void testZeitablauf() {
        countdown.starten(2);

        countdown.sekundeVergangen();
        countdown.sekundeVergangen();
        countdown.sekundeVergangen();

        assertEquals(0, countdown.getRestzeit());
        assertFalse(countdown.laeuft());
        assertEquals(1, ablaufAnzahl);
        assertEquals(List.of(2, 1, 0), zeitwerte);
    }

    @Test
    void testPauseUndFortsetzen() {
        countdown.starten(12);
        countdown.pausieren();

        countdown.sekundeVergangen();

        assertEquals(12, countdown.getRestzeit());
        assertTrue(countdown.istPausiert());

        countdown.fortsetzen();
        countdown.sekundeVergangen();

        assertEquals(11, countdown.getRestzeit());
        assertTrue(countdown.laeuft());
    }

    @Test
    void testStoppen() {
        countdown.starten(10);
        countdown.stoppen();

        countdown.sekundeVergangen();
        countdown.fortsetzen();

        assertEquals(10, countdown.getRestzeit());
        assertFalse(countdown.laeuft());
        assertEquals(0, ablaufAnzahl);
    }

    @Test
    void testAntwortNurEinmalAnnehmen() {
        countdown.starten(1);

        assertTrue(countdown.antwortAnnehmen());
        assertFalse(countdown.antwortAnnehmen());

        countdown.sekundeVergangen();

        assertEquals(1, countdown.getRestzeit());
        assertFalse(countdown.laeuft());
        assertEquals(0, ablaufAnzahl);
    }

    @Test
    void testAntwortNachZeitablauf() {
        countdown.starten(1);
        countdown.sekundeVergangen();

        assertFalse(countdown.antwortAnnehmen());
        assertEquals(1, ablaufAnzahl);
        assertEquals(0, countdown.getRestzeit());
    }

    @Test
    void testNeustart() {
        countdown.starten(1);
        countdown.sekundeVergangen();

        countdown.starten(15);

        assertEquals(15, countdown.getRestzeit());
        assertTrue(countdown.laeuft());
        assertFalse(countdown.istPausiert());

        countdown.sekundeVergangen();

        assertEquals(14, countdown.getRestzeit());
        assertEquals(1, ablaufAnzahl);
    }

    @Test
    void testUngueltigeStartzeit() {
        assertThrows(IllegalArgumentException.class,
                () -> countdown.starten(0));

        assertThrows(IllegalArgumentException.class,
                () -> countdown.starten(-5));
    }
}