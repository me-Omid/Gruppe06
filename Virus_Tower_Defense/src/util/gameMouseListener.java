package util;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import Scenes.Playing;
import main.Game;
import main.GameState;

public class gameMouseListener implements MouseListener, MouseMotionListener {
    private Game game;

    public gameMouseListener(Game game) {
        this.game = game;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @SuppressWarnings("incomplete-switch")
    @Override
    public void mousePressed(MouseEvent e) {
        switch(GameState.getState()) {
            case PLAYING:
                if(e.getButton()==MouseEvent.BUTTON1) {
                    game.getPlaying().mouseClicked(e.getX(),e.getY());
                    
                } else if(e.getButton()==MouseEvent.BUTTON3) {
                    game.getPlaying().setUnitClicked(false);
                    game.getPlaying().getMenu().setNotEnoughGold(false);
                }
                break;
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseReleased'");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseEntered'");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseExited'");
    }
    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'mouseDragged'");
    }
    @Override
    public void mouseMoved(MouseEvent e) {
        switch(GameState.getState()) {
            case GAME_OVER:
                break;
            case LEVEL_SELECT:
                break;
            case MAIN_MENU:
                break;
            case PAUSED:
                break;
            case PLAYING:
                Playing play = game.getPlaying();
                play.setMouseX(e.getX());
                play.setMouseY(e.getY());
                break;
            case WIN:
                break;
        }
    }

}
