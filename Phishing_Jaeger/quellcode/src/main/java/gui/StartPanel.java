package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Stellt den Startbildschirm des Spiels dar.
 * Der Bildschirm enthält den Spieltitel, eine persönliche
 * Begrüßung, eine kurze Spielanweisung und den Tonstatus.
 * Über die Schaltflächen kann der Spieler zur Auswahl
 * des Schwierigkeitsgrades oder zurück zur Sammlung gelangen.
 *
 * @see HauptFenster
 * @see SchwierigkeitsPanel
 */
public class StartPanel extends JPanel {

    /**
     * Hintergrundfarbe des Startbildschirms.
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
     * Verwendete Schriftart des Startbildschirms.
     */
    private static final String SCHRIFTART = "Comic Sans MS";

    /**
     * Anzeige des aktuellen Tonstatus.
     */
    private final JLabel tonStatus = text("", Font.PLAIN, 18);

    /**
     * Erstellt den Startbildschirm mit einer persönlichen Begrüßung,
     * einer kurzen Spielanweisung und zwei Schaltflächen.
     * Wenn kein gültiger Spielername angegeben wurde,
     * wird die Bezeichnung „Spieler“ verwendet.
     * Der Tonstatus wird zunächst als ausgeschaltet angezeigt.
     *
     * @param spielername der Name des Spielers
     * @param spielen die Aktion zur Auswahl des Schwierigkeitsgrades
     * @param zurueck die Aktion zur Rückkehr in die Spielesammlung
     */
    public StartPanel(String spielername, Runnable spielen, Runnable zurueck) {

        super(new BorderLayout());

        setBackground(HINTERGRUND);

        setBorder(BorderFactory.createEmptyBorder(16, 24, 20, 24));

        JPanel kopf = new JPanel(new BorderLayout());

        kopf.setOpaque(false);

        kopf.add(text("Phishing-J\u00E4ger", Font.BOLD, 18),
                BorderLayout.WEST);

        setTonAn(false);

        kopf.add(tonStatus, BorderLayout.EAST);

        add(kopf, BorderLayout.NORTH);

        String name = (spielername == null || spielername.isBlank())
                ? "Spieler"
                : spielername.strip();

        Box mitte = Box.createVerticalBox();

        mitte.add(Box.createVerticalGlue());

        mitte.add(text("Hallo " + name + "!", Font.BOLD, 30));

        mitte.add(Box.createVerticalStrut(24));

        mitte.add(text("Lies jede Nachricht genau.", Font.PLAIN, 20));

        mitte.add(text("Entscheide: echt oder Betrug?", Font.PLAIN, 20));

        mitte.add(Box.createVerticalStrut(40));

        mitte.add(knopf("Spielen", 280, 68, 24, spielen));

        mitte.add(Box.createVerticalGlue());

        add(mitte, BorderLayout.CENTER);

        JPanel fuss = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));

        fuss.setOpaque(false);

        fuss.add(knopf("Zur\u00FCck", 160, 48, 18, zurueck));

        add(fuss, BorderLayout.SOUTH);
    }

    /**
     * Erstellt ein Textfeld vom Typ JLabel mit der angegebenen
     * Schriftgröße und dem gewünschten Schriftstil.
     * Die Schriftfarbe und Schriftart entsprechen dem Spieldesign.
     *
     * @param inhalt der anzuzeigende Text
     * @param stil der Schriftstil
     * @param groesse die Schriftgröße
     * @return das formatierte JLabel
     */
    private JLabel text(String inhalt, int stil, int groesse) {

        JLabel label = new JLabel(inhalt);

        label.setFont(new Font(SCHRIFTART, stil, groesse));

        label.setForeground(SCHRIFT);

        label.setAlignmentX(CENTER_ALIGNMENT);

        return label;
    }

    /**
     * Erstellt eine Schaltfläche mit einheitlichem Design,
     * vorgegebener Größe und einer zugehörigen Aktion.
     * Beim Anklicken wird die übergebene Aktion ausgeführt.
     *
     * @param titel die Beschriftung der Schaltfläche
     * @param breite die gewünschte Breite in Pixeln
     * @param hoehe die gewünschte Höhe in Pixeln
     * @param groesse die Schriftgröße der Beschriftung
     * @param aktion die beim Anklicken auszuführende Aktion
     * @return die erstellte und konfigurierte Schaltfläche
     */
    private JButton knopf(String titel, int breite, int hoehe,
                          int groesse, Runnable aktion) {

        JButton button = new JButton(titel);

        button.setFont(new Font(SCHRIFTART, Font.BOLD, groesse));

        button.setForeground(SCHRIFT);

        button.setBackground(Color.WHITE);

        button.setBorder(BorderFactory.createLineBorder(RAHMEN, 2, true));

        Dimension format = new Dimension(breite, hoehe);

        button.setPreferredSize(format);

        button.setMaximumSize(format);

        button.setAlignmentX(CENTER_ALIGNMENT);

        button.addActionListener(e -> aktion.run());

        return button;
    }

    /**
     * Aktualisiert die Anzeige des Tonstatus auf dem Startbildschirm.
     * Die tatsächliche Tonwiedergabe wird dadurch nicht verändert.
     *
     * @param tonAn {@code true} für die Anzeige „Ton: an“,
     *              {@code false} für die Anzeige „Ton: aus“
     */
    public void setTonAn(boolean tonAn) {

        tonStatus.setText(tonAn ? "Ton: an" : "Ton: aus");
    }
}