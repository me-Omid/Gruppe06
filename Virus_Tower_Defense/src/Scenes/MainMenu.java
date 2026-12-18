package Scenes;

import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.border.Border;
import main.Game;
import main.GameScreen;
import main.GameState;

public class MainMenu {
    private JButton start;
    private JLabel title;
    private JLabel credits;
    private Game game;
    private boolean isSceneNotSet = true;

    public MainMenu(Game game) {
        this.game = game;
        start = new JButton("Start");
        title = new JLabel("Virus Tower Defense");
        Border black = BorderFactory.createLineBorder(Color.BLACK);
        title.setBorder(black);
        this.start.addActionListener(e -> {
                    GameState.setState(GameState.LEVEL_SELECT);
                    game.getGamescreen().removeAll();
                    isSceneNotSet = true;
        });
        start.setFocusable(false);
        credits = new JLabel("SoundEffekte von DASK: dagurasusk.itch.io/retrosounds");
        credits.setBounds(0,680,500,50);
    }

    public void render() {
        if(isSceneNotSet) {
            GameScreen screen = game.getGamescreen();
            screen.setBackground(Color.GREEN);
            title.setBounds(255, 40, 130, 20);
            start.setBounds(255, 300, 130, 50);
            screen.add(start);
            screen.add(title);
            screen.add(credits);
            isSceneNotSet = false;
        }
    }
}
