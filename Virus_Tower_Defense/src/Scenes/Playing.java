package Scenes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import GameEntities.*;
import GameEntities.Units.*;
import GameEntities.Enemies.*;
import main.Game;
import main.GameState;
import main.Level;
import util.ImageLoader;
import static util.TileTypes.*;

public class Playing {
    private MenuBar menu;
    private Game game;
    private int roundcount;
    private int hp = 100;
    private int gold = 500;
    private int lastround = -1;
    private boolean isSceneNotSet = true;
    private TileManager tiles;
    private EnemyManager enemies;
    private UnitManager units;
    private ProjectileManager projectiles;
    private RoundManager rounds;
    private Level level;
    private int mouseX;
    private int mouseY;
    private boolean isUnitSelected;
    private boolean unitClicked;
    private int clickedUnitType;
    private Unit clickedUnit;

    public Playing(Game game) {
        this.game = game;
        BufferedImage spritesheet = ImageLoader.getImage("spritesheet4.png");
        enemies = new EnemyManager(this, spritesheet);
        tiles = new TileManager(spritesheet);
        units = new UnitManager(this, spritesheet);
        projectiles = new ProjectileManager(this, spritesheet);
        rounds = new RoundManager(this);
        menu = new MenuBar(0, 640, 100, 640, this);
    }

    public void update() {
        enemies.update();
        units.update();
        projectiles.update();
        if (rounds.isRoundActive()) {
            rounds.update();
        } else {
            menu.getRoundstart().setEnabled(true);
        }
        if (hp <= 0) {
            resetScene();
            game.getGamescreen().removeAll();
            GameState.setState(GameState.GAME_OVER);
        }
        if (roundcount == lastround && !rounds.isRoundActive()) {
            roundcount = 0;
            hp = 100;
            game.getGamescreen().removeAll();
            resetScene();
            GameState.setState(GameState.WIN);
        }
    }

    public void render(Graphics g) {
        if (isSceneNotSet) {
            isSceneNotSet = false;
            menu.showButtons();
        }
        tiles.draw(g, level.getLvlLayout());
        enemies.draw(g);
        units.draw(g);
        projectiles.draw(g);
        menu.draw(g);
        drawSelectedUnit(g);
        drawClickedUnit(g);
    }

    private void drawSelectedUnit(Graphics g) {
        if (mouseY < 640 && isUnitSelected) {
            int x = (mouseX / 32) * 32;
            int y = (mouseY / 32) * 32;
            g.setColor(Color.WHITE);
            if(!isValidPlacement(mouseX, mouseY)) {
                g.setColor(Color.RED);
            }
            g.drawRect(x, y, 32, 32);
            int type = menu.getSelectedUnit();
          
            g.drawImage(units.getUnitsprites().get(type), x, y, null);
            drawRange(g, x, y, UnitTypes.getRange(type));
        }
    }

    private void drawClickedUnit(Graphics g) {
        if (unitClicked) {
            int x = clickedUnit.getPosx();
            int y = clickedUnit.getPosy();
            for (Unit u : units.getUnits()) {
                if (u.getPosx() == x && u.getPosy() == y) {
                    g.setColor(Color.WHITE);
                    g.drawRect(x, y, 32, 32);
                    drawRange(g, x, y, (int) clickedUnit.getRange());
                }
            }
        }
    }

    public void initLevel() {
        String difficulty = game.getLvlselect().getSelectedDifficulty();
        level = new Level(game.getLvlselect().getSelectedLevel());
        enemies.setSpawnX(level.getStartx());
        enemies.setSpawnY(level.getStarty());
        enemies.setEndX(level.getEndx());
        enemies.setEndY(level.getEndy());
        if (difficulty.equals("leicht")) {
            lastround = 20;
            gold = 650;
        } else if (difficulty.equals("mittel")) {
            lastround = 40;
            gold = 500;
        } else {
            lastround = 60;
            gold = 400;
        }
    }

    public boolean isValidPlacement(int x, int y) {
        int id = level.getLvlLayout()[x / 32][y / 32];
        int posx = (x / 32) * 32;
        int posy = (y / 32) * 32;
        for (Unit u : units.getUnits()) {
            if (posx == u.getPosx() && posy == u.getPosy()) {
                return false;
            }
        }
        return id == NOT_ROAD;
    }

    public void mouseClicked(int x, int y) {
        if (y < 640 && isUnitSelected && isValidPlacement(x, y)) {
            if (menu.hasEnoughGold(UnitTypes.getPrice(menu.getSelectedUnit()))) {
                units.addUnit(menu.getSelectedUnit(), x, y);
                gold -= UnitTypes.getPrice(menu.getSelectedUnit());
                isUnitSelected = false;
                menu.setNotEnoughGold(false);
            } else {
                menu.setNotEnoughGold(true);
            }

        } else if (units.clickedUnit(x, y) && !isUnitSelected) {
            menu.setUnitMenuNotShown(true);
            unitClicked = true;
            clickedUnit = units.getUnitAtPos(x, y);
            menu.initUpgradeButtons(clickedUnit);
        } else {
            unitClicked = false;
            menu.setNotEnoughGold(false);
            menu.setUnitMenuNotShown(true);
            menu.removeUpgradeArea();
        }
    }

    public void roundStart() {
        roundcount++;
        rounds.roundStart();
    }

    protected void resetScene() {
        enemies.getEnemies().clear();
        units.getUnits().clear();
        projectiles.getProjectiles().clear();
        rounds.reset();
        menu.reset();
        isSceneNotSet = true;
        isUnitSelected = false;
        unitClicked = false;
        roundcount = 0;
        hp = 100;
    }

    public void drawRange(Graphics g, int ux, int uy, int range) {
        int radius = 2 * range;
        int offset = -(radius / 2) + 16;
        g.drawOval(ux + offset, uy + offset, radius, radius);

    }

    public void sellUnit() {
        units.removeUnit(clickedUnit);
        gold += clickedUnit.getSellValue();
        unitClicked = false;
        menu.removeUpgradeArea();
        menu.setUnitMenuNotShown(true);
    }

    public Level getLevel() {
        return level;
    }

    public TileManager getTileManager() {
        return tiles;
    }

    public EnemyManager getEnemies() {
        return enemies;
    }

    public RoundManager getRounds() {
        return rounds;
    }

    public UnitManager getUnits() {
        return units;
    }

    public Game getGame() {
        return game;
    }

    public ProjectileManager getProjectiles() {
        return projectiles;
    }

    public int getRoundcount() {
        return roundcount;
    }

    public int getHp() {
        return hp;
    }

    public int getGold() {
        return gold;
    }

    public int getLastround() {
        return lastround;
    }

    public boolean isUnitClicked() {
        return unitClicked;
    }

    public void setSceneNotSet(boolean isSceneNotSet) {
        this.isSceneNotSet = isSceneNotSet;
    }

    public void setMouseX(int mouseX) {
        this.mouseX = mouseX;
    }

    public void setMouseY(int mouseY) {
        this.mouseY = mouseY;
    }

    public void setUnitClicked(boolean isSelected) {
        isUnitSelected = isSelected;
    }

    public int getClickedUnitType() {
        return clickedUnitType;
    }

    public Unit getClickedUnit() {
        return clickedUnit;
    }

    public void reduceGold(int gold) {
        this.gold -= gold;
    }

    public void incGold(int gold) {
        this.gold += gold;
    }

    public void reduceHP(int dmg) {
        hp -= dmg;
    }

    public MenuBar getMenu() {
        return menu;
    }

    public boolean isUnitSelected() {
        return isUnitSelected;
    }
    
    
}