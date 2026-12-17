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
import logik.Spielrunde;

/**
 * Stellt das Ergebnis einer abgeschlossenen Spielrunde dar.
 * Die Ansicht zeigt den Spielernamen, die erreichte Punktzahl,
 * die Anzahl der richtigen Antworten und eine Sternebewertung.
 * Zusätzlich erhält der Spieler eine motivierende Rückmeldung
 * und einen Sicherheitstipp.
 * Über zwei Schaltflächen kann eine neue Runde vorbereitet
 * oder die Rückkehr zur Spielesammlung ausgelöst werden.
 *
 * @see Spielrunde
 * @see HauptFenster
 */
public class ErgebnisPanel extends JPanel {

    /**
     * Hintergrundfarbe der Ergebnisansicht.
     */
    private static final Color HINTERGRUND = new Color(232, 247, 235);

    /**
     * Farbe der angezeigten Texte.
     */
    private static final Color SCHRIFT = new Color(21, 54, 43);

    /**
     * Farbe der Schaltflächenrahmen und der Sternebewertung.
     */
    private static final Color RAHMEN = new Color(36, 112, 78);

    /**
     * Standardschriftart der Ergebnisansicht.
     */
    private static final String SCHRIFTART = "Comic Sans MS";

    /**
     * Erstellt die Ergebnisansicht einer abgeschlossenen Spielrunde.
     * Für jede richtige Antwort wird ein ausgefüllter Stern angezeigt.
     * Für jede falsche Antwort und jeden Zeitablauf wird ein
     * leerer Stern dargestellt.
     * Wenn kein Spielername angegeben wurde oder der Name leer ist,
     * wird die Bezeichnung „Spieler“ verwendet.
     *
     * @param spielername der Name des Spielers
     * @param runde die abgeschlossene Spielrunde
     * @param nochmal die Aktion zum erneuten Spielen
     * @param zurueck die Aktion zur Rückkehr in die Spielesammlung
     * @throws NullPointerException wenn die Spielrunde
     *         {@code null} ist
     */
    public ErgebnisPanel(String spielername, Spielrunde runde,
                         Runnable nochmal, Runnable zurueck) {

        super(new BorderLayout());

        setBackground(HINTERGRUND);

        setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));

        add(text("Phishing-J\u00E4ger", Font.BOLD, 18),
                BorderLayout.NORTH);

        String name = (spielername == null || spielername.isBlank())
                ? "Spieler" : spielername.strip();

        int richtig = runde.getRichtigeAntworten();

        int bearbeitet = runde.getNachrichtenNummer();

        String sterne = "\u2605".repeat(richtig)
                + "\u2606".repeat(bearbeitet - richtig);

        String lob = richtig == bearbeitet
                ? "Perfekt! Alles richtig!"
                : "Bleib dran! Jede Runde hilft.";

        Box mitte = Box.createVerticalBox();

        mitte.add(Box.createVerticalGlue());

        mitte.add(text("Ergebnis f\u00FCr " + name,
                Font.BOLD, 30));

        mitte.add(Box.createVerticalStrut(8));

        JLabel bewertung = text(sterne, Font.PLAIN, 28);

        bewertung.setFont(new Font(Font.DIALOG, Font.PLAIN, 28));

        bewertung.setForeground(RAHMEN);

        mitte.add(bewertung);

        mitte.add(text("Punkte: " + runde.getPunkte(),
                Font.BOLD, 24));

        mitte.add(text(richtig + " von " + bearbeitet + " richtig",
                Font.PLAIN, 20));

        mitte.add(Box.createVerticalStrut(8));

        mitte.add(text(lob, Font.BOLD, 20));

        mitte.add(text(
                "Tipp: Pr\u00FCfe vor dem Klicken Absender und Linkziel.",
                Font.PLAIN, 18));

        mitte.add(Box.createVerticalStrut(16));

        mitte.add(knopf("Nochmal spielen", nochmal));

        mitte.add(Box.createVerticalStrut(8));

        mitte.add(knopf("Zur Sammlung", zurueck));

        mitte.add(Box.createVerticalGlue());

        add(mitte, BorderLayout.CENTER);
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

        Dimension format = new Dimension(280, 50);

        button.setPreferredSize(format);

        button.setMaximumSize(format);

        button.setAlignmentX(CENTER_ALIGNMENT);

        button.addActionListener(e -> aktion.run());

        return button;
    }
}