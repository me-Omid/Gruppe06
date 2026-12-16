package GameEntities;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.HashSet;

import GameEntities.Enemies.Enemy;
import GameEntities.Units.Defender;
import GameEntities.Units.Unit;
import GameEntities.Units.UnitTypes;

public class Projectile {
    private float posx;
    private float posy;
    private int dmg;
    //private float speed;
    private float xspeed;
    private float yspeed;
    private float tx;
    private float ty;
    private Rectangle hitbox;
    private boolean active;
    private int type;
    private boolean isPiercing = false;
    private HashSet<Enemy> hitenemies;
    private int maxPierce;

    /**
     * 
     * @param u unit that shoots this projectile
     * @param ex x-position of tarhet enemy 
     * @param ey y-position of tarhet enemy 
     */
    public Projectile(Unit u, float ex, float ey) {
        posx = u.getPosx()+16;
        posy = u.getPosy()+16;
        active = true;
        tx = ex;
        ty = ey;
        initSpeed();
        this.type = u.getType();
        this.dmg = u.getDmg();
        hitbox = new Rectangle((int)posx,(int)posy,32,32);
        if(type == UnitTypes.DEFENDER) {
            isPiercing = true;
            maxPierce = ((Defender)u).getMaxPierce();
            hitenemies = new HashSet<>();
        }
    }

    /**moves enemy towards target */
    public void move() {
        posx += xspeed;
        posy += yspeed;
        hitbox.setLocation((int)posx, (int)posy);
    }

    /**
     * @return hitbox
     */
    public Rectangle getHitbox() {
        return hitbox;
    }

    /**initializes the speed values for x and y directions */
    public void initSpeed() {
        float speed = UnitTypes.getProjectileSpeed(type);
        int xdistance = (int)Math.abs(tx-posx);
        int ydistance = (int)Math.abs(ty-posy);
        int total = xdistance+ydistance;
        xspeed = (float)xdistance/total;
        xspeed *= speed;
        yspeed = speed-xspeed;
        if(tx<posx) {
            xspeed *= -1;
        }
        if(ty<posy) {
            yspeed *= -1;
        }
    }

    /**
     * draws the projectile
     * @param g graphics object
     * @param sprite projectile sprite
     */
    public void drawProjectile(Graphics g, BufferedImage sprite) {
        g.drawImage(sprite, (int)posx , (int)posy, null);
    }

    /**
     * @return true if projectile is out of bounds
     */
    public boolean isOutOfBounds() {
        return (posx<0||posx>640)||(posy<0||posy>640);
    }

     public float getPosx() {
        return posx;
    }


    public float getPosy() {
        return posy;
    }

    public int getDmg() {
        return dmg;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getType() {
        return type;
    }

    public boolean isPiercing() {
        return isPiercing;
    }

    /**
     * @return the number of enemie this projectile can pierce through before becoming inactive
     */
    public int getMaxPierce() {
        return maxPierce;
    }

    /**
     * @param e checked enemy
     * @return true if projectile has already hit this enemy
     */
    public boolean hitEnemy(Enemy e) {
        return hitenemies.contains(e);
    }

    public void addHitEnemy(Enemy e) {
        hitenemies.add(e);
    }

    /**
     * @return number of enemeies the projectile has hit
     */
    public int getHitEnemiesNum() {
        return hitenemies.size();
    }
}
