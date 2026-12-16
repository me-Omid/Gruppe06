package Scenes;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;

import main.Game;
import main.GameScreen;
import main.GameState;

public class LevelSelect {
    private Game game;
    private JLabel lvllbl;
    private JLabel difflbl;
    private JButton start;
    private JComboBox<String> diffselect;
    private JComboBox<String> lvlselect;
    private String selectedlvl = "Level 1";
    private String selecteddiff = "leicht";
    private boolean isSceneNotSet = true;

    public LevelSelect(Game game) {
        this.game = game;
        initLabels();
        initButton();
        initComboBox();
    }

    public void render() {
        if(isSceneNotSet) {
            GameScreen gamescreen = game.getGamescreen();
            gamescreen.add(diffselect);
            gamescreen.add(lvlselect);
            gamescreen.add(lvllbl);
            gamescreen.add(difflbl);
            gamescreen.add(start);
            isSceneNotSet = false;
        }
    }

    public String getSelectedLevel() {
        return selectedlvl;
    }
    
    public String getSelectedDifficulty() {
        return selecteddiff;
    }

    public void initComboBox() {
        String diff[] = {"leicht","mittel","schwer"};
        String lvl[] = {"Level 1", "Level 2"};
        diffselect = new JComboBox<>(diff);
        diffselect.setBounds(300,300,100,50);
        lvlselect = new JComboBox<>(lvl);
        lvlselect.setBounds(300, 100, 100, 50);
        lvlselect.addActionListener(e -> selectedlvl = String.valueOf(lvlselect.getSelectedItem()));
        diffselect.addActionListener(e -> selecteddiff = String.valueOf(diffselect.getSelectedItem()));
        lvlselect.setFocusable(false);
        diffselect.setFocusable(false);
    }

    public void initLabels() {
        lvllbl = new JLabel("Level auswählen");
        difflbl = new JLabel("Schwiergkeit auswählen");
        lvllbl.setBounds(150,100,150,50);
        difflbl.setBounds(150,300,150,50);
    }

    public void initButton() {
        start = new JButton("Start");
        start.setBounds(300, 500, 100, 50);
        start.addActionListener(e-> {
            GameState.setState(GameState.PLAYING);
            isSceneNotSet = true;
            game.getGamescreen().removeAll();
            game.getPlaying().initLevel();
            
        });
        start.setFocusable(false);
    }
    
    public void setIsSceneNotSet(boolean isNotSet) {
        isSceneNotSet = isNotSet;
    }



}
