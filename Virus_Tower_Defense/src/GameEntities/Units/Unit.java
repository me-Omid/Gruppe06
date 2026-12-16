package GameEntities.Units;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import GameEntities.Enemies.Enemy;

public abstract class Unit {
    private int posx;
    private int posy;
    private int dmg;
    private float range;
    private Rectangle bounds;
    private int cooldownTick;
    private int cooldown;
    private boolean canDetectCamo = false;
    private int type;
    private int upgradeindex1;
    private int upgradeindex2;
    private int sellValue;

    /**
     * 
     * @param x x-position
     * @param y y-position
     */
    public Unit(int x, int y) {
        posx = (x/32)*32;
        posy = (y/32)*32;
        bounds = new Rectangle(posx, posy, 32, 32);
    }

    /**
     * @param g graphics object
     * @param img unit sprite
     */
    public void drawUnit(Graphics g,BufferedImage img) {
        g.drawImage(img, posx, posy, null);
    }

    /**
     * 
     * @param e enemy that gets checked
     * @return true if enemy is in attack range
     */
    public boolean isInRange(Enemy e) {
        float ex = e.getPosX();
        float ey = e.getPosY();
        int offset = 16;
        float dx = Math.abs(ex-posx);
        float dy = Math.abs(ey-posy);
        int distance = (int) Math.hypot(dx, dy);
        return distance<=range+offset;
    }

    /**
     * @return x-position
     */
    public int getPosx() {
        return posx;
    }

     /**
     * @return y-position
     */
    public int getPosy() {
        return posy;
    }

    /**
     * @return unit bounds
     */
    public Rectangle getBounds() {
        return bounds;
    }

    /**
     * @return true if attackcooldown is over
     */
    public boolean isCooldownOver() {
        return cooldownTick>=cooldown;
    }

    /**ticks the cooldowntick */
    public void cooldownTicking() {
        cooldownTick++;
    }

    /**resetes cooldown */
    public void resetCooldown() {
        cooldownTick = 0;
    }

    /**
     * @return attack range
     */
    public float getRange() {
        return range;
    }

    /**
     * @return true if enemy can detect camouflaged enemies
     */
    public boolean isCanDetectCamo() {
        return canDetectCamo;
    }

    /**
     * @return unit type
     */
    public int getType() {
        return type;
    }

    /**
     * @param type unit type
     */
    public void setType(int type) {
        this.type = type;
    }
    
    /**
     * @return the current upgradeindex for upgradepath1
     */
    public int getUpgradeindex1() {
        return upgradeindex1;
    }


    public void incUpgradeindex1() {
        upgradeindex1++;
    }

    /**
     * @return the current upgradeindex for upgradpath2
     */
    public int getUpgradeindex2() {
        return upgradeindex2;
    }

    public void incUpgradeindex2() {
        upgradeindex2++;
    }

    public abstract void upgradeRange();

    public abstract void upgradeDamage();

    public abstract void upgradeFirerate();

    public void setCanDetectCamo(boolean canDetectCamo) {
        this.canDetectCamo = canDetectCamo;
    }

    protected void incDmg(int dmg) {
        this.dmg += dmg;
    }

    protected void incRange(float range) {
        this.range += range;
    }

    protected void incFirerate(int reduction) {
        cooldown -= reduction;
    }

    protected void setDmg(int dmg) {
        this.dmg = dmg;
    }

    protected void setRange(float range) {
        this.range = range;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public void incSellValue(int value) {
        sellValue += value/2;
    }

    public int getDmg() {
        return dmg;
    }

    public int getSellValue() {
        return sellValue;
    }
}
