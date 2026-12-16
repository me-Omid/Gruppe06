package Scenes;

import javax.swing.JButton;

import main.Game;
import main.GameScreen;
import main.GameState;

public class PauseMenu {
    private Game game;
    private boolean isSceneNotSet = true;
    private JButton continu;
    private JButton exit;

    public PauseMenu(Game game) {
        this.game = game;
        initButtons();
    }

    public void render() {
        if(isSceneNotSet) {
            GameScreen screen = game.getGamescreen();
            screen.add(continu);
            screen.add(exit);
            isSceneNotSet = false;
        }
    }

    private void initButtons() {
        continu = new JButton("Zum Spiel zurück");
        exit = new JButton("Zur Levelauswahl");
        continu.setBounds(220, 320, 200, 80);
        exit.setBounds(220, 450, 200, 80);
        continu.addActionListener(e->{
            game.getGamescreen().removeAll();
            isSceneNotSet = true;
            GameState.setState(GameState.PLAYING);
        });
        exit.addActionListener(e->{
            game.getGamescreen().removeAll();
            isSceneNotSet = true;
            game.getPlaying().resetScene();
            GameState.setState(GameState.LEVEL_SELECT);
        });
    }

}
