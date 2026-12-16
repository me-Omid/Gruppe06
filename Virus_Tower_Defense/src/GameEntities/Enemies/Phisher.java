package GameEntities.Enemies;

public class Phisher extends Enemy {
    private static final int HP = 150;
    private static final int DMG = 10;
    private static final float SPEED = 2;
    
    /**@see enemy constructor */
    public Phisher(float x, float y, int id) {
        super(x, y, id);
        setCamo(true);
        setType(EnemyTypes.PHISHER);
        setSpeed(SPEED);
        setHp(HP);
        setDamage(DMG);
    }
}
