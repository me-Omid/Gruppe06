package GameEntities;

import java.util.ArrayList;

public class Round {
    private ArrayList<Integer> enemyList;

    /**
     * @param enemyList list of enemies in this round
     */
    public Round(ArrayList<Integer> enemyList) {
        this.enemyList = enemyList;
    }

    /**
     * @return list of enemies in this round
     */
    public ArrayList<Integer> getEnemyList() {
        return enemyList;
    }
}
