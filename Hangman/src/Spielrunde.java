import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * Steuert eine einzelne Spielrunde: aufgedeckte Buchstaben, Fehlversuche,
 * Hinweise und den Spielstatus.
 */
public class Spielrunde {

    public static final int MAX_FEHLVERSUCHE = 6;
    public static final int MAX_HINWEISE = 3;

    private final Wort wort;
    private final boolean[] aufgedecktePositionen;
    private final Set<Character> gerateneBuchstaben = new LinkedHashSet<>();
    private final Random zufall = new Random();

    private int fehlversuche;
    private int genutzteHinweise;
    private Spielstatus status;

    public Spielrunde(Wort wort) {
        this.wort = wort;
        this.aufgedecktePositionen = new boolean[wort.gibLoesung().length()];
        this.status = Spielstatus.LAEUFT;
        deckeVorgabenAuf(wort.gibSchwierigkeitsgrad().gibAnzahlVorgaben());
    }

    /** Deckt zu Rundenbeginn einige Buchstaben je nach Schwierigkeit auf. */
    private void deckeVorgabenAuf(int anzahl) {
        String loesung = wort.gibLoesung();
        int zuDecken = Math.min(anzahl, Math.max(0, loesung.length() - 1));
        int sicherung = 0;
        while (zuDecken > 0 && sicherung < 1000) {
            int pos = zufall.nextInt(loesung.length());
            if (!aufgedecktePositionen[pos]) {
                aufgedecktePositionen[pos] = true;
                gerateneBuchstaben.add(loesung.charAt(pos));
                zuDecken--;
            }
            sicherung++;
        }
    }

    /**
     * Verarbeitet einen Rateversuch.
     *
     * @param eingabe die Eingabe des Spielers (idealerweise ein Buchstabe)
     * @return das Ergebnis des Versuchs.
     */
    public RateErgebnis rateBuchstabe(String eingabe) {
        if (status != Spielstatus.LAEUFT) {
            return RateErgebnis.RUNDE_BEENDET;
        }
        if (eingabe == null) {
            return RateErgebnis.UNGUELTIG;
        }
        String bereinigt = eingabe.trim().toUpperCase();
        if (bereinigt.length() != 1) {
            return RateErgebnis.UNGUELTIG;
        }
        char buchstabe = bereinigt.charAt(0);
        if (buchstabe < 'A' || buchstabe > 'Z') {
            return RateErgebnis.UNGUELTIG;
        }

        boolean bereitsGeraten = gerateneBuchstaben.contains(buchstabe);

        String loesung = wort.gibLoesung();
        boolean treffer = false;
        for (int i = 0; i < loesung.length(); i++) {
            if (loesung.charAt(i) == buchstabe && !aufgedecktePositionen[i]) {
                aufgedecktePositionen[i] = true;
                treffer = true;
            }
        }

        // Ein bereits bekannter Buchstabe (z. B. durch Vorgabe/Hinweis) darf
        // trotzdem noch verbliebene Vorkommen aufdecken. Nur wenn nichts Neues
        // aufgedeckt wurde, gilt er als bereits geraten.
        if (bereitsGeraten && !treffer) {
            return RateErgebnis.BEREITS_GERATEN;
        }
        gerateneBuchstaben.add(buchstabe);

        if (treffer) {
            if (istKomplettAufgedeckt()) {
                status = Spielstatus.GEWONNEN;
            }
            return RateErgebnis.TREFFER;
        }

        fehlversuche++;
        if (fehlversuche >= MAX_FEHLVERSUCHE) {
            status = Spielstatus.VERLOREN;
        }
        return RateErgebnis.FEHLER;
    }

    private boolean istKomplettAufgedeckt() {
        for (boolean aufgedeckt : aufgedecktePositionen) {
            if (!aufgedeckt) {
                return false;
            }
        }
        return true;
    }

    /**
     * Liefert den naechsten Hinweis und zaehlt ihn als genutzt.
     *
     * @return den Hinweis oder null, wenn keine Hinweise mehr verfuegbar sind.
     */
    public String gibNaechstenHinweis() {
        if (genutzteHinweise >= MAX_HINWEISE
                || genutzteHinweise >= wort.gibAnzahlHinweise()) {
            return null;
        }
        String hinweis = wort.gibHinweis(genutzteHinweise);
        genutzteHinweise++;
        return hinweis;
    }

    public int gibVerbleibendeHinweise() {
        return Math.max(0, MAX_HINWEISE - genutzteHinweise);
    }

    /**
     * Deckt einen zufaellig gewaehlten, noch verborgenen Buchstaben auf
     * (Zusatzhilfe auf HARD: jeder Hinweis deckt zusaetzlich einen Buchstaben auf).
     *
     * @return true, wenn das Wort dadurch vollstaendig ist (Sieg).
     */
    public boolean deckeEinenBuchstabenAuf() {
        String loesung = wort.gibLoesung();
        List<Integer> versteckt = new ArrayList<>();
        for (int i = 0; i < loesung.length(); i++) {
            if (!aufgedecktePositionen[i]) {
                versteckt.add(i);
            }
        }
        if (versteckt.isEmpty()) {
            return istKomplettAufgedeckt();
        }
        char buchstabe = loesung.charAt(versteckt.get(zufall.nextInt(versteckt.size())));
        gerateneBuchstaben.add(buchstabe);
        for (int i = 0; i < loesung.length(); i++) {
            if (loesung.charAt(i) == buchstabe) {
                aufgedecktePositionen[i] = true;
            }
        }
        if (istKomplettAufgedeckt()) {
            status = Spielstatus.GEWONNEN;
            return true;
        }
        return false;
    }

    public String gibLoesung() {
        return wort.gibLoesung();
    }

    /** Liefert das Wort mit aufgedeckten Buchstaben und Unterstrichen. */
    public String gibWortanzeige() {
        String loesung = wort.gibLoesung();
        StringBuilder anzeige = new StringBuilder();
        for (int i = 0; i < loesung.length(); i++) {
            if (i > 0) {
                anzeige.append(' ');
            }
            anzeige.append(aufgedecktePositionen[i] ? loesung.charAt(i) : '_');
        }
        return anzeige.toString();
    }

    public int gibFehlversuche() {
        return fehlversuche;
    }

    public int gibMaxFehlversuche() {
        return MAX_FEHLVERSUCHE;
    }

    public Spielstatus gibStatus() {
        return status;
    }

    public Wort gibWort() {
        return wort;
    }

    /** Beendet eine laufende Runde (z. B. bei "Back"). */
    public void beende() {
        if (status == Spielstatus.LAEUFT) {
            status = Spielstatus.ABGEBROCHEN;
        }
    }
}
