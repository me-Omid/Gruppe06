package logik;

import daten.Nachricht;
import daten.NachrichtenKatalog;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Verwaltet den Ablauf einer einzelnen Spielrunde.
 * Eine Runde besteht aus zehn Nachrichten und enthält
 * eine zufällig ausgewählte Spezialnachricht.
 * Die Klasse verwaltet die verbleibenden Leben, die Punkte,
 * den Countdown und die Bewertung der Antworten.
 *
 * @see Countdown
 * @see AntwortBewertung
 * @see Schwierigkeitsgrad
 * @see Spiel
 */
public class Spielrunde {

    /**
     * Beschreibt die möglichen Ergebnisse einer Nachricht.
     */
    public enum Ergebnis {

        /**
         * Die Nachricht wurde noch nicht bewertet.
         */
        OFFEN,

        /**
         * Die Antwort des Spielers war richtig.
         */
        RICHTIG,

        /**
         * Die Antwort des Spielers war falsch.
         */
        FALSCH,

        /**
         * Die verfügbare Zeit ist abgelaufen.
         */
        ZEIT_ABGELAUFEN
    }

    /**
     * Anzahl der Nachrichten pro Spielrunde.
     */
    private static final int ANZAHL_NACHRICHTEN = 10;

    /**
     * Gewählter Schwierigkeitsgrad der Runde.
     */
    private final Schwierigkeitsgrad schwierigkeitsgrad;

    /**
     * Liste der für diese Runde ausgewählten Nachrichten.
     */
    private final List<Nachricht> nachrichten;

    /**
     * Countdown für die Bearbeitungszeit einer Nachricht.
     */
    private final Countdown countdown;

    /**
     * Zufällig ausgewählter Index der Spezialnachricht.
     */
    private final int spezialIndex;

    /**
     * Index der aktuellen Nachricht innerhalb der Liste.
     */
    private int aktuellerIndex;

    /**
     * Anzahl der verbleibenden Leben.
     */
    private int leben;

    /**
     * Bisher erreichte Gesamtpunktzahl.
     */
    private int punkte;

    /**
     * Anzahl der richtig beantworteten Nachrichten.
     */
    private int richtigeAntworten;

    /**
     * Bewertungsergebnis der aktuellen Nachricht.
     */
    private Ergebnis ergebnis = Ergebnis.OFFEN;

    /**
     * Gibt an, ob die aktuelle Nachricht bereits gestartet wurde.
     */
    private boolean nachrichtGestartet = false;

    /**
     * Gibt an, ob die Spielrunde beendet wurde.
     */
    private boolean rundeBeendet = false;

    /**
     * Erstellt eine neue Spielrunde mit zehn Nachrichten
     * des gewählten Schwierigkeitsgrades.
     * Eine Nachricht wird zufällig als Spezialnachricht festgelegt.
     * Auf der Stufe Schwer beginnt der Spieler mit zwei Leben,
     * auf den anderen Stufen mit drei Leben.
     * Die erste Nachricht muss anschließend gestartet werden.
     *
     * @param katalog der Nachrichtenkatalog des Spiels
     * @param schwierigkeitsgrad der gewählte Schwierigkeitsgrad
     * @throws NullPointerException wenn der Katalog oder der
     *         Schwierigkeitsgrad {@code null} ist
     * @throws IllegalArgumentException wenn nicht genügend
     *         Nachrichten für die Spielrunde vorhanden sind
     */
    public Spielrunde(NachrichtenKatalog katalog,
                      Schwierigkeitsgrad schwierigkeitsgrad) {
        this.schwierigkeitsgrad = Objects.requireNonNull(schwierigkeitsgrad);
        this.nachrichten = Objects.requireNonNull(katalog)
                .waehleNachrichten(schwierigkeitsgrad, ANZAHL_NACHRICHTEN);

        if (nachrichten.size() != ANZAHL_NACHRICHTEN) {
            throw new IllegalArgumentException("Nicht genug Nachrichten vorhanden.");
        }

        this.spezialIndex = new Random().nextInt(nachrichten.size());
        this.aktuellerIndex = 0;
        this.leben = schwierigkeitsgrad == Schwierigkeitsgrad.SCHWER ? 2 : 3;
        this.punkte = 0;
        this.richtigeAntworten = 0;

        this.countdown = new Countdown(new RundenBeobachter() {
            @Override
            public void zeitAktualisiert(int restzeit) {
                // Die GUI liest die Restzeit mit getRestzeit().
            }

            @Override
            public void zeitAbgelaufen() {
                bewerteAntwort(null, 0);
            }
        });
    }

    /**
     * Gibt den Schwierigkeitsgrad der Spielrunde zurück.
     *
     * @return der gewählte Schwierigkeitsgrad
     */
    public Schwierigkeitsgrad getSchwierigkeitsgrad() {
        return schwierigkeitsgrad;
    }

    /**
     * Gibt die Anzahl der verbleibenden Leben zurück.
     *
     * @return die verbleibenden Leben
     */
    public int getLeben() {
        return leben;
    }

    /**
     * Gibt die bisher erreichte Gesamtpunktzahl zurück.
     *
     * @return die aktuelle Punktzahl
     */
    public int getPunkte() {
        return punkte;
    }

    /**
     * Gibt die Anzahl der richtigen Antworten zurück.
     *
     * @return die Anzahl der richtig beantworteten Nachrichten
     */
    public int getRichtigeAntworten() {
        return richtigeAntworten;
    }

    /**
     * Gibt den Index der aktuellen Nachricht zurück.
     * Die Zählung beginnt bei null.
     *
     * @return der aktuelle Nachrichtenindex
     */
    public int getAktuellerIndex() {
        return aktuellerIndex;
    }

    /**
     * Gibt die Gesamtzahl der ausgewählten Nachrichten zurück.
     *
     * @return die Anzahl der Nachrichten in dieser Runde
     */
    public int getAnzahlNachrichten() {
        return nachrichten.size();
    }

    /**
     * Gibt die aktuelle Nachricht zurück.
     *
     * @return die Nachricht am aktuellen Index
     */
    public Nachricht getAktuelleNachricht() {
        return nachrichten.get(aktuellerIndex);
    }

    /**
     * Gibt die Nummer der aktuellen Nachricht für die Anzeige zurück.
     * Die Zählung beginnt bei eins.
     *
     * @return die Nummer der aktuellen Nachricht
     */
    public int getNachrichtenNummer() {
        return aktuellerIndex + 1;
    }

    /**
     * Prüft, ob die aktuelle Nachricht die Spezialnachricht ist.
     *
     * @return {@code true}, wenn die aktuelle Nachricht
     *         die Spezialnachricht ist, andernfalls {@code false}
     */
    public boolean isSpezialnachricht() {
        return aktuellerIndex == spezialIndex;
    }

    /**
     * Startet die aktuelle Nachricht und den zugehörigen Countdown.
     * Eine bereits gestartete oder bewertete Nachricht kann
     * nicht erneut gestartet werden.
     *
     * @return {@code true}, wenn die Nachricht erfolgreich
     *         gestartet wurde, andernfalls {@code false}
     */
    public boolean starteAktuelleNachricht() {
        if (nachrichtGestartet || isAntwortBewertet() || leben == 0 || rundeBeendet) {
            return false;
        }

        nachrichtGestartet = true;
        countdown.starten(schwierigkeitsgrad);
        return true;
    }

    /**
     * Gibt die verbleibende Zeit des Countdowns zurück.
     *
     * @return die Restzeit in Sekunden
     */
    public int getRestzeit() {
        return countdown.getRestzeit();
    }

    /**
     * Pausiert den laufenden Countdown.
     *
     * @return {@code true}, wenn der Countdown pausiert wurde,
     *         andernfalls {@code false}
     */
    public boolean pausieren() {
        if (!countdown.laeuft()) {
            return false;
        }
        countdown.pausieren();
        return true;
    }

    /**
     * Setzt einen pausierten Countdown fort.
     *
     * @return {@code true}, wenn der Countdown fortgesetzt wurde,
     *         andernfalls {@code false}
     */
    public boolean fortsetzen() {
        if (!countdown.istPausiert()) {
            return false;
        }
        countdown.fortsetzen();
        return true;
    }

    /**
     * Prüft, ob der Countdown momentan pausiert ist.
     *
     * @return {@code true}, wenn der Countdown pausiert ist,
     *         andernfalls {@code false}
     */
    public boolean istPausiert() {
        return countdown.istPausiert();
    }

    /**
     * Meldet dem Countdown den Ablauf einer Sekunde
     * für die aktuelle Nachricht.
     *
     * @see #sekundeVergangen(int)
     */
    public void sekundeVergangen() {
        sekundeVergangen(aktuellerIndex);
    }

    /**
     * Verarbeitet den Ablauf einer Sekunde für die angegebene
     * Nachricht. Verspätete Ereignisse vorheriger Nachrichten
     * sowie Ereignisse nach der Bewertung werden ignoriert.
     *
     * @param nachrichtenIndex der Index der zugehörigen Nachricht
     */
    public void sekundeVergangen(int nachrichtenIndex) {
        if (nachrichtenIndex != aktuellerIndex || !nachrichtGestartet
                || isAntwortBewertet() || rundeBeendet) {
            return;
        }
        countdown.sekundeVergangen();
    }

    /**
     * Übermittelt die Antwort für die aktuelle Nachricht.
     *
     * @param antwort die Antwort des Spielers
     * @return {@code true}, wenn die Antwort angenommen
     *         und bewertet wurde, andernfalls {@code false}
     * @throws NullPointerException wenn die Antwort {@code null} ist
     * @see #beantworteNachricht(Antwort, int)
     */
    public boolean beantworteNachricht(Antwort antwort) {
        return beantworteNachricht(antwort, aktuellerIndex);
    }

    /**
     * Prüft, ob die Antwort zur aktuellen Nachricht gehört
     * und noch angenommen werden darf.
     * Bei einer gültigen Eingabe wird der Countdown gestoppt
     * und die Antwort bewertet.
     * Verspätete oder mehrfach abgegebene Antworten werden abgelehnt.
     *
     * @param antwort die Antwort des Spielers
     * @param nachrichtenIndex der Index der zugehörigen Nachricht
     * @return {@code true}, wenn die Antwort angenommen
     *         und bewertet wurde, andernfalls {@code false}
     * @throws NullPointerException wenn die Antwort {@code null} ist
     */
    public boolean beantworteNachricht(Antwort antwort, int nachrichtenIndex) {
        Objects.requireNonNull(antwort);

        if (nachrichtenIndex != aktuellerIndex || !nachrichtGestartet
                || isAntwortBewertet() || rundeBeendet) {
            return false;
        }

        if (!countdown.antwortAnnehmen()) {
            return false;
        }

        return bewerteAntwort(antwort, countdown.getRestzeit());
    }

    /**
     * Bewertet die Antwort oder den Ablauf der verfügbaren Zeit.
     * Aktualisiert die Punkte, die verbleibenden Leben und
     * die Anzahl der richtigen Antworten.
     * Bei einer Spezialnachricht werden die erreichten Punkte
     * verdoppelt. Eine Nachricht wird höchstens einmal bewertet.
     *
     * @param antwort die Antwort des Spielers oder {@code null}
     *                bei einem Zeitablauf
     * @param restzeit die verbleibende Zeit in Sekunden
     * @return {@code true}, wenn die Bewertung durchgeführt wurde,
     *         andernfalls {@code false}
     */
    private synchronized boolean bewerteAntwort(Antwort antwort, int restzeit) {
        if (isAntwortBewertet() || leben == 0) {
            return false;
        }

        int gesamtzeit = schwierigkeitsgrad.getSekunden();
        boolean richtig = restzeit > 0
                && AntwortBewertung.istRichtig(getAktuelleNachricht(), antwort);

        int erhaltenePunkte = AntwortBewertung.berechnePunkte(
                richtig, restzeit, gesamtzeit);

        if (isSpezialnachricht()) {
            erhaltenePunkte *= 2;
        }

        punkte += erhaltenePunkte;
        leben = AntwortBewertung.berechneVerbleibendeLeben(leben, richtig);

        if (restzeit == 0) {
            ergebnis = Ergebnis.ZEIT_ABGELAUFEN;
        } else if (richtig) {
            ergebnis = Ergebnis.RICHTIG;
            richtigeAntworten++;
        } else {
            ergebnis = Ergebnis.FALSCH;
        }

        return true;
    }

    /**
     * Gibt das Bewertungsergebnis der aktuellen Nachricht zurück.
     *
     * @return das aktuelle Ergebnis
     */
    public Ergebnis getErgebnis() {
        return ergebnis;
    }

    /**
     * Prüft, ob die aktuelle Nachricht bereits bewertet wurde.
     *
     * @return {@code true}, wenn eine Bewertung vorliegt,
     *         andernfalls {@code false}
     */
    public boolean isAntwortBewertet() {
        return ergebnis != Ergebnis.OFFEN;
    }

    /**
     * Prüft, ob die Spielrunde beendet wurde.
     *
     * @return {@code true}, wenn die Runde beendet ist,
     *         andernfalls {@code false}
     */
    public boolean isRundeBeendet() {
        return rundeBeendet;
    }

    /**
     * Prüft, ob die Erklärung zur aktuellen Nachricht
     * angezeigt werden soll.
     *
     * @return {@code true}, wenn die Nachricht bewertet wurde
     *         und die Runde noch nicht beendet ist
     */
    public boolean isErklaerungSichtbar() {
        return isAntwortBewertet() && !rundeBeendet;
    }

    /**
     * Wechselt nach der Bewertung zur nächsten Nachricht
     * oder beendet die Spielrunde.
     * Die Runde endet, wenn keine Leben mehr vorhanden sind
     * oder die letzte Nachricht bewertet wurde.
     * Der Countdown der nächsten Nachricht wird anschließend
     * über {@link #starteAktuelleNachricht()} gestartet.
     *
     * @return {@code true}, wenn zur nächsten Nachricht
     *         gewechselt oder die Runde beendet wurde,
     *         andernfalls {@code false}
     */
    public boolean weiter() {
        if (!isAntwortBewertet() || rundeBeendet) {
            return false;
        }

        if (leben == 0 || aktuellerIndex == nachrichten.size() - 1) {
            rundeBeendet = true;
            return true;
        }

        aktuellerIndex++;
        ergebnis = Ergebnis.OFFEN;
        nachrichtGestartet = false;
        return true;
    }
}
