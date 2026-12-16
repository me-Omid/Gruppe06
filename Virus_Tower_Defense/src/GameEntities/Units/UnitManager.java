package GameEntities.Units;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import GameEntities.Projectile;
import GameEntities.Enemies.Enemy;
import Scenes.Playing;
import util.SoundEffectHelper;

public class UnitManager {
    private ArrayList<Unit> units;
    private ArrayList<BufferedImage> unitsprites;
    private Playing play;

    public UnitManager(Playing playing, BufferedImage spritesheet) {
        units = new ArrayList<>();
        unitsprites = new ArrayList<>();
        play = playing;
        getSprites(spritesheet);
    }

    /**
     * 
     * @param unittype unit that is placed
     * @param x x-position of placement
     * @param y y-position of placement
     */
    public synchronized void addUnit(int unittype, int x, int y) {
        switch(unittype) {
            case UnitTypes.ANTI_VIRUS:
                units.add(new Antivirus(x,y));
                break;
            case UnitTypes.DEFENDER:
                units.add(new Defender(x, y));
                break;
            case UnitTypes.CANNON:
                units.add(new Cannon(x, y));
                break;
        }
    }

    /**
     * draws all units
     * @param g
     */
    public synchronized void draw(Graphics g) {
        for(Unit u: units) {
            u.drawUnit(g, unitsprites.get(u.getType()));
        }
    }
    
    /**updates all units */
    public synchronized void update() {
        for(Unit u: units) {
            u.cooldownTicking();
            for(Enemy e: play.getEnemies().getEnemies()) {
                if(u.isInRange(e) && e.isAlive() && canDetectEnemy(u, e)) {
                    if(u.isCooldownOver()) {
                        playShootSound();
                        play.getProjectiles().addProjectile(new Projectile(u, e.getPosX(), e.getPosY()));
                        u.resetCooldown();
                    }
                }
            }
        }
    }

    /**loads unitsprites
     * @param image spritesheet
     */
    private void getSprites(BufferedImage image) {
        for(int i=0;i<3;i++) {
            unitsprites.add(image.getSubimage(32*i, 64, 32, 32));
        }
    }

    /**
     * @param x x-position of mouseclick
     * @param y y-position of mouseclick
     * @return true if a unit was clicked
     */
    public boolean clickedUnit(int x, int y) {
        for(Unit u: units) {
            if(u.getBounds().contains(x,y)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Unit> getUnits() {
        return units;
    }

    public ArrayList<BufferedImage> getUnitsprites() {
        return unitsprites;
    }

    /**
     * @param u unit that is checked
     * @param e enemy that is checked
     * @return true if unit can detect this enemy
     */
    public boolean canDetectEnemy(Unit u, Enemy e) {
        if(e.isCamo()) {
            return u.isCanDetectCamo();
        }
        return true;
    }

    /**
     * @param x x-position of mouseclick
     * @param y y-position of mouseclick
     * @return unit that that ges clicked
     */
    public Unit getUnitAtPos(int x, int y) {
        int posx = (x/32)*32;
        int posy = (y/32)*32;
        for(Unit u: units) {
            if(u.getPosx()==posx && u.getPosy() == posy) {
                return u;
            }
        }
        return null;
    }

    public synchronized void removeUnit(Unit u) {
        units.remove(u);
    }

    private void playShootSound() {
        SoundEffectHelper.getSoundeffect("attack variation.wav").start();
    }

   
}
