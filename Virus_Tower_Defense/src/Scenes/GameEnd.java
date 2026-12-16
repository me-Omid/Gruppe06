package Scenes;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.border.Border;
import main.Game;
import main.GameScreen;
import main.GameState;
import java.awt.Color;

public class GameEnd {
    private Game game;
    private JLabel text;
    private JButton back;
    private boolean isSceneNotSet = true;

    public GameEnd(Game game) {
        this.game = game;
        initComponents();
    }

    public void render(String lbltext) {
        if(isSceneNotSet) {
            text.setText(lbltext);
            text.setFont(text.getFont().deriveFont(20.0f));
            Border black = BorderFactory.createLineBorder(Color.BLACK);
            text.setBorder(black);
            GameScreen screen = game.getGamescreen();
            screen.add(text);
            screen.add(back);
            isSceneNotSet = false;
        }
        
    }
    
    public void initComponents() {
        text = new JLabel();
        back = new JButton("Zurück zur Levelauswahl");
        text.setBounds(255, 40, 130, 20);
        back.setBounds(220, 300, 200, 50);
        back.addActionListener(e -> {
            game.getGamescreen().removeAll();
            isSceneNotSet = true;
            GameState.setState(GameState.LEVEL_SELECT);
        });
    }
}
