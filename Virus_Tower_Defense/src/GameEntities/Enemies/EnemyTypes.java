package GameEntities.Enemies;

public class EnemyTypes {
    public static final int VIRUS_A = 0;
    public static final int VIRUS_B = 1;
    public static final int VIRUS_C = 2;
    public static final int PHISHER = 3;
    public static final int TROJAN = 4;

    /**
     * 
     * @param type enemy type
     * @return the gold value that gets earned when an enemy dies
     */
    public static int getGoldDrop(int type) {
        switch (type) {
            case VIRUS_A:
                return 10;
            case VIRUS_B:
                return 15;
            case VIRUS_C:
                return 20;
            case PHISHER:
                return 20;
            case TROJAN:
                return 100;
        }
        return 0;
    }
}
