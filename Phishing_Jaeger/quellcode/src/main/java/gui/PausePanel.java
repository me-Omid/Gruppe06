package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Stellt die Pausenansicht des Spiels dar.
 * Der Spieler kann die Runde fortsetzen, den Ton ein- oder
 * ausschalten oder das Spiel nach einer Bestätigung abbrechen.
 * Die Ansicht informiert den Spieler darüber, dass der
 * Countdown während der Pause angehalten ist.
 *
 * @see SpielPanel
 * @see Tonsteuerung
 */
public class PausePanel extends JPanel {

    /**
     * Hintergrundfarbe der Pausenansicht.
     */
    private static final Color HINTERGRUND = new Color(232, 247, 235);

    /**
     * Farbe der angezeigten Texte.
     */
    private static final Color SCHRIFT = new Color(21, 54, 43);

    /**
     * Rahmenfarbe der Schaltflächen.
     */
    private static final Color RAHMEN = new Color(36, 112, 78);

    /**
     * Verwendete Schriftart der Pausenansicht.
     */
    private static final String SCHRIFTART = "Comic Sans MS";

    /**
     * Steuerung der Tonwiedergabe.
     */
    private final Tonsteuerung ton;

    /**
     * Schaltfläche zum Ein- und Ausschalten des Tons.
     */
    private final JButton tonKnopf;

    /**
     * Erstellt eine Pausenansicht mit einer eigenen Tonsteuerung.
     *
     * @param fortsetzen die Aktion zum Fortsetzen der Spielrunde
     * @param abbrechen die Aktion zum Abbrechen des Spiels
     */
    public PausePanel(Runnable fortsetzen, Runnable abbrechen) {

        this(fortsetzen, abbrechen, new Tonsteuerung());
    }

    /**
     * Erstellt die Pausenansicht mit den übergebenen Aktionen
     * und der angegebenen Tonsteuerung.
     * Die Ansicht enthält Schaltflächen zum Fortsetzen,
     * zum Ändern des Tonstatus und zum Abbrechen des Spiels.
     * Vor dem Abbruch wird eine Bestätigung eingeholt.
     *
     * @param fortsetzen die Aktion zum Fortsetzen der Spielrunde
     * @param abbrechen die Aktion nach einem bestätigten Abbruch
     * @param ton die zu verwendende Tonsteuerung
     * @throws NullPointerException wenn die Tonsteuerung
     *         {@code null} ist
     */
    public PausePanel(Runnable fortsetzen, Runnable abbrechen,
                      Tonsteuerung ton) {

        super(new BorderLayout());

        this.ton = ton;

        tonKnopf = knopf("", this::tonWechseln);

        tonAnzeigen();

        setBackground(HINTERGRUND);

        setBorder(BorderFactory.createEmptyBorder(16, 24, 20, 24));

        add(text("Phishing-J\u00E4ger", Font.BOLD, 18),
                BorderLayout.NORTH);

        Box mitte = Box.createVerticalBox();

        mitte.add(Box.createVerticalGlue());

        mitte.add(text("Spiel pausiert", Font.BOLD, 30));

        mitte.add(Box.createVerticalStrut(24));

        mitte.add(text("Die Zeit steht still.", Font.PLAIN, 20));

        mitte.add(Box.createVerticalStrut(40));

        mitte.add(knopf("Weiter spielen", fortsetzen));

        mitte.add(Box.createVerticalStrut(16));

        mitte.add(tonKnopf);

        mitte.add(Box.createVerticalStrut(16));

        mitte.add(knopf("Spiel abbrechen", () -> {
            if (abbruchBestaetigen(this)) {
                abbrechen.run();
            }
        }));

        mitte.add(Box.createVerticalGlue());

        add(mitte, BorderLayout.CENTER);
    }

    /**
     * Wechselt zwischen eingeschaltetem und ausgeschaltetem Ton
     * und aktualisiert anschließend die Beschriftung
     * der Tonschaltfläche.
     */
    private void tonWechseln() {

        ton.setTonAn(!ton.istTonAn());

        tonAnzeigen();
    }

    /**
     * Aktualisiert die Beschriftung der Tonschaltfläche
     * entsprechend dem aktuellen Zustand der Tonsteuerung.
     */
    private void tonAnzeigen() {

        tonKnopf.setText(
                ton.istTonAn() ? "Ton: an" : "Ton: aus");
    }

    /**
     * Zeigt einen Bestätigungsdialog zum Verlassen des Spiels an.
     * Die Option „Nein“ ist standardmäßig vorausgewählt.
     * Das Schließen des Dialogs ohne Bestätigung wird
     * ebenfalls als Ablehnung behandelt.
     *
     * @param eltern die übergeordnete Komponente des Dialogs
     * @return {@code true}, wenn der Spieler „Ja“ auswählt,
     *         andernfalls {@code false}
     */
    static boolean abbruchBestaetigen(Component eltern) {

        String[] optionen = {"Ja", "Nein"};

        int auswahl = JOptionPane.showOptionDialog(
                eltern,
                "Spiel wirklich verlassen?",
                "Spiel abbrechen",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null, optionen, optionen[1]);

        return auswahl == 0;
    }

    /**
     * Erstellt eine formatierte Beschriftung mit der angegebenen
     * Schriftgröße und dem gewünschten Schriftstil.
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