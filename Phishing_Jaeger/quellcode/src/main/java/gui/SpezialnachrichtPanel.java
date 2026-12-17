package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Stellt den Hinweisbildschirm für eine Spezialnachricht dar.
 * Der Spieler wird über die zusätzliche Herausforderung
 * und die Möglichkeit informiert, doppelte Punkte zu erhalten.
 * Die Bearbeitung der Nachricht beginnt erst nach dem
 * Anklicken der Schaltfläche „Los geht’s“.
 *
 * @see SpielPanel
 */
public class SpezialnachrichtPanel extends JPanel {

    /**
     * Hintergrundfarbe des Hinweisbildschirms.
     */
    private static final Color HINTERGRUND =
            new Color(232, 247, 235);

    /**
     * Farbe der angezeigten Texte.
     */
    private static final Color SCHRIFT =
            new Color(21, 54, 43);

    /**
     * Rahmenfarbe der Schaltfläche.
     */
    private static final Color RAHMEN =
            new Color(36, 112, 78);

    /**
     * Verwendete Schriftart des Hinweisbildschirms.
     */
    private static final String SCHRIFTART =
            "Comic Sans MS";

    /**
     * Erstellt die Hinweisansicht für die Spezialnachricht.
     * Die Ansicht enthält den Spieltitel, einen Hinweis
     * auf die doppelte Punktzahl, einen Tipp und eine
     * Schaltfläche zum Starten der Nachricht.
     *
     * @param losGehts die Aktion zum Anzeigen der Spezialnachricht
     *                 und zum Starten des Countdowns
     */
    public SpezialnachrichtPanel(Runnable losGehts) {

        super(new BorderLayout());

        setBackground(HINTERGRUND);

        setBorder(BorderFactory.createEmptyBorder(
                16, 24, 20, 24));

        add(text("Phishing-J\u00E4ger", Font.BOLD, 18),
                BorderLayout.NORTH);

        Box mitte = Box.createVerticalBox();

        mitte.add(Box.createVerticalGlue());

        mitte.add(text("Spezial-Nachricht!",
                Font.BOLD, 30));

        mitte.add(Box.createVerticalStrut(24));

        mitte.add(text(
                "Eine besonders knifflige Nachricht wartet.",
                Font.PLAIN, 20));

        mitte.add(Box.createVerticalStrut(12));

        mitte.add(text(
                "Richtig erkannt? Doppelte Punkte!",
                Font.BOLD, 20));

        mitte.add(Box.createVerticalStrut(12));

        mitte.add(text(
                "Tipp: Achte auf kleine Details.",
                Font.PLAIN, 18));

        mitte.add(Box.createVerticalStrut(40));

        mitte.add(knopf("Los geht\u2019s", losGehts));

        mitte.add(Box.createVerticalGlue());

        add(mitte, BorderLayout.CENTER);
    }

    /**
     * Erstellt eine formatierte Beschriftung mit der
     * angegebenen Schriftgröße und dem gewünschten Schriftstil.
     * Die Beschriftung wird horizontal zentriert ausgerichtet.
     *
     * @param inhalt der anzuzeigende Text
     * @param stil der Schriftstil
     * @param groesse die Schriftgröße
     * @return die formatierte Beschriftung
     */
    private JLabel text(String inhalt, int stil, int groesse) {

        JLabel label = new JLabel(inhalt);

        label.setFont(new Font(SCHRIFTART, stil, groesse));

        label.setForeground(SCHRIFT);

        label.setAlignmentX(CENTER_ALIGNMENT);

        return label;
    }

    /**
     * Erstellt eine Schaltfläche mit einheitlichem Design
     * und einer festgelegten Größe.
     * Beim Anklicken wird die übergebene Aktion ausgeführt.
     *
     * @param titel die Beschriftung der Schaltfläche
     * @param aktion die beim Anklicken auszuführende Aktion
     * @return die erstellte und konfigurierte Schaltfläche
     */
    private JButton knopf(String titel, Runnable aktion) {

        JButton button = new JButton(titel);

        button.setFont(new Font(SCHRIFTART, Font.BOLD, 22));

        button.setForeground(SCHRIFT);

        button.setBackground(Color.WHITE);

        button.setBorder(
                BorderFactory.createLineBorder(RAHMEN, 2, true));

        Dimension format = new Dimension(280, 60);

        button.setPreferredSize(format);

        button.setMaximumSize(format);

        button.setAlignmentX(CENTER_ALIGNMENT);

        button.addActionListener(e -> aktion.run());

        return button;
    }
}