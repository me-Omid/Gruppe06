import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Zeichnet den Galgen und je nach Fehlversuchen zusaetzliche Koerperteile.
 * Reihenfolge: Kopf, Koerper, linker Arm, rechter Arm, linkes Bein, rechtes Bein.
 *
 * Zusaetzlich:
 *  - neue Koerperteile "wachsen" kurz animiert hinein (Pop-in).
 *  - eine Haenge-Animation fuer das Rundenende (verloren): kurzes Pausieren,
 *    Pendeln am Seil, dann faellt die Figur herab und verblasst.
 */
public class GalgenPanel extends JPanel {

    private static final Color HOLZ = new Color(120, 124, 134);
    private static final Color HOLZ_SCHATTEN = new Color(80, 84, 94);
    private static final Color SEIL = new Color(150, 154, 164);
    private static final Color FIGUR = new Color(220, 220, 228);

    private static final int PAUSE_MS = 350;
    private static final int SWING_MS = 2200;
    private static final int DROP_MS = 700;
    private static final int GESAMT_MS = PAUSE_MS + SWING_MS + DROP_MS;

    private int fehlversuche;
    private double winkel;
    private double dropY;
    private float alpha = 1f;

    private int animierterTeil = -1;
    private double teilFortschritt = 1.0;
    private Timer teilTimer;
    private Timer swingTimer;
    private Timer idleTimer;
    private long idleStart;

    public GalgenPanel() {
        setOpaque(false);
        setPreferredSize(new Dimension(280, 360));
    }

    /** Setzt die Anzahl der Fehlversuche (0 bis 6) und zeichnet neu. */
    public void setFehlversuche(int anzahl) {
        int neu = Math.max(0, Math.min(Spielrunde.MAX_FEHLVERSUCHE, anzahl));
        if (neu == 0) {
            stoppeTeilAnimation();
            animierterTeil = -1;
            teilFortschritt = 1.0;
            setzeFigurZurueck();
        } else if (neu > this.fehlversuche) {
            animierterTeil = neu;
            teilFortschritt = 0.0;
            starteTeilAnimation();
        }
        this.fehlversuche = neu;
        repaint();
    }

    /** Setzt die Fehlversuche ohne Pop-in-Animation (z. B. fuer Deko-Figuren). */
    public void setFehlversucheSofort(int anzahl) {
        stoppeTeilAnimation();
        animierterTeil = -1;
        teilFortschritt = 1.0;
        this.fehlversuche = Math.max(0, Math.min(Spielrunde.MAX_FEHLVERSUCHE, anzahl));
        repaint();
    }

    public int gibFehlversuche() {
        return fehlversuche;
    }

    /** Stoppt alle laufenden Animationen und setzt die Figur zurueck. */
    public void stoppeAnimationen() {
        stoppeTeilAnimation();
        stoppeIdleSchwingung();
        if (swingTimer != null && swingTimer.isRunning()) {
            swingTimer.stop();
        }
        setzeFigurZurueck();
        repaint();
    }

    /** Dauerhaftes, sanftes Schwingen (z. B. als Deko/Animation). */
    public void starteIdleSchwingung() {
        stoppeIdleSchwingung();
        idleStart = System.currentTimeMillis();
        idleTimer = new Timer(16, e -> {
            double ts = (System.currentTimeMillis() - idleStart) / 1000.0;
            winkel = 0.16 * Math.sin(2.2 * ts);
            repaint();
        });
        idleTimer.start();
    }

    public void stoppeIdleSchwingung() {
        if (idleTimer != null && idleTimer.isRunning()) {
            idleTimer.stop();
        }
        winkel = 0;
        repaint();
    }

    private void setzeFigurZurueck() {
        winkel = 0;
        dropY = 0;
        alpha = 1f;
    }

    private void stoppeTeilAnimation() {
        if (teilTimer != null && teilTimer.isRunning()) {
            teilTimer.stop();
        }
    }

    private void starteTeilAnimation() {
        stoppeTeilAnimation();
        teilTimer = new Timer(15, e -> {
            teilFortschritt += 0.09;
            if (teilFortschritt >= 1.0) {
                teilFortschritt = 1.0;
                animierterTeil = -1;
                ((Timer) e.getSource()).stop();
            }
            repaint();
        });
        teilTimer.start();
    }

    /**
     * Spielt die "Haenge"-Animation ab (Pause, Pendeln, Fallen) und fuehrt
     * danach onFinished aus (z. B. um die Verlorenseite anzuzeigen).
     */
    public void starteHaengeAnimation(Runnable onFinished) {
        stoppeTeilAnimation();
        if (swingTimer != null && swingTimer.isRunning()) {
            swingTimer.stop();
        }
        animierterTeil = -1;
        teilFortschritt = 1.0;
        setzeFigurZurueck();
        repaint();

        final long start = System.currentTimeMillis();
        swingTimer = new Timer(16, e -> {
            long t = System.currentTimeMillis() - start;
            aktualisiereHaengeAnimation(t);
            repaint();
            if (t >= GESAMT_MS) {
                ((Timer) e.getSource()).stop();
                setzeFigurZurueck();
                repaint();
                if (onFinished != null) {
                    onFinished.run();
                }
            }
        });
        swingTimer.start();
    }

    private void aktualisiereHaengeAnimation(long t) {
        if (t < PAUSE_MS) {
            winkel = 0;
            dropY = 0;
            alpha = 1f;
        } else if (t < PAUSE_MS + SWING_MS) {
            double ts = (t - PAUSE_MS) / 1000.0;
            // Amplitude baut sich langsam auf -> natuerliches Anschwingen
            double amplitude = 0.14 + 0.36 * Math.min(1.0, ts / 0.7);
            winkel = amplitude * Math.sin(7.5 * ts) * Math.exp(-0.7 * ts);
            dropY = 0;
            alpha = 1f;
        } else {
            double td = (t - PAUSE_MS - SWING_MS) / 1000.0;
            double p = Math.min(1.0, td / (DROP_MS / 1000.0));
            winkel = td * 1.6;          // taumelt beim Fallen
            dropY = 0.5 * 1500 * td * td;
            double fade = Math.max(0.0, (p - 0.45) / 0.55);
            alpha = (float) (1.0 - Math.min(1.0, fade));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Zeichnung wird in einem festen 280x360-Raster erstellt und dann
        // proportional auf die tatsaechliche Panelgroesse skaliert (zentriert).
        double skal = Math.min(getWidth() / 280.0, getHeight() / 360.0);
        if (skal <= 0) {
            g2.dispose();
            return;
        }
        g2.translate((getWidth() - 280 * skal) / 2.0, (getHeight() - 360 * skal) / 2.0);
        g2.scale(skal, skal);

        int basisY = 360 - 30;
        int linkerRand = 30;

        // Geruest mit kleinem Schatten
        g2.setStroke(new BasicStroke(7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(HOLZ_SCHATTEN);
        g2.drawLine(linkerRand + 3, basisY + 4, linkerRand + 153, basisY + 4);
        g2.setColor(HOLZ);
        g2.drawLine(linkerRand, basisY, linkerRand + 150, basisY);
        g2.drawLine(linkerRand + 40, basisY, linkerRand + 40, 30);
        g2.drawLine(linkerRand + 40, 30, linkerRand + 160, 30);

        int kopfX = linkerRand + 160;
        int kopfY = 62;

        // Seil
        g2.setColor(SEIL);
        g2.setStroke(new BasicStroke(3f));
        g2.drawLine(kopfX, 30, kopfX, kopfY);

        // Figur (schwingt/faellt um den Aufhaengepunkt am Kopf)
        int radius = 24;
        int halsY = kopfY + radius * 2;
        int rumpfEndeY = halsY + 72;

        g2.translate(0, dropY);
        g2.rotate(winkel, kopfX, kopfY);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, Math.max(0f, Math.min(1f, alpha))));
        g2.setColor(FIGUR);
        g2.setStroke(new BasicStroke(4.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        for (int teil = 1; teil <= fehlversuche; teil++) {
            double s = (teil == animierterTeil) ? teilFortschritt : 1.0;
            zeichneTeil(g2, teil, s, kopfX, kopfY, radius, halsY, rumpfEndeY);
        }
        g2.dispose();
    }

    private void zeichneTeil(Graphics2D g2, int teil, double s,
                             int kopfX, int kopfY, int radius, int halsY, int rumpfEndeY) {
        switch (teil) {
            case 1: {
                int r = (int) Math.round(radius * s);
                g2.drawOval(kopfX - r, kopfY, r * 2, r * 2);
                break;
            }
            case 2:
                g2.drawLine(kopfX, halsY, kopfX, (int) Math.round(halsY + 72 * s));
                break;
            case 3:
                g2.drawLine(kopfX, halsY + 18,
                        (int) Math.round(kopfX - 42 * s), (int) Math.round(halsY + 18 + 34 * s));
                break;
            case 4:
                g2.drawLine(kopfX, halsY + 18,
                        (int) Math.round(kopfX + 42 * s), (int) Math.round(halsY + 18 + 34 * s));
                break;
            case 5:
                g2.drawLine(kopfX, rumpfEndeY,
                        (int) Math.round(kopfX - 36 * s), (int) Math.round(rumpfEndeY + 52 * s));
                break;
            case 6:
                g2.drawLine(kopfX, rumpfEndeY,
                        (int) Math.round(kopfX + 36 * s), (int) Math.round(rumpfEndeY + 52 * s));
                break;
            default:
                break;
        }
    }
}
