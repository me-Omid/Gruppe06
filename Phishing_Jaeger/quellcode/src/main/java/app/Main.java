package app;

import gui.HauptFenster;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            HauptFenster fenster = new HauptFenster();

            fenster.setVisible(true);
        });
    }
}

