package GameEntities.Units;

public class UnitTypes {
    public static final int ANTI_VIRUS = 0;
    public static final int DEFENDER = 1;
    public static final int CANNON = 2;

    public static int getPrice(int type) {
        switch(type) {
            case ANTI_VIRUS:
                return 80;
            case DEFENDER:
                return 150;
            case CANNON:
                return 300;
        }
        return 0;
    }

    public static int getRange(int type) {
        switch(type) {
            case ANTI_VIRUS:
                return 96;
            case DEFENDER:
                return 75;
            case CANNON:
                return 64;
        }
        return 0;
    }

    public static float getProjectileSpeed(int type) {
        switch(type) {
            case ANTI_VIRUS:
                return 8;
            case DEFENDER:
                return 10;
            case CANNON:
                return 6;
        }
        return 0;
    }

    public static int getUpgradepath1Prices(int type, int upgradeindex) {
        switch(type) {
            case ANTI_VIRUS:
                if(upgradeindex==0) return 50;
                if(upgradeindex==1) return 75;
                if(upgradeindex>=2) return 120;
                break;
            case DEFENDER:
                if(upgradeindex==0) return 50;
                if(upgradeindex==1) return 75;
                if(upgradeindex>=2) return 120;
                break;
            case CANNON:
                if(upgradeindex==0) return 80;
                if(upgradeindex==1) return 90;
                if(upgradeindex>=2) return 120;
                break;
        }
        return 0;
    }
    public static int getUpgradepath2Prices(int type, int upgradeindex) {
        switch(type) {
            case ANTI_VIRUS:
                if(upgradeindex==0) return 30;
                if(upgradeindex==1) return 50;
                if(upgradeindex>=2) return 100;
                break;
            case DEFENDER:
                if(upgradeindex==0) return 30;
                if(upgradeindex==1) return 40;
                if(upgradeindex>=2) return 80;
                break;
            case CANNON:
                if(upgradeindex==0) return 60;
                if(upgradeindex==1) return 60;
                if(upgradeindex>=2) return 100;
                break;
        }
        return 0;
    }
    
}
