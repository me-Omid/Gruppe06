package GameEntities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import GameEntities.Enemies.Enemy;
import GameEntities.Units.UnitTypes;
import Scenes.Playing;
import util.SoundEffectHelper;

public class ProjectileManager {
    private ArrayList<Projectile> projectiles;
    private ArrayList<BufferedImage> sprites;
    private ArrayList<BufferedImage> explosionAnimation;
    private ArrayList<Explosion> ex;
    private Playing play;

    public ProjectileManager(Playing playing, BufferedImage spritesheet) {
        play = playing;
        projectiles = new ArrayList<>();
        sprites = new ArrayList<>();
        explosionAnimation = new ArrayList<>();
        ex = new ArrayList<>(); 
        getSprites(spritesheet);
    }

    private void playExplosionSound() {
        SoundEffectHelper.getSoundeffect("hit 3 strong attack.wav").start();
    }

    /**updates all projectiles and explosions */
    public synchronized void update() {
        updateProjectiles();
        removeInactives();
        for(Explosion ex: ex) {
            if(ex.isExploded()){
                ex.explode();
            }
        }
    }
   

    private void updateProjectiles() {
        for(Projectile p: projectiles) {
            if(p.isActive()) {
                p.move();
                for(Enemy e: play.getEnemies().getEnemies()) {
                    if(e.getHurtBox().intersects(p.getHitbox()) && p.isActive()) {
                        if(p.getType() == UnitTypes.CANNON) {
                            playExplosionSound();
                            ex.add(new Explosion(e.getPosX(), e.getPosY(), p.getDmg()));
                            p.setActive(false);
                        }
                        if(p.getType() == UnitTypes.DEFENDER) {
                            if(!p.hitEnemy(e)) {
                                p.addHitEnemy(e);
                                e.losehp(p.getDmg());
                            }
                            if(p.getHitEnemiesNum()>p.getMaxPierce()) {
                                p.setActive(false);
                            }
                        }
                        if(p.getType() == UnitTypes.ANTI_VIRUS) {
                            e.losehp(p.getDmg());
                            p.setActive(false);
                        }
                    }       
                }
            }
        }
    }

    public synchronized void addProjectile(Projectile p) {
        projectiles.add(p);
    }

    private void getSprites(BufferedImage image) {
        for(int i=3;i<6;i++) {
            sprites.add(image.getSubimage(32*i, 64, 32, 32));
        }
        for(int i=0;i<5;i++) {
            explosionAnimation.add(image.getSubimage(32*i, 96, 32, 32));
        }
    }

    public synchronized void draw(Graphics g) {
        for(Projectile p: projectiles) {
            if(p.isActive()) {
                p.drawProjectile(g, sprites.get(p.getType()));
            }
        }
        for(Explosion e: ex) {
            if(e.isActive()) {
                e.playAnimation(g);
            }
        }
    }

    public ArrayList<Projectile> getProjectiles() {
        return projectiles;
    }

    private void removeInactives() {
        Iterator<Projectile> proj = projectiles.iterator();
        while(proj.hasNext()) {
            if(!proj.next().isActive()) {
                proj.remove();
            }
        }
    }

  
    private  class Explosion {
        private float x;
        private float y;
        private int index;
        private int cooldown;
        private boolean active = true;
        private int dmg;
        private int radius;
        private boolean exploded = true;

        public Explosion(float x, float y, int dmg) {
            this.x = x;
            this.y = y;
            this.dmg = dmg;
            radius = 20;
        }

        public void playAnimation(Graphics g) {
            if(index<explosionAnimation.size()) {
                g.drawImage(explosionAnimation.get(index), (int)x, (int) y, null);
            } else  {
                active = false;
            }
            if(isCooldownOver() && index<explosionAnimation.size()) {
                index++;
                resetCooldown();
            }
        }

        /**deal damage to all enemies in the explosion radius */
        private void explode() {
            for(Enemy e: play.getEnemies().getEnemies()) {
                if(isInExplosionradius(e)) {
                    e.losehp(dmg);
                }
            }
            exploded = false;
        }

        private boolean isInExplosionradius(Enemy e) {
            float ex = e.getPosX();
            float ey = e.getPosY();
            float dx = Math.abs(ex-x);
            float dy = Math.abs(ey-y);
            int distance = (int) Math.hypot(dx, dy);
            return distance<=radius;
        }

        public boolean isCooldownOver() {
            cooldown--;
            return cooldown<=0;
        }

        public void resetCooldown() {
            cooldown = 3;
        }

        public boolean isActive() {
            return active;
        }

        public boolean isExploded() {
            return exploded;
        }
    }
}
