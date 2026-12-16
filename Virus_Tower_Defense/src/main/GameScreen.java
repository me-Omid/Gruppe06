package main;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.AbstractAction;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import util.gameMouseListener;

public class GameScreen extends JPanel {
    private Game game;

    public GameScreen(Game game){
        this.game = game;
        setScreenSize();
        setLayout(null);
        gameMouseListener mouse = new gameMouseListener(game);
        addMouseListener(mouse);
        addMouseMotionListener(mouse);
        getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE,0), "pause");
        getActionMap().put("pause",new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(GameState.getState() == GameState.PLAYING) {
                    removeAll();
                    game.getPlaying().setSceneNotSet(true);
                    game.getPlaying().getMenu().setUnitMenuNotShown(true);
                    GameState.setState(GameState.PAUSED);
                }
            }
        
        }); 
        requestFocus();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        switchScene(g);  
    }

    /**renders the current scene */
    public void switchScene(Graphics g) {
        switch(GameState.getState()) {
            case MAIN_MENU:
                game.getMenu().render();
                break;
            case LEVEL_SELECT:
                game.getLvlselect().render();
                break;
            case PLAYING:
                game.getPlaying().render(g);
                break;
            case PAUSED:
                game.getPause().render();
                break;
            case GAME_OVER:
                game.getGameend().render("GAME OVER");
                break;
            case WIN:
                game.getGameend().render("GEWONNEN");
                break;
        }
    }

    public void setScreenSize() {
        Dimension panelsize = new Dimension(640,740);
        setMaximumSize(panelsize);
        setPreferredSize(panelsize);
        setMinimumSize(panelsize);
    }

}