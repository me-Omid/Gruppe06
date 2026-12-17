package gui;

import daten.Nachricht;
import java.awt.*;
import java.util.Objects;
import javax.swing.*;
import javax.swing.event.HyperlinkEvent;
import logik.Antwort;
import logik.Spielrunde;

/**
 * Stellt die grafische Oberfläche einer laufenden Spielrunde dar.
 * Das Panel zeigt die aktuelle Nachricht, die verbleibende Zeit,
 * die Leben, die Punkte und das Bewertungsergebnis an.
 * Es ermöglicht die Beantwortung von Nachrichten, das Pausieren
 * des Spiels und den Wechsel zur nächsten Nachricht.
 *
 * @see Spielrunde
 * @see CountdownSteuerung
 * @see Tonsteuerung
 * @see PausePanel
 * @see SpezialnachrichtPanel
 */
public class SpielPanel extends JPanel {

    /**
     * Farbe für positive Rückmeldungen und Bedienelemente.
     */
    private static final Color GRUEN = new Color(36, 112, 78);

    /**
     * Farbe für negative Rückmeldungen und Zeitwarnungen.
     */
    private static final Color ROT = new Color(180, 40, 40);

    /**
     * Standardschriftart der Spieloberfläche.
     */
    private static final Font SCHRIFT =
            new Font("Comic Sans MS", Font.BOLD, 18);

    /**
     * Platzhalter für einen anklickbaren Übungslink.
     */
    private static final String LINK = "[\u00DCbungslink]";

    /**
     * Kennung der normalen Spielansicht.
     */
    private static final String SPIEL = "A03";

    /**
     * Kennung der Ansicht für Spezialnachrichten.
     */
    private static final String SPEZIAL = "A05";

    /**
     * Kennung der Pausenansicht.
     */
    private static final String PAUSE = "A06";

    /**
     * Verwaltet den Wechsel zwischen den verschiedenen Ansichten.
     */
    private final CardLayout kartenLayout = new CardLayout();

    /**
     * Aktuelle Spielrunde mit den zugehörigen Spieldaten.
     */
    private final Spielrunde runde;

    /**
     * Steuerung des Countdowns und der Zeitereignisse.
     */
    private final CountdownSteuerung steuerung;

    /**
     * Aktion, die nach dem Ende der Spielrunde ausgeführt wird.
     */
    private final Runnable rundenende;

    /**
     * Steuerung der Soundeffekte.
     */
    private final Tonsteuerung ton;

    /**
     * Index der Nachricht, für die zuletzt die Tonwiedergabe
     * ausgelöst wurde.
     */
    private int letzterTonIndex = -1;

    /**
     * Index der zuletzt vorbereiteten Nachricht.
     */
    private int letzterStartIndex = -1;

    /**
     * Anzeige der Nachrichtennummer, der Leben und der Punkte.
     */
    private final JLabel status = new JLabel();

    /**
     * Anzeige der verbleibenden Zeit in Sekunden.
     */
    private final JLabel zeit = new JLabel();

    /**
     * Anzeige des Bewertungsergebnisses.
     */
    private final JLabel ergebnis =
            new JLabel("", JLabel.CENTER);

    /**
     * Anzeigebereich für Nachrichten und Erklärungen.
     */
    private final JEditorPane text =
            new JEditorPane("text/html", "");

    /**
     * Zuletzt angezeigter Text zur Vermeidung
     * unnötiger Aktualisierungen.
     */
    private String letzterText = "";

    /**
     * Unterer Bereich mit den Schaltflächen des Spiels.
     */
    private final JPanel unten =
            new JPanel(new GridLayout(1, 4, 10, 0));

    /**
     * Schaltfläche für die Antwort Echt.
     */
    private JButton echt;

    /**
     * Schaltfläche für die Antwort Betrug.
     */
    private JButton betrug;

    /**
     * Schaltfläche zum Pausieren der Spielrunde.
     */
    private final JButton pause = knopf("Pause");

    /**
     * Schaltfläche zum Fortfahren nach einer Bewertung.
     */
    private final JButton weiter = knopf("Weiter");

    /**
     * Erstellt die Spieloberfläche mit einer eigenen Tonsteuerung.
     * Beim Abbruch wird standardmäßig das Fenster geschlossen.
     *
     * @param runde die aktuelle Spielrunde
     * @param rundenende die Aktion nach dem Ende der Runde
     * @throws NullPointerException wenn die Runde oder die
     *         Aktion für das Rundenende {@code null} ist
     */
    public SpielPanel(Spielrunde runde, Runnable rundenende) {

        this(runde, rundenende, null);
    }

    /**
     * Erstellt die Spieloberfläche mit einer Abbruchaktion
     * und einer eigenen Tonsteuerung.
     *
     * @param runde die aktuelle Spielrunde
     * @param rundenende die Aktion nach dem Ende der Runde
     * @param abbrechen die Aktion beim Abbruch oder {@code null}
     *                  für das Schließen des Fensters
     * @throws NullPointerException wenn die Runde oder die
     *         Aktion für das Rundenende {@code null} ist
     */
    public SpielPanel(Spielrunde runde, Runnable rundenende,
                      Runnable abbrechen) {

        this(runde, rundenende, abbrechen, new Tonsteuerung());
    }

    /**
     * Erstellt die vollständige Spieloberfläche mit Statusanzeige,
     * Nachrichtenbereich, Schaltflächen, Pausenansicht und
     * einer Ansicht für Spezialnachrichten.
     * Die Countdown-Steuerung wird mit der Spielrunde verbunden.
     *
     * @param runde die aktuelle Spielrunde
     * @param rundenende die Aktion nach dem Ende der Runde
     * @param abbrechen die Aktion beim Abbruch oder {@code null}
     *                  für das Schließen des Fensters
     * @param ton die zu verwendende Tonsteuerung
     * @throws NullPointerException wenn die Runde, die Tonsteuerung
     *         oder die Aktion für das Rundenende {@code null} ist
     */
    public SpielPanel(Spielrunde runde, Runnable rundenende,
                      Runnable abbrechen, Tonsteuerung ton) {

        setLayout(kartenLayout);

        this.ton = Objects.requireNonNull(ton);
        this.runde = Objects.requireNonNull(runde);
        this.rundenende = Objects.requireNonNull(rundenende);

        steuerung = new CountdownSteuerung(
                runde, this::aktualisieren);

        JPanel spiel = new JPanel(new BorderLayout(12, 16));

        spiel.setBackground(new Color(232, 247, 235));

        spiel.setBorder(BorderFactory.createEmptyBorder(
                20, 24, 20, 24));

        // Oberer Bereich
        JPanel oben = new JPanel(new BorderLayout());

        oben.setOpaque(false);

        status.setFont(SCHRIFT);
        zeit.setFont(SCHRIFT);

        oben.add(status, BorderLayout.WEST);
        oben.add(zeit, BorderLayout.EAST);

        spiel.add(oben, BorderLayout.NORTH);

        // Nachrichtenbereich
        JPanel mitte = new JPanel(new BorderLayout(0, 12));

       mitte.setOpaque(false);

        ergebnis.setFont(SCHRIFT.deriveFont(24f));
        ergebnis.setVisible(false);

        mitte.add(ergebnis, BorderLayout.NORTH);

        text.setEditable(false);

        text.putClientProperty(
                JEditorPane.HONOR_DISPLAY_PROPERTIES, true);

        text.setFont(SCHRIFT.deriveFont(Font.PLAIN, 20f));

        text.setMargin(new Insets(12, 16, 12, 16));

        // Klick auf den Uebungslink
        text.addHyperlinkListener(e -> {

            if (e.getEventType()
                    == HyperlinkEvent.EventType.ACTIVATED
                    && "#uebung".equals(e.getDescription())) {

                warnungZeigen();
            }
        });

        JScrollPane feld = new JScrollPane(text);

        feld.setBorder(
                BorderFactory.createLineBorder(GRUEN, 2));

        mitte.add(feld, BorderLayout.CENTER);

        spiel.add(mitte, BorderLayout.CENTER);

        // Unterer Bereich
        unten.setOpaque(false);

        spiel.add(unten, BorderLayout.SOUTH);

        Runnable abbruch = abbrechen == null
                ? this::fensterSchliessen : abbrechen;

        add(spiel, SPIEL);

        // A05 Spezialnachricht
        add(new SpezialnachrichtPanel(
                this::nachrichtStarten), SPEZIAL);

        // A06 Pause
        add(new PausePanel(
                this::fortsetzen, abbruch, ton), PAUSE);

        pause.addActionListener(e -> pauseZeigen());

        weiter.addActionListener(e -> naechsteNachricht());
    }

    /**
     * Erstellt eine Schaltfläche mit einheitlicher Schrift,
     * Hintergrundfarbe und Größe.
     *
     * @param name die Beschriftung der Schaltfläche
     * @return die formatierte Schaltfläche
     */
    private JButton knopf(String name) {

        JButton button = new JButton(name);

        button.setFont(SCHRIFT);

        button.setBackground(Color.WHITE);

        button.setForeground(GRUEN);

        button.setPreferredSize(new Dimension(150, 50));

        return button;
    }

    /**
     * Bereitet die aktuelle Nachricht für die Anzeige vor.
     * Bei einer Spezialnachricht wird zunächst die zugehörige
     * Hinweisansicht angezeigt.
     * Ein mehrfacher Start derselben Nachricht wird verhindert.
     */
    public void starten() {

        int index = runde.getAktuellerIndex();

        if (index == letzterStartIndex) {
            return;
        }

        letzterStartIndex = index;

        if (runde.isSpezialnachricht()) {

            kartenLayout.show(this, SPEZIAL);

        } else {

            nachrichtStarten();
        }
    }

    /**
     * Erstellt die Antwortschaltflächen für die aktuelle Nachricht,
     * zeigt die Spielansicht an und startet den Countdown.
     * Der Nachrichtenindex wird für die Verarbeitung der
     * jeweiligen Antwort gespeichert.
     */
    private void nachrichtStarten() {

        int index = runde.getAktuellerIndex();

        echt = knopf("Echt");
        betrug = knopf("Betrug");

        echt.addActionListener(e ->
                steuerung.antwortAnnehmen(
                        Antwort.ECHT, index));

        betrug.addActionListener(e ->
                steuerung.antwortAnnehmen(
                        Antwort.BETRUG, index));

        unten.removeAll();

        unten.add(echt);
        unten.add(betrug);
        unten.add(pause);
        unten.add(weiter);

        unten.revalidate();
        unten.repaint();

        kartenLayout.show(this, SPIEL);

        steuerung.starten();
    }

    /**
     * Zeigt nach dem Anklicken eines Übungslinks einen Warnhinweis.
     * Während der Anzeige wird der Countdown pausiert.
     * Es wird keine externe Webseite geöffnet.
     * Nach dem Schließen des Dialogs wird der Countdown fortgesetzt,
     * sofern das Panel weiterhin angezeigt wird.
     */
    private void warnungZeigen() {

        if (!steuerung.pausieren()) {
            return;
        }

        try {

            JOptionPane.showMessageDialog(
                    this,
                    "Dieser Link ist nur eine \u00DCbung.\n"
                    + "Pr\u00FCfe zuerst den Absender "
                    + "und das Linkziel.\n"
                    + "Es wurde keine Webseite ge\u00F6ffnet.",
                    "Vorsicht bei Links!",
                    JOptionPane.WARNING_MESSAGE
            );

        } finally {

            if (isShowing()) {
                steuerung.fortsetzen();
            }
        }
    }

    /**
     * Aktualisiert die Spieloberfläche anhand des aktuellen
     * Zustands der Spielrunde.
     * Die Methode aktualisiert die Statusanzeige, die Restzeit,
     * die Schaltflächen und den Inhalt des Nachrichtenbereichs.
     * Bei höchstens fünf verbleibenden Sekunden wird die
     * Zeitanzeige rot dargestellt.
     */
    private void aktualisieren() {

        boolean pausiert = runde.istPausiert();

        boolean bewertet = runde.isAntwortBewertet();

        int sekunden = runde.getRestzeit();

        status.setText(
                "Nachricht " + runde.getNachrichtenNummer()
                + " / " + runde.getAnzahlNachrichten()
                + "     Leben " + runde.getLeben()
                + "     Punkte " + runde.getPunkte());

        zeit.setText(sekunden + " s");

        zeit.setForeground(sekunden <= 5 ? ROT : GRUEN);

        echt.setEnabled(!pausiert && !bewertet);

        betrug.setEnabled(!pausiert && !bewertet);

        pause.setEnabled(!pausiert && !bewertet);

        weiter.setEnabled(bewertet);

        ergebnis.setVisible(bewertet);

        String inhalt;

        if (pausiert) {

            inhalt = "Spiel pausiert";

        } else if (bewertet) {

            zeigeErgebnis();

            ergebnisTonAbspielen();

            inhalt = erklaerungstext();

        } else {

            inhalt = nachrichtentext();
        }

        if (!inhalt.equals(letzterText)) {

            letzterText = inhalt;

            text.setText(
                    "<html><body>" + inhalt + "</body></html>");

            text.setCaretPosition(0);
        }
    }

    /**
     * Ersetzt HTML-Sonderzeichen durch die entsprechenden
     * Zeichenreferenzen, damit die übergebenen Inhalte
     * als normaler Text dargestellt werden.
     *
     * @param wert der ursprüngliche Text
     * @return der für die HTML-Darstellung vorbereitete Text
     */
    private String alsText(String wert) {

        return wert.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;");
    }

    /**
     * Erstellt den formatierten Text der aktuellen Nachricht
     * mit Absender, Betreff und Inhalt.
     * Vor der Bewertung werden Übungslinks anklickbar dargestellt.
     * Bei einer Spezialnachricht erscheint zusätzlich ein Hinweis
     * auf die doppelte Punktzahl.
     *
     * @return der formatierte Nachrichtentext als HTML-Inhalt
     */
    private String nachrichtentext() {

        Nachricht n = runde.getAktuelleNachricht();

        String inhalt = alsText(n.getInhalt());

        if (!runde.isAntwortBewertet()) {

            inhalt = inhalt.replace(
                    LINK,
                    "<a href='#uebung'>" + LINK + "</a>");
        }

        String bonus = runde.isSpezialnachricht()
                ? "<b>Doppelte Punkte!</b><br>" : "";

        return bonus
                + "Von: " + alsText(n.getAbsender())
                + "<br>Betreff: " + alsText(n.getBetreff())
                + "<br><br>" + inhalt;
    }

    /**
     * Übergibt das aktuelle Bewertungsergebnis an die Tonsteuerung.
     * Der Aufruf erfolgt höchstens einmal pro Nachricht,
     * auch wenn die Ansicht mehrfach aktualisiert wird.
     */
    private void ergebnisTonAbspielen() {

        int index = runde.getAktuellerIndex();

        if (index == letzterTonIndex) {
            return;
        }

        letzterTonIndex = index;

        ton.abspielen(runde.getErgebnis());
    }

    /**
     * Zeigt das Ergebnis der aktuellen Nachricht an.
     * Richtige Antworten werden grün dargestellt.
     * Falsche Antworten und ein Zeitablauf werden rot dargestellt.
     * Bei einem offenen Ergebnis bleibt die Anzeige verborgen.
     */
    private void zeigeErgebnis() {

        ergebnis.setForeground(ROT);

        switch (runde.getErgebnis()) {

            case RICHTIG -> {

                ergebnis.setText("Richtig!");

                ergebnis.setForeground(GRUEN);
            }

            case FALSCH -> ergebnis.setText("Falsch!");

            case ZEIT_ABGELAUFEN ->
                    ergebnis.setText("Zeit abgelaufen!");

            case OFFEN -> ergebnis.setVisible(false);
        }
    }

    /**
     * Erstellt die Erklärung zur aktuellen Nachricht.
     * Die richtige Antwort und die einzelnen Erkennungsmerkmale
     * werden zusammen mit dem ursprünglichen Nachrichtentext
     * dargestellt.
     *
     * @return der formatierte Erklärungstext als HTML-Inhalt
     */
    private String erklaerungstext() {

        Nachricht n = runde.getAktuelleNachricht();

        String loesung = n.getLoesung() == Antwort.ECHT
                ? "Echt" : "Betrug";

        StringBuilder ausgabe = new StringBuilder();

        ausgabe.append("<b>Richtige Antwort: ")
               .append(loesung)
               .append("</b><br>Woran erkennst du das?<br>");

        for (String merkmal : n.getErklaerung().split(",")) {

            ausgabe.append("&#8226; ")
                   .append(alsText(merkmal.trim()))
                   .append("<br>");
        }

        return ausgabe.append("<br>")
                      .append(nachrichtentext())
                      .toString();
    }

    /**
     * Pausiert den Countdown und wechselt bei erfolgreicher
     * Unterbrechung zur Pausenansicht.
     */
    private void pauseZeigen() {

        if (steuerung.pausieren()) {

            kartenLayout.show(this, PAUSE);
        }
    }

    /**
     * Setzt den Countdown fort und wechselt bei erfolgreicher
     * Fortsetzung zurück zur Spielansicht.
     */
    private void fortsetzen() {

        if (steuerung.fortsetzen()) {

            kartenLayout.show(this, SPIEL);
        }
    }

    /**
     * Fragt den Spieler, ob die laufende Runde verlassen werden soll.
     * Ein laufender Countdown wird während der Rückfrage pausiert.
     * Bei einer Ablehnung wird der Countdown nur dann fortgesetzt,
     * wenn er vor der Rückfrage aktiv war.
     *
     * @return {@code true}, wenn das Verlassen bestätigt wurde,
     *         andernfalls {@code false}
     */
    public boolean verlassenBestaetigen() {

        boolean warAktiv = steuerung.pausieren();

        boolean bestaetigt = PausePanel.abbruchBestaetigen(this);

        if (!bestaetigt && warAktiv) {

            steuerung.fortsetzen();
        }

        return bestaetigt;
    }

    /**
     * Schließt das übergeordnete Fenster des Spielpanels,
     * sofern ein solches Fenster vorhanden ist.
     */
    private void fensterSchliessen() {

        Window fenster = SwingUtilities.getWindowAncestor(this);

        if (fenster != null) {
            fenster.dispose();
        }
    }

    /**
     * Wechselt nach einer Bewertung zur nächsten Nachricht.
     * Wenn die Spielrunde beendet ist, werden der Timer
     * und die Tonwiedergabe gestoppt und anschließend
     * die Aktion für das Rundenende ausgeführt.
     */
    private void naechsteNachricht() {

        if (!runde.weiter()) {
            return;
        }

        if (runde.isRundeBeendet()) {

            stoppen();

            rundenende.run();

        } else {

            starten();
        }
    }

    /**
     * Stoppt den Swing-Timer und die aktuelle Tonwiedergabe.
     */
    public void stoppen() {

        steuerung.stoppen();

        ton.stoppen();
    }
}