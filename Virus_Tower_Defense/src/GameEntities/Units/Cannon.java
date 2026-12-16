package GameEntities.Units;

public class Cannon extends Unit {

    public Cannon(int x, int y) {
        super(x, y);
        setType(UnitTypes.CANNON);
        setRange(UnitTypes.getRange(getType()));
        setCooldown(60);
        incSellValue(UnitTypes.getPrice(getType()));
        incDmg(60);
    }

    @Override
    public void upgradeRange() {
        switch (getUpgradeindex2()) {
        case 0:
            incRange(5);
            break;
        case 1:
            incRange(10);
            break;
        }
        incUpgradeindex2();
    }

    @Override
    public void upgradeDamage() {
          switch (getUpgradeindex1()) {
            case 0:
                incDmg(20);
                break;
            case 1:
                incDmg(20);
            case 2:
                incDmg(20);
        }
        incUpgradeindex1();
    }

    @Override
    public void upgradeFirerate() {
        if(getUpgradeindex2()==2) {
            incFirerate(15);
        }
        incUpgradeindex2();
    }
}
