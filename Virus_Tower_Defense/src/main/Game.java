package main;

import javax.swing.JFrame;
import Scenes.GameEnd;
import Scenes.LevelSelect;
import Scenes.MainMenu;
import Scenes.PauseMenu;
import Scenes.Playing;

public class Game extends JFrame {
    private GameScreen gamescreen;
    private Thread loopthread;
    private MainMenu menu;
    private PauseMenu pause;
    private LevelSelect lvlselect;
    private Playing playing;
    private GameEnd gameend;
    private static final long MAX_FPS = 1000000000/60;
    private static final long MAX_UPS = 1000000000/60;

    public Game() {
        gamescreen = new GameScreen(this);
        menu = new MainMenu(this);
        lvlselect = new LevelSelect(this);
        playing = new Playing(this);
        gameend = new GameEnd(this);
        pause = new PauseMenu(this);
        setTitle("Virus Tower Defense");
        this.add(gamescreen);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        loopthread = new Thread(new Runnable() {
            @Override public void run() {
                gameloop();
            }
        });
        loopthread.start();
        pack();
        setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public GameScreen getGamescreen() {
        return gamescreen;
    }

    /**renders and updates the game */
    public void gameloop() {
        long lastframe = System.nanoTime();
        long lastupdate = lastframe;
        while(true){
            long currtime = System.nanoTime();
            if(currtime-lastframe >= MAX_FPS) {
                repaint();
                lastframe = currtime;
            }
            if(currtime-lastupdate >= MAX_UPS) {
                update();
                lastupdate = currtime;
            }
        }
       
    }

    @SuppressWarnings("incomplete-switch")
    public void update() {
        switch(GameState.getState()) {
            case PLAYING:
                playing.update();
                break;
        }
    }

    public static void main(String[] args) {
        @SuppressWarnings("unused")
        Game game = new Game();
    }

    public Playing getPlaying() {
        return playing;
    }

    public PauseMenu getPause() {
        return pause;
    }

     public MainMenu getMenu() {
        return menu;
    }

    public LevelSelect getLvlselect() {
        return lvlselect;
    }

    public GameEnd getGameend() {
        return gameend;
    }
    
}

