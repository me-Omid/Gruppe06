package GameEntities.Enemies;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import static util.Direction.*;

public abstract class Enemy {
    private int hp;
    private float speed;
    private int damage;
    private float posx;
    private float posy;
    private Rectangle hurtbox;
    private int lastdir;
    private boolean isAlive = true;
    private boolean isCamo = false;
    private int type;
    private int id;

    /**
     * Constructor
     * @param x x-positon
     * @param y y-position
     * @param id id for the enemy
     */
    public Enemy(float x, float y, int id) {
        this.id = id;
        posx = x;
        posy = y;
        hp = 100;
        speed = 1;
        damage = 10;
        lastdir = -1;
        hurtbox = new Rectangle((int)posx, (int)posy, 32, 32);
    }

    /**
     * moves enemy in a direction
     * @param dir direction in which the enemy should move
     */
    public void move(int dir) {
        lastdir = dir;
        if(isInsideOfBounds()) {
            switch(dir) {
            case LEFT:
                posx-=speed;
                break;
            case UP:
                posy-=speed;
                break;
            case RIGHT:
                posx+=speed;
                break;
            case DOWN:
                posy+=speed;
                break;
            }
        }
        hurtbox.setLocation((int)posx,(int)posy);  
    }

    /**
     * enemy loses HP
     * @param dmg taken damage
     */
    public void losehp(int dmg) {
        hp -= dmg;
        if(hp <= 0) {
            isAlive = false;
        }
    }

    /**
     * draws enemysprite
     * @param g graphics object
     * @param sprite enemysprite
     */
    public void drawEnemy(Graphics g, BufferedImage sprite) {
        g.drawImage(sprite, (int)posx, (int)posy, null);
    }

    /**
     * @return speed
     */
    public float getSpeed() {
        return speed;
    }

    /**
     * @return x-position
     */
    public float getPosX() {
        return posx;
    }

    /**
     * @return y-position
     */
    public float getPosY() {
        return posy;
    }

    /**
     * @return last direction in which the enemy moved
     */
    public int getlastDirection() {
        return lastdir;
    }
    
    /**
     * @param dir last direction
     */
    public void setLastDirection(int dir) {
        lastdir = dir;
    }

    /**
     * @param newx new x-position
     */
    public void setPosX(float newx) {
        posx = newx;
    }

    /**
     * @param newy new y-position
     */
    public void setPosY(float newy) {
        posy = newy;
    }

    /**
     * @return enemys damage
     */
    public int getDamage() {
        return damage;
    }

    /**
     * @return enemy hurtbox
     */
    public Rectangle getHurtBox() {
        return hurtbox;
    }

    /**
     * @return true if enemy alive
     */
    public boolean isAlive() {
        return isAlive;
    }

    /**
     * @return true if enemy is inside bounds
     */
    public boolean isInsideOfBounds() {
        int x = (int)posx/32;
        int y = (int)posy/32;
        return (x<20 && x>=0) && (y>=0 && y<20);
    }

    /**
     * 
     * @return true if enemy is camouflaged
     */
    public boolean isCamo() {
        return isCamo;
    }

    /**
     * @param isCamo if enemy should be camouflaged
     */
    public void setCamo(boolean isCamo) {
        this.isCamo = isCamo;
    }

    /**
     * @return enemy type
     */
    public int getType() {
        return type;
    }

    /**
     * @param type enemy type
     */
    public void setType(int type) {
        this.type = type;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Enemy) {
            Enemy e = (Enemy)obj;
            return this.id == e.id;
        }
        return false;
    }

    /**
     * @param speed speed value
     */
    protected void setSpeed(float speed) {
        this.speed = speed;
    }

    /**
     * @param hp HP value
     */
    protected void setHp(int hp) {
        this.hp = hp;
    }

    /**
     * @param damage damage value
     */
    protected void setDamage(int damage) {
        this.damage = damage;
    }

    /**
     * @param isAlive if enemy should be alive
     */
    public void setAlive(boolean isAlive) {
        this.isAlive = isAlive;
    }
}
