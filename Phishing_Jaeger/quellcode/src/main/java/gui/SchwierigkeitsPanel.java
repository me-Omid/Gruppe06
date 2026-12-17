package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import logik.Schwierigkeitsgrad;

/**
 * Stellt die Auswahl des Schwierigkeitsgrades dar.
 * Der Spieler kann zwischen den Stufen Leicht, Mittel
 * und Schwer wählen.
 * Für jede Stufe werden die verfügbare Zeit pro Nachricht
 * und die Anzahl der Leben angezeigt.
 * Die gewählte Stufe wird beim Start an die übergebene
 * Aktion weitergegeben.
 *
 * @see Schwierigkeitsgrad
 * @see HauptFenster
 */
public class SchwierigkeitsPanel extends JPanel {

    /**
     * Hintergrundfarbe des Auswahlbildschirms.
     */
    private static final Color HINTERGRUND = new Color(232, 247, 235);

    /**
     * Farbe der angezeigten Texte.
     */
    private static final Color SCHRIFT = new Color(21, 54, 43);

    /**
     * Rahmenfarbe der Schaltflächen und der ausgewählten Stufe.
     */
    private static final Color RAHMEN = new Color(36, 112, 78);

    /**
     * Verwendete Schriftart des Auswahlbildschirms.
     */
    private static final String SCHRIFTART = "Comic Sans MS";

    /**
     * Gruppiert die Auswahlmöglichkeiten, sodass immer
     * nur eine Stufe gleichzeitig ausgewählt werden kann.
     */
    private final ButtonGroup gruppe = new ButtonGroup();

    /**
     * Aktuell ausgewählter Schwierigkeitsgrad.
     * Die Stufe Leicht ist standardmäßig vorausgewählt.
     */
    private Schwierigkeitsgrad auswahl = Schwierigkeitsgrad.LEICHT;

    /**
     * Erstellt die Stufenauswahl ohne hinterlegte Aktionen.
     * Die Schaltflächen zum Starten und Zurückkehren
     * sind dabei deaktiviert.
     */
    public SchwierigkeitsPanel() {
        this(null, null);
    }

    /**
     * Erstellt den Bildschirm zur Auswahl des Schwierigkeitsgrades.
     * Die Schaltflächen werden nur aktiviert, wenn die zugehörigen
     * Aktionen vorhanden sind.
     *
     * @param starten die Aktion zum Starten einer Runde mit
     *                dem ausgewählten Schwierigkeitsgrad
     * @param zurueck die Aktion zur Rückkehr zum Startbildschirm
     */
    public SchwierigkeitsPanel(Consumer<Schwierigkeitsgrad> starten,
                              Runnable zurueck) {
        super(new BorderLayout());
        setBackground(HINTERGRUND);
        setBorder(BorderFactory.createEmptyBorder(16, 24, 20, 24));

        JLabel titel = new JLabel("Phishing-J\u00E4ger");
        titel.setFont(new Font(SCHRIFTART, Font.BOLD, 18));
        titel.setForeground(SCHRIFT);
        add(titel, BorderLayout.NORTH);

        Box mitte = Box.createVerticalBox();
        mitte.add(Box.createVerticalGlue());

        JLabel frage = new JLabel("W\u00E4hle deine Stufe");
        frage.setFont(new Font(SCHRIFTART, Font.BOLD, 28));
        frage.setForeground(SCHRIFT);
        frage.setAlignmentX(CENTER_ALIGNMENT);
        mitte.add(frage);
        mitte.add(Box.createVerticalStrut(24));

        mitte.add(stufe("Leicht", 20, 3, Schwierigkeitsgrad.LEICHT));
        mitte.add(Box.createVerticalStrut(14));
        mitte.add(stufe("Mittel", 15, 3, Schwierigkeitsgrad.MITTEL));
        mitte.add(Box.createVerticalStrut(14));
        mitte.add(stufe("Schwer", 10, 2, Schwierigkeitsgrad.SCHWER));

        mitte.add(Box.createVerticalGlue());
        add(mitte, BorderLayout.CENTER);

        JButton zurueckButton = knopf("Zur\u00FCck", 160);
        zurueckButton.setEnabled(zurueck != null);
        if (zurueck != null) {
            zurueckButton.addActionListener(e -> zurueck.run());
        }

        JButton startButton = knopf("Runde starten", 240);
        startButton.setEnabled(starten != null);
        if (starten != null) {
            startButton.addActionListener(e -> starten.accept(auswahl));
        }

        JPanel fuss = new JPanel(new BorderLayout());
        fuss.setOpaque(false);
        fuss.add(zurueckButton, BorderLayout.WEST);
        fuss.add(startButton, BorderLayout.EAST);
        add(fuss, BorderLayout.SOUTH);
    }

    /**
     * Erstellt eine Auswahlmöglichkeit für einen Schwierigkeitsgrad.
     * Die Beschriftung enthält den Namen der Stufe, die verfügbare
     * Zeit und die Anzahl der Leben.
     * Bei einer Änderung der Auswahl werden der Schwierigkeitsgrad
     * und die Darstellung aktualisiert.
     *
     * @param name der angezeigte Name der Stufe
     * @param sekunden die verfügbare Zeit pro Nachricht in Sekunden
     * @param leben die Anzahl der Leben zu Beginn der Runde
     * @param grad der zugehörige Schwierigkeitsgrad
     * @return die konfigurierte Auswahlmöglichkeit
     */
    private JRadioButton stufe(String name, int sekunden, int leben,
                               Schwierigkeitsgrad grad) {
        String text = name + " \u00B7 " + sekunden + " s \u00B7 " + leben + " Leben";
        JRadioButton option = new JRadioButton(text);
        option.setHorizontalAlignment(JRadioButton.CENTER);
        option.setAlignmentX(CENTER_ALIGNMENT);
        option.setOpaque(true);
        option.setBackground(Color.WHITE);
        option.setForeground(SCHRIFT);
        option.setBorderPainted(true);

        Dimension format = new Dimension(520, 66);
        option.setPreferredSize(format);
        option.setMaximumSize(format);

        gruppe.add(option);
        option.addItemListener(e -> {
            if (option.isSelected()) {
                auswahl = grad;
            }
            aktualisiereStil(option);
        });

        option.setSelected(grad == auswahl);
        aktualisiereStil(option);
        return option;
    }

    /**
     * Passt die Darstellung einer Auswahlmöglichkeit
     * an ihren aktuellen Auswahlzustand an.
     * Die ausgewählte Stufe wird durch Fettschrift
     * und einen stärkeren farbigen Rahmen hervorgehoben.
     *
     * @param option die zu aktualisierende Auswahlmöglichkeit
     */
    private void aktualisiereStil(JRadioButton option) {
        boolean aktiv = option.isSelected();
        int stil = aktiv ? Font.BOLD : Font.PLAIN;
        option.setFont(new Font(SCHRIFTART, stil, 20));
        option.setBorder(BorderFactory.createLineBorder(
                aktiv ? RAHMEN : Color.LIGHT_GRAY, aktiv ? 3 : 1, true));
    }

    /**
     * Erstellt eine Schaltfläche mit einheitlichem Design
     * und der angegebenen Breite.
     *
     * @param text die Beschriftung der Schaltfläche
     * @param breite die gewünschte Breite in Pixeln
     * @return die erstellte und formatierte Schaltfläche
     */
    private JButton knopf(String text, int breite) {
        JButton button = new JButton(text);
        button.setFont(new Font(SCHRIFTART, Font.BOLD, 18));
        button.setForeground(SCHRIFT);
        button.setBackground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(RAHMEN, 2, true));
        button.setPreferredSize(new Dimension(breite, 50));
        return button;
    }
}
 
    

