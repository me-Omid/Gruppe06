package GameEntities.Enemies;

import static GameEntities.Enemies.EnemyTypes.VIRUS_A;
import static GameEntities.Enemies.EnemyTypes.VIRUS_B;
import static GameEntities.Enemies.EnemyTypes.VIRUS_C;

public class Virus extends Enemy {
    /**
     * @param x x-position
     * @param y y-position
     * @param id enemy id
     * @param type enemy type (VIRUS_A,VIRUS_B,VIRUS_C)
     */
    public Virus(float x, float y, int id, int type) {
        super(x, y, id);
        setType(type);
        initStats(type);

    }

     /**
      * constructor for Virus enemys that get spawned when Trojan dies
     * @param x x-position
     * @param y y-position
     * @param id enemy id
     * @param dir last direction of Trojan enemy
     * @param type enemy type (VIRUS_A,VIRUS_B,VIRUS_C)
     */
    public Virus(float x, float y, int id, int dir, int type) {
        super(x, y, id);
        setLastDirection(dir);
        setType(type);
        initStats(type);
    }

    /**
     * inits the stats for the type
     * @param type Virus enemy type
     */
    private void initStats(int type) {
        int dmg = 0;
        float speed = 0;
        int hp = 0;
        switch(type) {
            case VIRUS_A:
                dmg = 5;
                speed = 1;
                hp = 100;
                break;
            case VIRUS_B:
                dmg = 10;
                speed = 1.25f;
                hp = 200;
                break;
            case VIRUS_C:
                dmg = 15;
                speed = 1.5f;
                hp = 300;
                break;
        }
        setSpeed(speed);
        setHp(hp);
        setDamage(dmg);
    }

}
