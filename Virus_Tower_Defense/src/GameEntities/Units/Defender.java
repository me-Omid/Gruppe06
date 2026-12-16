package GameEntities.Units;

public class Defender extends Unit {
    
    private int maxPierce;

    public Defender(int x, int y) {
        super(x, y);
        maxPierce = 3;
        setType(UnitTypes.DEFENDER);
        setRange(UnitTypes.getRange(getType()));
        setCooldown(15);
        incSellValue(UnitTypes.getPrice(getType()));
        incDmg(6);
    }

    @Override
    public void upgradeRange() {
        switch (getUpgradeindex2()) {
            case 0:
                incRange(5);
                break;
            case 1:
                incRange(5);
                break;
            case 2:
                incRange(10);
                break;
        }
        incUpgradeindex2();
    }

    @Override
    public void upgradeDamage() {
          switch (getUpgradeindex1()) {
            case 0:
                incDmg(3);
                break;
            case 1:
                incDmg(3);
                break;
        }
        incUpgradeindex1();
    }

    @Override
    public void upgradeFirerate() {
        if(getUpgradeindex1()==2) {
            incFirerate(5);
        }
        incUpgradeindex1();
    }

    public void upgradePiercing() {
        incUpgradeindex2();
        maxPierce = 5;
    }

    public int getMaxPierce() {
        return maxPierce;
    }

    

}
