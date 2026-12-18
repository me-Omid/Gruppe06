/**
 * Verbindet die GUI mit der Spiellogik.
 * Die GUI ruft hier Methoden auf, der Controller aktualisiert die GUI.
 */
public class SpielController {

    private final HangmanGUI gui;
    private final Wortbestand wortbestand;
    private Spielrunde aktuelleRunde;

    public SpielController(HangmanGUI gui, Wortbestand wortbestand) {
        this.gui = gui;
        this.wortbestand = wortbestand;
    }

    /** Oeffnet die Levelauswahl (Aufruf von der Startseite). */
    public void oeffneLevelauswahl() {
        gui.zeigeLevelauswahl();
    }

    /** Startet eine neue Runde mit dem gewaehlten Schwierigkeitsgrad. */
    public void starteRunde(Schwierigkeitsgrad grad) {
        Wort wort = wortbestand.waehleWort(grad, null);
        starteRundeMitWort(wort);
    }

    private void starteRundeMitWort(Wort wort) {
        if (wort == null) {
            gui.zeigeMeldung("No matching word available.");
            gui.zeigeLevelauswahl();
            return;
        }
        aktuelleRunde = new Spielrunde(wort);
        gui.zeigeNeueRunde(aktuelleRunde);
    }

    /** Verarbeitet einen Rateversuch und aktualisiert die Anzeige. */
    public void rateBuchstabe(String eingabe) {
        if (aktuelleRunde == null) {
            return;
        }
        RateErgebnis ergebnis = aktuelleRunde.rateBuchstabe(eingabe);
        switch (ergebnis) {
            case UNGUELTIG:
                gui.zeigeMeldung("Invalid input. Please enter a single letter (A-Z).");
                return;
            case BEREITS_GERATEN:
                gui.zeigeMeldung("You already guessed that letter.");
                return;
            case RUNDE_BEENDET:
                return;
            case TREFFER:
                gui.aktualisiereSpielanzeige(aktuelleRunde);
                gui.blitzeTreffer();
                break;
            case FEHLER:
            default:
                gui.aktualisiereSpielanzeige(aktuelleRunde);
        }

        if (aktuelleRunde.gibStatus() == Spielstatus.GEWONNEN) {
            gui.zeigeErgebnis(Spielstatus.GEWONNEN, aktuelleRunde.gibLoesung());
        } else if (aktuelleRunde.gibStatus() == Spielstatus.VERLOREN) {
            gui.zeigeErgebnis(Spielstatus.VERLOREN, aktuelleRunde.gibLoesung());
        }
    }

    /** Fordert den naechsten Hinweis an (max. 3 pro Runde). */
    public void nutzeHinweis() {
        if (aktuelleRunde == null) {
            return;
        }
        String hinweis = aktuelleRunde.gibNaechstenHinweis();
        if (hinweis == null) {
            gui.setzeHinweisButtonAktiv(false);
            gui.zeigeMeldung("No more hints available.");
            return;
        }
        gui.zeigeHinweis(hinweis);
        gui.setzeHinweisButtonAktiv(aktuelleRunde.gibVerbleibendeHinweise() > 0);

        // Auf HARD deckt jeder Hinweis zusaetzlich einen Buchstaben auf.
        if (aktuelleRunde.gibWort().gibSchwierigkeitsgrad() == Schwierigkeitsgrad.HARD) {
            boolean fertig = aktuelleRunde.deckeEinenBuchstabenAuf();
            gui.aktualisiereSpielanzeige(aktuelleRunde);
            gui.blitzeTreffer();
            if (fertig || aktuelleRunde.gibStatus() == Spielstatus.GEWONNEN) {
                gui.zeigeErgebnis(Spielstatus.GEWONNEN, aktuelleRunde.gibLoesung());
            }
        }
    }

    /** Startet eine weitere Runde mit gleichem Grad, aber neuem Wort. */
    public void starteWeitereRunde() {
        if (aktuelleRunde == null) {
            gui.zeigeStartseite();
            return;
        }
        Schwierigkeitsgrad grad = aktuelleRunde.gibWort().gibSchwierigkeitsgrad();
        Wort vorheriges = aktuelleRunde.gibWort();
        Wort neuesWort = wortbestand.waehleWort(grad, vorheriges);
        starteRundeMitWort(neuesWort);
    }

    /** Beendet die laufende Runde und kehrt zur Hangman-Startseite zurueck. */
    public void zurStartseite() {
        if (aktuelleRunde != null) {
            aktuelleRunde.beende();
        }
        aktuelleRunde = null;
        gui.zeigeStartseite();
    }
}
