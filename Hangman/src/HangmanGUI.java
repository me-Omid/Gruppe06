import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.Container;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.RenderingHints;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 * Grafische Oberflaeche des Hangman-Spiels.
 * Enthaelt alle Seiten: Startseite, Levelauswahl, Spielseite, Ergebnisseite.
 * Bunt, mit abgerundeten Karten und kleinen Animationen.
 */
public class HangmanGUI extends JFrame {

    private static final String KARTE_START = "start";
    private static final String KARTE_LEVEL = "level";
    private static final String KARTE_LADEN = "laden";
    private static final String KARTE_SPIEL = "spiel";
    private static final String KARTE_ERGEBNIS = "ergebnis";

    private static final int LADE_MS = 1300;

    // ---- Farben ----
    private static final Color KARTE = new Color(0x22, 0x32, 0x4d, 244);
    private static final Color TEXT_DUNKEL = new Color(0xee, 0xf3, 0xfb);
    private static final Color TEXT_GRAU = new Color(0xa9, 0xbb, 0xd6);
    private static final Color AKZENT = new Color(0xd8, 0xc2, 0x8a);

    private static final Color[] GRAD_START = {new Color(0x0f, 0x1c, 0x33), new Color(0x24, 0x43, 0x6f)};
    private static final Color[] GRAD_LEVEL = {new Color(0x0f, 0x1c, 0x33), new Color(0x24, 0x43, 0x6f)};
    private static final Color[] GRAD_SPIEL = {new Color(0x0f, 0x1c, 0x33), new Color(0x24, 0x43, 0x6f)};
    private static final Color[] GRAD_SIEG = {new Color(0x0f, 0x1c, 0x33), new Color(0x24, 0x43, 0x6f)};
    private static final Color[] GRAD_VERLOREN = {new Color(0x0f, 0x1c, 0x33), new Color(0x24, 0x43, 0x6f)};

    private static final Color GRUEN = new Color(0x2f, 0x4f, 0x7a);
    private static final Color ORANGE = new Color(0xd8, 0xc2, 0x8a);
    private static final Color ROT = new Color(0xd8, 0xc2, 0x8a);
    private static final Color BLAU = new Color(0x2f, 0x4f, 0x7a);
    private static final Color VIOLETT = new Color(0x2f, 0x4f, 0x7a);
    private static final Color GRAU = new Color(0x26, 0x3a, 0x58);

    private static final Color[] KONFETTI_FARBEN = {
            new Color(0xee, 0xf3, 0xfb), new Color(0xd8, 0xc2, 0x8a),
            new Color(0xa9, 0xbb, 0xd6), new Color(0x6f, 0x8a, 0xb3),
            new Color(0xf5, 0xf7, 0xfb), new Color(0xc9, 0xd8, 0xea),
            new Color(0xd8, 0xc2, 0x8a), new Color(0x8f, 0xa6, 0xc8)
    };

    private final String spielername;
    private final Runnable rueckkehrAktion;

    private final CardLayout kartenLayout = new CardLayout();
    private final JPanel karten = new JPanel(kartenLayout);
    private final Wortbestand wortbestand = new Wortbestand();
    private final SpielController controller;

    private GradientPanel ergebnisScreen;
    private final GalgenPanel startMascot = new GalgenPanel();
    private GalgenPanel ladeMascot;
    private JLabel ladeText;
    private boolean ladeLaeuft;

    // Widgets der Spielseite
    private final JLabel wortLabel = new FitLabel();
    private final JTextArea hinweisArea = new JTextArea();
    private final List<String> hinweise = new ArrayList<>();
    private final JLabel meldungLabel = new JLabel(" ");
    private final JLabel warnungLabel = new JLabel(" ");
    private final JLabel fehlversucheLabel = new JLabel();
    private Timer warnungBlink;
    private final GalgenPanel galgenPanel = new GalgenPanel();

    // ---- Responsive Skalierung (passt die Oberflaeche an die Fenstergroesse an) ----
    private final Map<JComponent, Font> basisFonts = new HashMap<>();
    private final Map<JComponent, Dimension> basisPref = new HashMap<>();
    private final Map<JComponent, Dimension> basisMax = new HashMap<>();
    private final Map<JComponent, Dimension> basisMin = new HashMap<>();
    private final Map<Box.Filler, Dimension[]> basisFiller = new HashMap<>();
    private double skala = 1.0;
    private int basisBreite;
    private int basisHoehe;
    private boolean basisErfasst;
    private final JButton hinweisButton = new VividButton("Hint", VIOLETT);
    private final JButton backButton = new VividButton("< Back", GRAU);
    private final JButton ratenButton = new VividButton("Guess", BLAU);
    private final JTextField eingabeFeld = new JTextField(3);

    // Widgets der Ergebnisseite
    private final JLabel ergebnisTitel = new JLabel();
    private final JLabel ergebnisWort = new JLabel();

    public HangmanGUI(String spielername, Runnable rueckkehrAktion) {
        this.spielername = spielername;
        this.rueckkehrAktion = rueckkehrAktion;
        this.controller = new SpielController(this, wortbestand);

        setTitle("Hangman");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);

        karten.add(baueStartseite(), KARTE_START);
        karten.add(baueLevelauswahl(), KARTE_LEVEL);
        karten.add(baueLadeseite(), KARTE_LADEN);
        karten.add(baueSpielseite(), KARTE_SPIEL);
        karten.add(baueErgebnisseite(), KARTE_ERGEBNIS);
        add(karten);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                aktualisiereSkalierung();
            }
        });
        SwingUtilities.invokeLater(this::initialisiereSkalierung);

        zeigeStartseite();
    }

    // ------------------------------------------------------------------ //
    //  Responsive Skalierung
    // ------------------------------------------------------------------ //

    /** Merkt sich die Ausgangsgroessen (Schriften und fixe Groessen). */
    private void initialisiereSkalierung() {
        basisBreite = Math.max(1, getContentPane().getWidth());
        basisHoehe = Math.max(1, getContentPane().getHeight());
        erfasseSkalierung(getContentPane());
        basisErfasst = true;
    }

    private void erfasseSkalierung(Component c) {
        if (c instanceof Box.Filler) {
            Box.Filler f = (Box.Filler) c;
            basisFiller.put(f, new Dimension[]{
                    f.getMinimumSize(), f.getPreferredSize(), f.getMaximumSize()});
        } else if (c instanceof JComponent) {
            JComponent jc = (JComponent) c;
            if (jc.getFont() != null) {
                basisFonts.put(jc, jc.getFont());
            }
            if (jc.isPreferredSizeSet()) {
                basisPref.put(jc, jc.getPreferredSize());
            }
            if (jc.isMaximumSizeSet()) {
                basisMax.put(jc, jc.getMaximumSize());
            }
            if (jc.isMinimumSizeSet()) {
                basisMin.put(jc, jc.getMinimumSize());
            }
        }
        if (c instanceof Container) {
            for (Component kind : ((Container) c).getComponents()) {
                erfasseSkalierung(kind);
            }
        }
    }

    /** Berechnet den Skalierungsfaktor aus der aktuellen Fenstergroesse. */
    private void aktualisiereSkalierung() {
        if (!basisErfasst) {
            return;
        }
        int w = getContentPane().getWidth();
        int h = getContentPane().getHeight();
        if (w <= 0 || h <= 0) {
            return;
        }
        double neu = Math.min(w / (double) basisBreite, h / (double) basisHoehe);
        if (Math.abs(neu - skala) < 0.001) {
            return;
        }
        skala = neu;
        wendeSkalierungAn();
    }

    private void wendeSkalierungAn() {
        for (Map.Entry<JComponent, Font> e : basisFonts.entrySet()) {
            Font b = e.getValue();
            e.getKey().setFont(b.deriveFont((float) (b.getSize2D() * skala)));
        }
        for (Map.Entry<JComponent, Dimension> e : basisPref.entrySet()) {
            e.getKey().setPreferredSize(skaliere(e.getValue()));
        }
        for (Map.Entry<JComponent, Dimension> e : basisMax.entrySet()) {
            e.getKey().setMaximumSize(skaliere(e.getValue()));
        }
        for (Map.Entry<JComponent, Dimension> e : basisMin.entrySet()) {
            e.getKey().setMinimumSize(skaliere(e.getValue()));
        }
        for (Map.Entry<Box.Filler, Dimension[]> e : basisFiller.entrySet()) {
            Dimension[] d = e.getValue();
            e.getKey().changeShape(skaliere(d[0]), skaliere(d[1]), skaliere(d[2]));
        }
        revalidate();
        repaint();
    }

    private Dimension skaliere(Dimension d) {
        return new Dimension(
                Math.max(1, Math.round(d.width * (float) skala)),
                Math.max(1, Math.round(d.height * (float) skala)));
    }

    // ------------------------------------------------------------------ //
    //  Seitenaufbau
    // ------------------------------------------------------------------ //

    private JPanel baueStartseite() {
        GradientPanel screen = new GradientPanel(GRAD_START[0], GRAD_START[1]);
        screen.setLayout(new GridBagLayout());

        CardPanel karte = new CardPanel(new BorderLayout(24, 10), KARTE);
        karte.setBorder(BorderFactory.createEmptyBorder(24, 34, 24, 34));

        GalgenPanel mascot = startMascot;
        mascot.setPreferredSize(new Dimension(250, 300));
        mascot.setFehlversucheSofort(6);
        karte.add(mascot, BorderLayout.WEST);

        JPanel rechts = new JPanel();
        rechts.setOpaque(false);
        rechts.setLayout(new BoxLayout(rechts, BoxLayout.Y_AXIS));

        JLabel titel = new JLabel("Hangman");
        titel.setFont(new Font("SansSerif", Font.BOLD, 56));
        titel.setForeground(TEXT_DUNKEL);
        titel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel untertitel = new JLabel("Guess the Word!");
        untertitel.setFont(new Font("SansSerif", Font.PLAIN, 22));
        untertitel.setForeground(TEXT_GRAU);
        untertitel.setAlignmentX(CENTER_ALIGNMENT);

        JButton startButton = new VividButton("Start", GRUEN);
        startButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        startButton.setPreferredSize(new Dimension(230, 52));
        startButton.setMaximumSize(new Dimension(230, 52));
        startButton.setAlignmentX(CENTER_ALIGNMENT);
        startButton.addActionListener(e -> zeigeLaden(() -> controller.oeffneLevelauswahl()));

        JButton homeButton = new VividButton("Back to Home", GRAU);
        homeButton.setFont(new Font("SansSerif", Font.PLAIN, 15));
        homeButton.setPreferredSize(new Dimension(230, 44));
        homeButton.setMaximumSize(new Dimension(230, 44));
        homeButton.setAlignmentX(CENTER_ALIGNMENT);
        homeButton.addActionListener(e -> zurHauptAnwendung());

        rechts.add(Box.createVerticalGlue());
        rechts.add(titel);
        rechts.add(Box.createVerticalStrut(6));
        rechts.add(untertitel);
        rechts.add(Box.createVerticalStrut(28));
        rechts.add(startButton);
        rechts.add(Box.createVerticalStrut(12));
        rechts.add(homeButton);
        rechts.add(Box.createVerticalGlue());

        karte.add(rechts, BorderLayout.CENTER);
        screen.add(karte, new GridBagConstraints());
        return screen;
    }

    private JPanel baueLevelauswahl() {
        GradientPanel screen = new GradientPanel(GRAD_LEVEL[0], GRAD_LEVEL[1]);
        screen.setLayout(new GridBagLayout());

        CardPanel karte = new CardPanel(new GridBagLayout(), KARTE);
        karte.setBorder(BorderFactory.createEmptyBorder(30, 55, 30, 55));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(9, 9, 9, 9);

        JLabel titel = new JLabel("Choose Difficulty");
        titel.setFont(new Font("SansSerif", Font.BOLD, 32));
        titel.setForeground(TEXT_DUNKEL);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 9, 22, 9);
        karte.add(titel, gbc);
        gbc.insets = new Insets(9, 9, 9, 9);

        Color[] farben = {GRAU, BLAU, VIOLETT};
        int i = 0;
        for (Schwierigkeitsgrad grad : Schwierigkeitsgrad.values()) {
            JButton button = new VividButton(grad.gibBezeichnung(), farben[i++ % farben.length]);
            button.setFont(new Font("SansSerif", Font.BOLD, 20));
            button.setPreferredSize(new Dimension(260, 54));
            button.addActionListener(e -> zeigeLaden(() -> controller.starteRunde(grad)));
            gbc.gridy++;
            karte.add(button, gbc);
        }

        JButton backButtonLevel = new VividButton("Back", GRAU);
        backButtonLevel.setFont(new Font("SansSerif", Font.PLAIN, 15));
        backButtonLevel.setPreferredSize(new Dimension(260, 44));
        backButtonLevel.addActionListener(e -> controller.zurStartseite());
        gbc.gridy++;
        gbc.insets = new Insets(22, 9, 0, 9);
        karte.add(backButtonLevel, gbc);

        screen.add(karte, new GridBagConstraints());
        return screen;
    }

    private JPanel baueLadeseite() {
        GradientPanel screen = new GradientPanel(GRAD_START[0], GRAD_START[1]);
        screen.setLayout(new GridBagLayout());

        CardPanel karte = new CardPanel(new BorderLayout(24, 10), KARTE);
        karte.setBorder(BorderFactory.createEmptyBorder(24, 40, 24, 40));

        ladeMascot = new GalgenPanel();
        ladeMascot.setPreferredSize(new Dimension(250, 300));
        ladeMascot.setFehlversucheSofort(6);
        karte.add(ladeMascot, BorderLayout.WEST);

        JPanel rechts = new JPanel();
        rechts.setOpaque(false);
        rechts.setLayout(new BoxLayout(rechts, BoxLayout.Y_AXIS));

        ladeText = new JLabel("Loading...");
        ladeText.setFont(new Font("SansSerif", Font.BOLD, 30));
        ladeText.setForeground(TEXT_DUNKEL);
        ladeText.setAlignmentX(CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Get ready!");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 16));
        sub.setForeground(TEXT_GRAU);
        sub.setAlignmentX(CENTER_ALIGNMENT);

        rechts.add(Box.createVerticalGlue());
        rechts.add(ladeText);
        rechts.add(Box.createVerticalStrut(10));
        rechts.add(sub);
        rechts.add(Box.createVerticalGlue());

        karte.add(rechts, BorderLayout.CENTER);
        screen.add(karte, new GridBagConstraints());
        return screen;
    }

    private JPanel baueSpielseite() {
        GradientPanel screen = new GradientPanel(GRAD_SPIEL[0], GRAD_SPIEL[1]);
        screen.setLayout(new BorderLayout());
        screen.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        CardPanel karte = new CardPanel(new BorderLayout(10, 10), KARTE);
        karte.setBorder(BorderFactory.createEmptyBorder(16, 22, 16, 22));

        // Oben: Zurueck-Button und Titel
        JPanel oben = new JPanel(new BorderLayout());
        oben.setOpaque(false);
        backButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        backButton.setPreferredSize(new Dimension(100, 38));
        backButton.addActionListener(e -> controller.zurStartseite());
        JLabel titel = new JLabel("Guess the Word", SwingConstants.CENTER);
        titel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titel.setForeground(TEXT_DUNKEL);
        titel.setAlignmentX(CENTER_ALIGNMENT);
        warnungLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        warnungLabel.setForeground(ROT);
        warnungLabel.setText(" ");
        warnungLabel.setAlignmentX(CENTER_ALIGNMENT);
        JPanel titelBox = new JPanel();
        titelBox.setOpaque(false);
        titelBox.setLayout(new BoxLayout(titelBox, BoxLayout.Y_AXIS));
        titelBox.add(titel);
        titelBox.add(warnungLabel);
        oben.add(backButton, BorderLayout.WEST);
        oben.add(titelBox, BorderLayout.CENTER);
        karte.add(oben, BorderLayout.NORTH);

        // Mitte: links Wort/Hinweise, rechts Galgen
        JPanel mitte = new JPanel(new BorderLayout(20, 20));
        mitte.setOpaque(false);

        JPanel links = new JPanel();
        links.setOpaque(false);
        links.setLayout(new BoxLayout(links, BoxLayout.Y_AXIS));

        wortLabel.setFont(new Font("Monospaced", Font.BOLD, 40));
        wortLabel.setForeground(TEXT_DUNKEL);
        wortLabel.setAlignmentX(LEFT_ALIGNMENT);
        links.add(Box.createVerticalGlue());
        links.add(wortLabel);
        links.add(Box.createVerticalStrut(18));

        fehlversucheLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        fehlversucheLabel.setForeground(TEXT_GRAU);
        fehlversucheLabel.setAlignmentX(LEFT_ALIGNMENT);
        links.add(fehlversucheLabel);
        links.add(Box.createVerticalStrut(22));

        hinweisButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        hinweisButton.setPreferredSize(new Dimension(180, 46));
        hinweisButton.setMaximumSize(new Dimension(180, 46));
        hinweisButton.setAlignmentX(LEFT_ALIGNMENT);
        hinweisButton.addActionListener(e -> controller.nutzeHinweis());
        links.add(hinweisButton);
        links.add(Box.createVerticalStrut(12));

        hinweisArea.setEditable(false);
        hinweisArea.setOpaque(false);
        hinweisArea.setLineWrap(true);
        hinweisArea.setWrapStyleWord(true);
        hinweisArea.setFocusable(false);
        hinweisArea.setFont(new Font("SansSerif", Font.ITALIC, 15));
        hinweisArea.setForeground(TEXT_GRAU);
        hinweisArea.setAlignmentX(LEFT_ALIGNMENT);
        hinweisArea.setPreferredSize(new Dimension(340, 70));
        hinweisArea.setMaximumSize(new Dimension(340, 150));
        links.add(hinweisArea);
        links.add(Box.createVerticalGlue());

        mitte.add(links, BorderLayout.CENTER);
        mitte.add(galgenPanel, BorderLayout.EAST);
        karte.add(mitte, BorderLayout.CENTER);

        // Unten: Eingabefeld + Meldung
        JPanel unten = new JPanel(new BorderLayout(10, 6));
        unten.setOpaque(false);

        JPanel eingabePanel = new JPanel();
        eingabePanel.setOpaque(false);
        JLabel eingabeLabel = new JLabel("Letter:");
        eingabeLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        eingabeLabel.setForeground(TEXT_DUNKEL);
        eingabeFeld.setFont(new Font("Monospaced", Font.BOLD, 22));
        eingabeFeld.setHorizontalAlignment(SwingConstants.CENTER);
        eingabeFeld.setPreferredSize(new Dimension(70, 40));
        eingabeFeld.setBackground(new Color(0x24, 0x26, 0x2a));
        eingabeFeld.setForeground(TEXT_DUNKEL);
        eingabeFeld.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0x6f, 0x8a, 0xb3), 2, true),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        ratenButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        ratenButton.setPreferredSize(new Dimension(120, 42));
        ratenButton.addActionListener(e -> rateAktuellenBuchstaben());
        eingabeFeld.addActionListener(e -> rateAktuellenBuchstaben());
        eingabePanel.add(eingabeLabel);
        eingabePanel.add(eingabeFeld);
        eingabePanel.add(ratenButton);

        meldungLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        meldungLabel.setForeground(ROT);

        unten.add(eingabePanel, BorderLayout.NORTH);
        unten.add(meldungLabel, BorderLayout.SOUTH);
        karte.add(unten, BorderLayout.SOUTH);

        screen.add(karte, BorderLayout.CENTER);
        return screen;
    }

    private JPanel baueErgebnisseite() {
        ergebnisScreen = new GradientPanel(GRAD_SIEG[0], GRAD_SIEG[1]);
        ergebnisScreen.setLayout(new GridBagLayout());

        CardPanel karte = new CardPanel(new GridBagLayout(), KARTE);
        karte.setBorder(BorderFactory.createEmptyBorder(34, 60, 34, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(14, 14, 14, 14);

        ergebnisTitel.setFont(new Font("SansSerif", Font.BOLD, 46));
        gbc.gridy = 0;
        karte.add(ergebnisTitel, gbc);

        ergebnisWort.setFont(new Font("Monospaced", Font.BOLD, 30));
        ergebnisWort.setForeground(TEXT_DUNKEL);
        gbc.gridy = 1;
        karte.add(ergebnisWort, gbc);

        JButton continueButton = new VividButton("Continue", GRUEN);
        continueButton.setFont(new Font("SansSerif", Font.BOLD, 19));
        continueButton.setPreferredSize(new Dimension(230, 52));
        continueButton.addActionListener(e -> zeigeLaden(() -> controller.starteWeitereRunde()));
        gbc.gridy = 2;
        karte.add(continueButton, gbc);

        JButton exitButton = new VividButton("Exit", GRAU);
        exitButton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        exitButton.setPreferredSize(new Dimension(230, 44));
        exitButton.addActionListener(e -> controller.zurStartseite());
        gbc.gridy = 3;
        karte.add(exitButton, gbc);

        ergebnisScreen.add(karte, new GridBagConstraints());
        return ergebnisScreen;
    }

    // ------------------------------------------------------------------ //
    //  Von aussen aufgerufene Anzeige-Methoden (vom SpielController)
    // ------------------------------------------------------------------ //

    public void zeigeStartseite() {
        zeigeWarnung(null, null, false);
        galgenPanel.stoppeAnimationen();
        ergebnisScreen.stoppeKonfetti();
        kartenLayout.show(karten, KARTE_START);
        startMascot.starteIdleSchwingung();
    }

    public void zeigeLevelauswahl() {
        zeigeWarnung(null, null, false);
        startMascot.stoppeIdleSchwingung();
        galgenPanel.stoppeAnimationen();
        ergebnisScreen.stoppeKonfetti();
        kartenLayout.show(karten, KARTE_LEVEL);
    }

    /** Zeigt eine animierte Ladeseite und faehrt danach mit danach() fort. */
    private void zeigeLaden(Runnable danach) {
        if (ladeLaeuft) {
            return;
        }
        ladeLaeuft = true;

        zeigeWarnung(null, null, false);
        startMascot.stoppeIdleSchwingung();
        galgenPanel.stoppeAnimationen();
        ergebnisScreen.stoppeKonfetti();

        ladeMascot.setFehlversucheSofort(6);
        ladeMascot.starteIdleSchwingung();
        ladeText.setText("Loading...");
        kartenLayout.show(karten, KARTE_LADEN);

        Timer t = new Timer(LADE_MS, e -> {
            ((Timer) e.getSource()).stop();
            ladeMascot.stoppeIdleSchwingung();
            ladeLaeuft = false;
            danach.run();
        });
        t.setRepeats(false);
        t.start();
    }

    /** Startet die Anzeige einer frischen Runde (Hinweise werden geleert). */
    public void zeigeNeueRunde(Spielrunde runde) {
        zeigeHinweis(null);
        aktualisiereSpielanzeige(runde);
    }

    /** Aktualisiert Wort, Galgen, Fehlversuche und Hinweis-Button. */
    public void aktualisiereSpielanzeige(Spielrunde runde) {
        startMascot.stoppeIdleSchwingung();
        ergebnisScreen.stoppeKonfetti();
        eingabeFeld.setEnabled(true);
        ratenButton.setEnabled(true);
        backButton.setEnabled(true);

        wortLabel.setForeground(TEXT_DUNKEL);
        wortLabel.setText(runde.gibWortanzeige());
        galgenPanel.setFehlversuche(runde.gibFehlversuche());
        fehlversucheLabel.setText("Wrong guesses: " + runde.gibFehlversuche()
                + " / " + runde.gibMaxFehlversuche());
        aktualisiereWarnung(runde);
        int verbleibend = runde.gibVerbleibendeHinweise();
        hinweisButton.setText("Hint (" + verbleibend + ")");
        hinweisButton.setEnabled(verbleibend > 0);
        meldungLabel.setText(" ");
        eingabeFeld.setText("");
        kartenLayout.show(karten, KARTE_SPIEL);
        eingabeFeld.requestFocusInWindow();
    }

    /** Zeigt eine "Tod"-Warnung, sobald keine Fehlversuche mehr uebrig sind. */
    private void aktualisiereWarnung(Spielrunde runde) {
        int fehler = runde.gibFehlversuche();
        int max = runde.gibMaxFehlversuche();
        if (fehler >= max) {
            zeigeWarnung("DEAD!  You are out of guesses.", ROT, true);
        } else if (fehler == max - 1) {
            zeigeWarnung("Warning: only one guess left!", ORANGE, true);
        } else {
            zeigeWarnung(null, null, false);
        }
    }

    private void zeigeWarnung(String text, Color farbe, boolean blinken) {
        if (warnungBlink != null && warnungBlink.isRunning()) {
            warnungBlink.stop();
        }
        if (text == null) {
            warnungLabel.setText(" ");
            return;
        }
        warnungLabel.setText(text);
        warnungLabel.setForeground(farbe);
        if (blinken) {
            final Color hell = new Color(farbe.getRed(), farbe.getGreen(), farbe.getBlue(), 70);
            warnungBlink = new Timer(400, e ->
                    warnungLabel.setForeground(warnungLabel.getForeground().equals(farbe) ? hell : farbe));
            warnungBlink.start();
        }
    }

    /** Kurzes gruenes Aufblitzen des Wortes nach einem Treffer. */
    public void blitzeTreffer() {
        wortLabel.setForeground(GRUEN);
        Timer t = new Timer(420, e -> {
            wortLabel.setForeground(TEXT_DUNKEL);
            ((Timer) e.getSource()).stop();
        });
        t.setRepeats(false);
        t.start();
    }

    /** Fuegt einen Hinweis hinzu (null/leer loescht die Liste). */
    public void zeigeHinweis(String text) {
        if (text == null || text.isBlank()) {
            hinweise.clear();
        } else {
            hinweise.add(text);
        }
        aktualisiereHinweisAnzeige();
    }

    private void aktualisiereHinweisAnzeige() {
        if (hinweise.isEmpty()) {
            hinweisArea.setText("");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < hinweise.size(); i++) {
            sb.append(i + 1).append(". ").append(hinweise.get(i));
            if (i < hinweise.size() - 1) {
                sb.append('\n');
            }
        }
        hinweisArea.setText(sb.toString());
    }

    public void setzeHinweisButtonAktiv(boolean aktiv) {
        hinweisButton.setEnabled(aktiv);
    }

    /**
     * Zeigt das Rundenergebnis an. Bei einer Niederlage wird zuerst die
     * Haenge-Animation abgespielt, danach die Verlorenseite gezeigt.
     */
    public void zeigeErgebnis(Spielstatus status, String loesung) {
        eingabeFeld.setEnabled(false);
        ratenButton.setEnabled(false);
        hinweisButton.setEnabled(false);
        backButton.setEnabled(false);
        wortLabel.setForeground(TEXT_DUNKEL);
        wortLabel.setText(loesungMitAbstand(loesung));

        if (status == Spielstatus.VERLOREN) {
            // "DEAD!"-Warnung bleibt waehrend der Haenge-Animation sichtbar.
            galgenPanel.starteHaengeAnimation(() -> zeigeErgebnisKarte(status, loesung));
        } else {
            zeigeWarnung(null, null, false);
            zeigeErgebnisKarte(status, loesung);
        }
    }

    private void zeigeErgebnisKarte(Spielstatus status, String loesung) {
        if (status == Spielstatus.GEWONNEN) {
            ergebnisTitel.setText("Well done!");
            ergebnisTitel.setForeground(TEXT_DUNKEL);
            ergebnisScreen.setFarben(GRAD_SIEG[0], GRAD_SIEG[1]);
            ergebnisScreen.zeigeBallons();
        } else {
            ergebnisTitel.setText("Game Over!");
            ergebnisTitel.setForeground(TEXT_GRAU);
            ergebnisScreen.setFarben(GRAD_VERLOREN[0], GRAD_VERLOREN[1]);
            ergebnisScreen.stoppeKonfetti();
        }
        ergebnisWort.setText("The word was: " + loesung);
        kartenLayout.show(karten, KARTE_ERGEBNIS);
    }

    public void zeigeMeldung(String text) {
        meldungLabel.setText(text);
    }

    /**
     * Rueckkehr zur Hauptanwendung ("Back to Home").
     * Noch nicht angebunden -> zeigt einen Hinweis (Stub).
     */
    public void zurHauptAnwendung() {
        if (rueckkehrAktion != null) {
            rueckkehrAktion.run();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Back to the main application.\n"
                            + "(The connection to the shared game menu will be added later.)",
                    "Main Application", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // ------------------------------------------------------------------ //

    private void rateAktuellenBuchstaben() {
        String text = eingabeFeld.getText();
        eingabeFeld.setText("");
        eingabeFeld.requestFocusInWindow();
        controller.rateBuchstabe(text);
    }

    private String loesungMitAbstand(String loesung) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < loesung.length(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(loesung.charAt(i));
        }
        return sb.toString();
    }

    // ================================================================== //
    //  Hilfskomponenten (bunt, abgerundet, mit Hover)
    // ================================================================== //

    private static class GradientPanel extends JPanel {
        private Color oben;
        private Color unten;

        private final List<Partikel> ballons = new ArrayList<>();
        private final Random zufall = new Random();

        GradientPanel(Color oben, Color unten) {
            this.oben = oben;
            this.unten = unten;
            setOpaque(false);
        }

        void setFarben(Color oben, Color unten) {
            this.oben = oben;
            this.unten = unten;
            repaint();
        }

        void zeigeBallons() {
            ballons.clear();
            int breite = Math.max(1, getWidth());
            int hoehe = Math.max(1, getHeight());
            for (int i = 0; i < 14; i++) {
                Partikel p = new Partikel();
                p.groesse = 16 + zufall.nextInt(12);
                p.x = (int) (breite * (i + 0.5) / 14.0) + zufall.nextInt(26) - 13;
                p.y = hoehe - 25 - zufall.nextInt(Math.max(1, hoehe / 2));
                p.winkel = zufall.nextDouble() > 0.5 ? 6 : -6;
                p.farbe = KONFETTI_FARBEN[zufall.nextInt(KONFETTI_FARBEN.length)];
                ballons.add(p);
            }
            repaint();
        }

        void stoppeKonfetti() {
            ballons.clear();
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, oben, getWidth(), getHeight(), unten));
            g2.fillRect(0, 0, getWidth(), getHeight());

            for (Partikel p : ballons) {
                int r = p.groesse;
                int x = p.x;
                int y = p.y;
                int ende = y + (int) (r * 2.2);
                g2.setColor(p.farbe);
                g2.fillOval(x - r, y - r, r * 2, (int) (r * 2.2));
                g2.setColor(new Color(0xbe, 0xcc, 0xe0));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawLine(x, ende, x + (int) p.winkel, Math.min(getHeight(), ende + 24));
                g2.setColor(new Color(255, 255, 255, 90));
                g2.fillOval(x - r / 2, y - r / 2, r / 3, r / 3);
            }
            g2.dispose();
        }
    }

    private static class Partikel {
        int x;
        int y;
        double winkel;
        int groesse;
        Color farbe;
    }

    /** Wortanzeige, die ihre Schriftgroesse an die verfuegbare Breite anpasst. */
    private static class FitLabel extends JLabel {

        FitLabel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            String text = getText();
            if (text == null || text.isEmpty()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int verfuegbar = Math.max(10, getWidth() - 6);
            float maxGroesse = getFont() != null ? getFont().getSize2D() : 40f;
            float groesse = maxGroesse;
            Font font = getFont().deriveFont(groesse);
            FontMetrics fm = g2.getFontMetrics(font);
            while (groesse > 10f && fm.stringWidth(text) > verfuegbar) {
                groesse -= 1f;
                font = getFont().deriveFont(groesse);
                fm = g2.getFontMetrics(font);
            }
            g2.setFont(font);
            g2.setColor(getForeground());
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(text, 0, y);
            g2.dispose();
        }
    }

    /** Rotierender Lade-Kreisel. */
    private static class SpinnerPanel extends JPanel {
        private final Color farbe;
        private double winkel;
        private Timer timer;

        SpinnerPanel(Color farbe) {
            this.farbe = farbe;
            setOpaque(false);
            setPreferredSize(new Dimension(64, 64));
            setMaximumSize(new Dimension(64, 64));
        }

        void start() {
            stop();
            timer = new Timer(16, e -> {
                winkel += 0.14;
                repaint();
            });
            timer.start();
        }

        void stop() {
            if (timer != null && timer.isRunning()) {
                timer.stop();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int d = Math.min(getWidth(), getHeight()) - 10;
            int x = (getWidth() - d) / 2;
            int y = (getHeight() - d) / 2;
            g2.setStroke(new BasicStroke(7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(0xa9, 0xbb, 0xd6));
            g2.drawArc(x, y, d, d, 0, 360);
            g2.setColor(farbe);
            g2.drawArc(x, y, d, d, (int) Math.toDegrees(winkel), 100);
            g2.dispose();
        }
    }

    /** Abgerundete, halbtransparente weisse Karte mit Schatten. */
    private static class CardPanel extends JPanel {        private final Color fuellfarbe;
        private final int radius = 34;

        CardPanel(LayoutManager layout, Color fuellfarbe) {
            super(layout);
            this.fuellfarbe = fuellfarbe;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0, 0, 0, 45));
            g2.fillRoundRect(6, 9, getWidth() - 12, getHeight() - 14, radius, radius);
            g2.setColor(fuellfarbe);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Bunter Button mit Farbverlauf und Hover-Effekt. */
    private static class VividButton extends JButton {
        private final Color basis;
        private boolean hover;

        VividButton(String text, Color basis) {
            super(text);
            this.basis = basis;
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 17));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color oben;
            Color unten;
            if (!isEnabled()) {
                oben = new Color(0xc7, 0xcd, 0xd6);
                unten = new Color(0xb0, 0xb8, 0xc4);
            } else if (getModel().isPressed()) {
                oben = abdunkeln(basis, 0.18);
                unten = abdunkeln(basis, 0.02);
            } else if (hover) {
                oben = aufhellen(basis, 0.22);
                unten = basis;
            } else {
                oben = basis;
                unten = abdunkeln(basis, 0.15);
            }
            g2.setPaint(new GradientPaint(0, 0, oben, 0, getHeight(), unten));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 26, 26);
            g2.setColor(new Color(0x6f, 0x8a, 0xb3));
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 26, 26);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static Color aufhellen(Color c, double f) {
        return new Color(
                Math.min(255, (int) (c.getRed() + (255 - c.getRed()) * f)),
                Math.min(255, (int) (c.getGreen() + (255 - c.getGreen()) * f)),
                Math.min(255, (int) (c.getBlue() + (255 - c.getBlue()) * f)));
    }

    private static Color abdunkeln(Color c, double f) {
        return new Color(
                (int) (c.getRed() * (1 - f)),
                (int) (c.getGreen() * (1 - f)),
                (int) (c.getBlue() * (1 - f)));
    }
}
