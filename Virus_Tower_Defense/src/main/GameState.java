package main;

/**
 * GameState in which the game currently is
 */
public enum GameState {
    MAIN_MENU,
    LEVEL_SELECT,
    PLAYING,
    PAUSED,
    WIN,
    GAME_OVER;

    private static GameState state = MAIN_MENU;

    public static void setState(GameState state) {
        GameState.state = state;
    }
    
    public static GameState getState() {
        return state;
    }
}