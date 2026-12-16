package GameEntities;

import java.util.ArrayList;
import java.util.Arrays;
import Scenes.Playing;

public class RoundManager {
    private ArrayList<Round> rounds;
    private Playing play;
    private int cooldown;
    private int eindex;
    private boolean roundActive;
    private static final int DELAY_BETWEEN_SPAWNS = 15;

    public RoundManager(Playing playing) {
        play = playing;
        rounds = new ArrayList<>();
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0)))); // wird nicht aufgerufen
        initRounds();
    }

    /** */
    public void initRounds() {
        initEasyDiff();
        initMediumDiff();
        initHardDiff();
    }

    /**initailizes rounds 1-20 */
    private void initEasyDiff() {
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,0,1,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,1,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,1,1,1,1,1,0,0,0,0,0))));
    }

    /**initailizes rounds 21-40 */
    private void initMediumDiff() {
        rounds.add(new Round(new ArrayList<>(Arrays.asList(3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,0,0,0,0,0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,1,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,0,1,0,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0,0,0,1,1,1,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0,1,1,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,3,3,0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(3,3,3,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,3,3,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,3,3,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,3,3,3,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,3,3,1,1,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,1,1,1,1,1,0,0,2,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(3,3,3,3,3,3,3,3,3,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(3,3,2,2,3,1,1,1,1,2,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(3,3,3,2,2,2,2,2,1,1,1,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4))));
    }

    /**initailizes rounds 41-60 */
    private void initHardDiff() {
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,1,1,1,1,1,1,1,1,1,2,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,2,2,2,2,1,1,1,1,3,3,3,2,1,3,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,2,2,2,2,2,2,2,2,2,3,3,3,3,1,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,1,1,2,2,2,2,2,2,2,2,3,3,3,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(3,3,3,3,2,2,1,3,3,1,1,2,2,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,1,1,3,3,3,2,2,2,2,2,2,2,2,3,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,2,2,1,1,3,3,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,1,1,1,1,1,1,4,1,1,1,1,1,1,1,1,1,1,1,1,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,2,2,2,2,1,1,2,2,1,1,1,2,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,3,3,3,3,3,3,3,3,3,1,1,1,1,2,2,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,3,3,3,3,2,2,2,2,2,2,2,2,2,2,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,2,2,2,4,3,3,4,2,2,1,1,1,1,3,1))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,0,0,0,0,0,0,0,0,0,0,0,0,2,2,2,2,2,2,2,1,1,3,3))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(1,2,4,2,2,2,2,4,2,2,2,2,2,1,2,3,2,3,3,2,3,1,3,4))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,4,2,2,2,3,3,3,3,3,3,3,3,3,2,1,1,3,3,2,4))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,0,0,0,0,0,0,0,0,0,4,0,0,0,0,0,0,0,0,0,4,0,0,0,0,0,0,0,4,0,0,0,0,0,0,4,0,0,0))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(2,2,2,4,2,1,3,3,3,3,4,1,1,4,2,2,1,1,1,1,1,1,3,3,3,2))));
        rounds.add(new Round(new ArrayList<>(Arrays.asList(4,4,4,2,2,2,2,2,2,2,1,1,1,4,4,4,1,1,1,1,2,2,2,2,2,3,3,3,3,3,3,3,3,3,4,4))));
    }

    /**spawns enemies of a round and ends it when all enemies are dead */
    public void update() {
        if(isCooldownOver() && eindex<rounds.get(play.getRoundcount()).getEnemyList().size()) {
            play.getEnemies().spawnEnemy(rounds.get(play.getRoundcount()).getEnemyList().get(eindex));
            eindex++;
            resetCooldown();
        } else if (areEnemiesLeft() &&  eindex>=rounds.get(play.getRoundcount()).getEnemyList().size()){
            roundActive = false;
            eindex = 0;
        }
    }
    
    public boolean isCooldownOver() {
        cooldown--;
        return cooldown<=0;
    }

    public void resetCooldown() {
        cooldown = DELAY_BETWEEN_SPAWNS;
    }

    public boolean areEnemiesLeft() {
        return play.getEnemies().getEnemies().size() == 0;
    }

    public void reset() {
        eindex = 0;
        cooldown = 0;
        roundActive = false;
    }

    public boolean isRoundActive() {
        return roundActive;
    }

    public void roundStart() {
        roundActive = true;
    }
}
