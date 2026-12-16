package GameEntities.Enemies;

import java.util.ArrayList;
import Scenes.Playing;
import util.SoundEffectHelper;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import static GameEntities.Enemies.EnemyTypes.*;
import static util.Direction.*;
import static util.TileTypes.*;

public class EnemyManager {
    private ArrayList<Enemy> enemies;
    private ArrayList<Enemy> removables;
    private ArrayList<BufferedImage> sprites;
    private Playing play;
    private int spawnX;
    private int spawnY;
    private int endX;
    private int endY;
    private static int lastid;

    public EnemyManager(Playing playing, BufferedImage spritesheet) {
        enemies = new ArrayList<>();
        removables = new ArrayList<>();
        play = playing;
        sprites = new ArrayList<>();
        getSprites(spritesheet);
    }

    /**
     * @param image spritesheet
     */
    private void getSprites(BufferedImage image) {
        for(int i=0;i<5;i++) {
            sprites.add(image.getSubimage(i*32, 32, 32, 32));
        }
    }

    /**plays death soundeffect */
    private  void playDeathSound() {
        SoundEffectHelper.getSoundeffect("fall.wav").start();
    }

    /**
     * spawns enemy at the spawnpoint
     * @param type enemy that should be spawned
     */
    public synchronized void spawnEnemy(int type) {
        int x = spawnX*32;
        int y = spawnY*32;
        switch (type) {
            case VIRUS_A:
            case VIRUS_B:
            case VIRUS_C:
                enemies.add(new Virus(x, y, lastid, type));
                break;
            case PHISHER:
                enemies.add(new Phisher(x, y,lastid));
                break;
            case TROJAN:
                enemies.add(new Trojan(x, y,lastid));
                break;
        }
        lastid++;
    }

    /**
     * draws all enemies
     * @param g Graphics object
     */
    public synchronized void draw(Graphics g) {
        for(Enemy e: enemies) {
            if(e.isAlive()) {
                e.drawEnemy(g, sprites.get(e.getType()));
            }
        }
    }


    /**updates all enemys */
    public synchronized void update() {
        for(Enemy e: enemies) {
            if(e.isAlive()) {
                moveUpdate(e);
            }
            checkDead(e);
        }
        for(Enemy e:removables) {
            if(!isAtEnd(e)) {
                if(e.getType() == EnemyTypes.TROJAN) {
                    float x = e.getPosX();
                    float y = e.getPosY();
                    int dir = e.getlastDirection();
                    enemies.add(0,new Virus(x, y, lastid++, dir, VIRUS_B));
                    enemies.add(0,new Virus(x, y,lastid++, dir, VIRUS_B));
                    enemies.add(0,new Virus(x, y, lastid++, dir, VIRUS_C));
                    enemies.add(0,new Virus(x, y, lastid++, dir, VIRUS_C));
                }
                play.incGold(EnemyTypes.getGoldDrop(e.getType()));
                playDeathSound();
            }
            enemies.remove(e);
            
        }
        removables.clear();
    }

    /**
     * checks if enemy is dead
     * @param e checked enemy
     */
    private void checkDead(Enemy e) {
        if(!e.isAlive()) {
            removables.add(e);
        }
    }

    /**
     * @return all enemies
     */
    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    /**
     * moves enemy in correct direction
     * @param e enemy that gets moved
     */
    private void moveUpdate(Enemy e) {
        if(e.getlastDirection() == -1) {
            e.setLastDirection(findNextDir(e));      
        }
        if(isTileRoad(e)) {
            e.move(e.getlastDirection());
        } else if(isAtEnd(e)) {
            play.reduceHP(e.getDamage());
            e.setAlive(false);
            removables.add(e);
        } else {
            e.setLastDirection(findNextDir(e));
            if(isTileRoad(e)) {
                e.move(e.getlastDirection());
            }
        }
    }

    /**
     * @param e checked enemy
     * @return true if enemy is at the end of the road
     */
    private boolean isAtEnd(Enemy e) {
        int x = (int)e.getPosX()/32;
        int y = (int)e.getPosY()/32;
        return (x == endX) && (y == endY);
    }

    /**
     * @param e enemy that needs to move in a new direction
     * @return the next direction in which the enemy should move
     */
    private int findNextDir(Enemy e) {
        int lastdir = e.getlastDirection();
        int[][] lvl = play.getLevel().getLvlLayout();
        // int x = (int)e.getPosX()/32;
        // int y = (int)e.getPosY()/32;
        fixPosition(e, lastdir);
        int x = (int)e.getPosX()/32;
        int y = (int)e.getPosY()/32;
        if(lastdir == LEFT|| lastdir == RIGHT) {
            int newy = (int)(e.getPosY()+getSpeedY(e,DOWN));
            if(isInsideOfBounds(x, newy/32)) {
                if(lvl[(int)e.getPosX()/32][newy/32]!=0) {
                    return DOWN;
                }
            }
            return UP;
        } else {
            int newx = (int)(e.getPosX()+getSpeedX(e,RIGHT));
            if(isInsideOfBounds(newx/32, y)) {
                if(lvl[newx/32][(int)e.getPosY()/32]!=0) {
                    return RIGHT;
                }
            }
            return LEFT;
        }
    }

    /**
     * @param e enemy that should move
     * @return true if the next tile which the enemy is moving towards is a roadtile
     */
    public boolean isTileRoad(Enemy e) {
        float newposx = e.getPosX()+getSpeedX(e,e.getlastDirection());//getDirSpeed(e);
        float newposy = e.getPosY()+getSpeedY(e,e.getlastDirection());//getDirSpeed(e);
        int[][] lvl = play.getLevel().getLvlLayout();
        int x = (int)newposx/32;
        int y = (int)newposy/32;
        if(isInsideOfBounds(x, y)) {
            int id = lvl[x][y];
            return (id != NOT_ROAD);
        }
        return false;
    }

    /**
     * @param e enemy that is moving
     * @param dir direction in which enemy currently moves
     * @return correct speed value for the direction
     */
    private float getSpeedX(Enemy e,int dir) {
        float speed = e.getSpeed();
        if(dir == LEFT) {
            return -speed;
        } else if(dir == RIGHT) {
            return speed+32;
        }
        return 0;
    }

     /**
     * @param e enemy that is moving
     * @param dir direction in which enemy currently moves
     * @return correct speed value for the direction
     */
    private float getSpeedY(Enemy e,int dir) {
        float speed = e.getSpeed();
        if(dir == UP) {
            return -speed;
        } else if(dir == DOWN) {
            return speed+32;
        }
        return 0;
       
    }

    /**
     * fixes position at certain corner tiles so the next direction can be found
     * @param e enemy which needs a new direction
     * @param dir direction in which enemy currently moves
     */
    private void fixPosition(Enemy e,int dir) {
        int x = (int)e.getPosX()/32;
        int y = (int)e.getPosY()/32;
        switch(dir) {
            case RIGHT:
                if(x<19) x++;
                break;
            case DOWN:
                if(y<19) y++;
                break;
        }
        e.setPosX(x*32);
        e.setPosY(y*32);
    }

    /**
     * @param x x.position of tile
     * @param y y-position of tile
     * @return true if tile is inside of bounds
     */
    public boolean isInsideOfBounds(int x, int y) {
        return (x<20 && x>=0) && (y>=0 && y<20);
    }

    /**
     * @param spawnX x-coordinate of spawnpoint
     */
    public void setSpawnX(int spawnX) {
        this.spawnX = spawnX;
    }

    /**
     * 
     * @param spawnY  y-coordinate of spawnpoint
     */
    public void setSpawnY(int spawnY) {
        this.spawnY = spawnY;
    }

    /**
     * @param endX  x-coordinate of endpoint
     */
    public void setEndX(int endX) {
        this.endX = endX;
    }

    /**
     * @param endY  y-coordinate of endpoint
     */
    public void setEndY(int endY) {
        this.endY = endY;
    }

}
