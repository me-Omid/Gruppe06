import javax.swing.SwingUtilities;

/**
 * Einstiegspunkt des Hangman-Spiels.
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            //() -> {new GameSelection().setVisible(true)}); 
            HangmanGUI gui = new HangmanGUI("Spieler", null);
            gui.setVisible(true);
        });
    }
}
