package GameEntities.Units;

public class Antivirus extends Unit {

    public Antivirus(int x, int y) {
        super(x, y);
        setType(UnitTypes.ANTI_VIRUS);
        setRange(UnitTypes.getRange(getType()));
        setCooldown(30);
        incSellValue(UnitTypes.getPrice(getType()));
        incDmg(15);
    }

    @Override
    public void upgradeRange() {
        switch (getUpgradeindex2()) {
            case 0:
                incRange(15);
                break;
            case 1:
                incRange(15);
                break;
        }
        incUpgradeindex2();
    }

    @Override
    public void upgradeDamage() {
        switch (getUpgradeindex1()) {
            case 0:
                incDmg(10);
                break;
            case 1:
                incDmg(15);
            default:
                break;
        }
        incUpgradeindex1();
    }

    @Override
    public void upgradeFirerate() {
        if(getUpgradeindex1()==2) {
            incFirerate(10);
        }
        incUpgradeindex1();
    }

}
