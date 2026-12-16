package GameEntities.Enemies;

public class Trojan extends Enemy {

    /**@see enemy constructor */
    public Trojan(float x, float y, int id) {
        super(x, y, id);
        setType(EnemyTypes.TROJAN);
        setSpeed(0.5f);
        setHp(2000);
        setDamage(100);
    }

}
