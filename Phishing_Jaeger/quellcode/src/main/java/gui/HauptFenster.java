package gui;

import daten.NachrichtenKatalog;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import logik.Schwierigkeitsgrad;
import logik.Spiel;
import logik.Spielrunde;

/**
 * Hauptfenster des Spiels Phishing-Jäger.
 * Die Klasse verwaltet die verschiedenen Ansichten des Spiels
 * und den Wechsel zwischen Startbildschirm, Stufenauswahl,
 * Spielrunde und Ergebnisansicht.
 * Sie verbindet die grafische Benutzeroberfläche mit der
 * Spiellogik und behandelt das Schließen des Fensters.
 *
 * @see Spiel
 * @see Spielrunde
 * @see StartPanel
 * @see SchwierigkeitsPanel
 * @see SpielPanel
 * @see ErgebnisPanel
 */
public class HauptFenster extends JFrame {

    /**
     * Kennung des Startbildschirms.
     */
    private static final String START = "A01";

    /**
     * Kennung der Auswahl des Schwierigkeitsgrades.
     */
    private static final String STUFENWAHL = "A02";

    /**
     * Kennung der Spielansicht.
     */
    private static final String SPIEL = "A03";

    /**
     * Kennung der Ergebnisansicht.
     */
    private static final String ERGEBNIS = "A07";

    /**
     * Verwaltet den Wechsel zwischen den verschiedenen Ansichten.
     */
    private final CardLayout kartenLayout = new CardLayout();

    /**
     * Enthält die einzelnen Ansichten des Spiels.
     */
    private final JPanel karten = new JPanel(kartenLayout);

    /**
     * Katalog zum Laden und Verwalten der Nachrichten.
     */
    private final NachrichtenKatalog katalog =
            new NachrichtenKatalog();

    /**
     * Verwaltet das Spiel und die aktuelle Spielrunde.
     */
    private final Spiel spiel;

    /**
     * Gemeinsame Tonsteuerung für die Spielansichten.
     */
    private final Tonsteuerung ton = new Tonsteuerung();

    /**
     * Startbildschirm des Spiels.
     */
    private final StartPanel startPanel;

    /**
     * Ansicht der aktuellen Spielrunde oder {@code null},
     * wenn keine Spielansicht vorhanden ist.
     */
    private SpielPanel spielPanel;

    /**
     * Ergebnisansicht der abgeschlossenen Spielrunde
     * oder {@code null}, wenn keine Ergebnisansicht vorhanden ist.
     */
    private ErgebnisPanel ergebnisPanel;

    /**
     * Erstellt das Hauptfenster ohne vorgegebenen Spielernamen
     * und ohne externe Rückkehraktion.
     */
    public HauptFenster() {
        this("");
    }

    /**
     * Erstellt das Hauptfenster mit dem angegebenen Spielernamen
     * und ohne externe Rückkehraktion.
     *
     * @param spielername der Name des Spielers
     */
    public HauptFenster(String spielername) {
        this(spielername, null);
    }

    /**
     * Erstellt das Hauptfenster und initialisiert die Spiellogik,
     * den Startbildschirm und die Stufenauswahl.
     * Die Fenstergröße und die Mindestgröße werden auf
     * 800 mal 600 Pixel festgelegt.
     * Beim Schließen des Fensters wird eine vorhandene
     * Rückkehraktion ausgeführt.
     *
     * @param spielername der Name des Spielers oder {@code null},
     *                    wenn kein Name übergeben wurde
     * @param rueckkehraktion die nach dem Schließen des Fensters
     *                        auszuführende Aktion oder {@code null}
     */
    public HauptFenster(String spielername,
                        Runnable rueckkehraktion) {

        super("Phishing-J\u00E4ger");

        String name = spielername == null ? "" : spielername;

        spiel = new Spiel(name, katalog, this::dispose);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        setMinimumSize(new Dimension(800, 600));

        setSize(800, 600);

        setLocationRelativeTo(null);

        setContentPane(karten);

        startPanel = new StartPanel(
                name,
                this::zeigeStufenwahl,
                spiel::zurueckZurSammlung
        );

        SchwierigkeitsPanel stufenPanel =
                new SchwierigkeitsPanel(
                        this::rundeStarten,
                        this::zeigeStart
                );

        karten.add(startPanel, START);
        karten.add(stufenPanel, STUFENWAHL);

        zeigeStart();

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent ereignis) {
                schliessenAnfragen();
            }

            @Override
            public void windowClosed(WindowEvent ereignis) {

                if (rueckkehraktion != null) {
                    rueckkehraktion.run();
                }
            }
        });
    }

    /**
     * Behandelt die Anfrage zum Schließen des Fensters.
     * Bei einer vorhandenen Spielansicht wird zunächst
     * eine Bestätigung eingeholt.
     * Bei einer Ablehnung bleibt das Fenster geöffnet.
     * Andernfalls wird das Spiel verlassen.
     */
    private void schliessenAnfragen() {

        if (spielPanel != null
                && !spielPanel.verlassenBestaetigen()) {
            return;
        }

        spiel.zurueckZurSammlung();
    }

    /**
     * Zeigt den Startbildschirm an und aktualisiert
     * die Anzeige des aktuellen Tonstatus.
     */
    public void zeigeStart() {

        startPanel.setTonAn(ton.istTonAn());

        kartenLayout.show(karten, START);
    }

    /**
     * Zeigt die Auswahl des Schwierigkeitsgrades an.
     */
    public void zeigeStufenwahl() {

        kartenLayout.show(karten, STUFENWAHL);
    }

    /**
     * Versucht, eine neue Spielrunde mit dem gewählten
     * Schwierigkeitsgrad zu starten.
     * Dazu werden die Nachrichten geladen und die Spielansicht
     * erstellt. Anschließend wird die erste Nachricht vorbereitet.
     * Wenn bereits eine Spiel- oder Ergebnisansicht vorhanden ist,
     * wird kein weiterer Start durchgeführt.
     * Bei einem Ladefehler oder einem fehlgeschlagenen Rundenstart
     * wird eine Fehlermeldung angezeigt.
     *
     * @param stufe der gewählte Schwierigkeitsgrad
     */
    public void rundeStarten(Schwierigkeitsgrad stufe) {

        if (spielPanel != null || ergebnisPanel != null) {
            return;
        }

        if (!katalog.laden("/nachrichten.txt")) {

            fehler("Die Nachrichten konnten nicht geladen werden.");

            return;
        }

        if (!spiel.starteNeueRunde(stufe)) {

            fehler("Die Runde konnte nicht gestartet werden.\n"
                    + "Bitte pr\u00FCfe die Nachrichten dieser Stufe.");

            return;
        }

        Spielrunde runde = spiel.getAktuelleRunde();

        spielPanel = new SpielPanel(
                runde,
                () -> rundeBeenden(runde),
                spiel::zurueckZurSammlung,
                ton
        );

        karten.add(spielPanel, SPIEL);

        kartenLayout.show(karten, SPIEL);

        spielPanel.starten();
    }

    /**
     * Beendet die Darstellung der abgeschlossenen Spielrunde.
     * Der Timer und die Tonwiedergabe werden gestoppt.
     * Anschließend wird die Ergebnisansicht erstellt und angezeigt.
     * Die bisherige Spielansicht wird aus dem Fenster entfernt.
     *
     * @param runde die abgeschlossene Spielrunde
     */
    private void rundeBeenden(Spielrunde runde) {

        spielPanel.stoppen();

        ergebnisPanel = new ErgebnisPanel(
                spiel.getSpielername(),
                runde,
                this::nochmalSpielen,
                spiel::zurueckZurSammlung
        );

        karten.add(ergebnisPanel, ERGEBNIS);

        kartenLayout.show(karten, ERGEBNIS);

        karten.remove(spielPanel);

        spielPanel = null;
    }

    /**
     * Wechselt von der Ergebnisansicht zurück zur Stufenauswahl.
     * Die bisherige Ergebnisansicht wird entfernt,
     * damit eine neue Spielrunde gestartet werden kann.
     */
    private void nochmalSpielen() {

        if (ergebnisPanel == null) {
            return;
        }

        zeigeStufenwahl();

        karten.remove(ergebnisPanel);

        ergebnisPanel = null;
    }

    /**
     * Zeigt eine Fehlermeldung in einem Dialogfenster an.
     *
     * @param meldung der anzuzeigende Fehlertext
     */
    private void fehler(String meldung) {

        JOptionPane.showMessageDialog(
                this,
                meldung,
                "Fehler",
                JOptionPane.ERROR_MESSAGE
        );
    }

    /**
     * Schließt das Hauptfenster und gibt die zugehörigen
     * Fensterressourcen frei.
     * Eine vorhandene Spielansicht wird vorher gestoppt.
     * Wenn keine Spielansicht vorhanden ist, wird die
     * Tonwiedergabe beendet.
     */
    @Override
    public void dispose() {

        if (spielPanel != null) {

            spielPanel.stoppen();

        } else {

            ton.stoppen();
        }

        super.dispose();
    }
}
