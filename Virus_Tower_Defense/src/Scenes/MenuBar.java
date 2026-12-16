package Scenes;

import static GameEntities.Units.UnitTypes.*;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.border.Border;

import GameEntities.Units.Defender;
import GameEntities.Units.Unit;
import GameEntities.Units.UnitTypes;
import main.GameScreen;

public class MenuBar {
    private int x;
    private int y;
    private int height;
    private int width;
    private Playing play;
    private ArrayList<JButton> unitb;
    private JButton upgradepath1;
    private JButton upgradepath2;
    private JButton roundstart;
    private int selectedUnit;
    private JButton sell;
    private boolean isUnitMenuNotShown = true;
    private boolean notEnoughGold;
    private int price1;
    private int price2;

    public MenuBar(int x, int y, int height, int width, Playing playing) {
        play = playing;
        unitb = new ArrayList<>();
        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
        initButtons();
    }

    private void initButtons() {
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        for(int i=0;i<3;i++) {
            int type = i;
            JButton b = new JButton();
            b.setBorder(border);
            b.setBackground(Color.DARK_GRAY);
            b.setBounds(120, 640+i*30, 30, 30);
            b.addActionListener(e->{selectedUnit = type; unitSelected();});
            ImageIcon sprite = new ImageIcon(play.getUnits().getUnitsprites().get(i));
            b.setIcon(sprite);
            b.setFocusable(false);
            unitb.add(b);
        }
        roundstart = new JButton("Runde starten");
        roundstart.setBounds(480,650,150,30);
        roundstart.addActionListener(e -> {play.roundStart(); roundstart.setEnabled(false);});
        roundstart.setFocusable(false);
        sell = new JButton("verkaufen");
        sell.setBounds(270, 700, 120, 20);
        sell.addActionListener(e->{
            play.sellUnit();
        });
        sell.setFocusable(false);
        upgradepath1 = new JButton();
        upgradepath1.setBounds(270, 640, 120, 20);
        upgradepath1.setFocusable(false);
        upgradepath2 = new JButton();
        upgradepath2.setBounds(270, 670, 120, 20);
        upgradepath2.setFocusable(false);
    }

    public void draw(Graphics g) {
        g.setColor(Color.gray);
        g.fillRect(x, y, width, height);
        drawText(g, 10, 642,"HP: "+play.getHp());
        drawText(g, 10, 662, "Gold: "+play.getGold());
        drawText(g, 10, 682, "Runde: "+play.getRoundcount()+"/"+play.getLastround());
        drawText(g,160,640,UnitTypes.getPrice(ANTI_VIRUS)+" G");
        drawText(g,160,670,UnitTypes.getPrice(DEFENDER)+" G");
        drawText(g,160,700,UnitTypes.getPrice(CANNON)+" G");
        drawUpgradeArea(g);
        if(notEnoughGold) {
            printNotEnoughGold(g);
        }
        if(play.isUnitSelected()) {
            drawText(g, 480, 700, "Rechtsklick zum Abbrechen");
        }
    }

    public void drawText(Graphics g,int x,int y,String text) {
        g.setColor(Color.BLACK);
        int heigth = g.getFontMetrics().getHeight();
        g.drawString(text, x, y+heigth);
    }

    public ArrayList<JButton> getButtons() {
        return unitb;
    }

    public void showButtons() {
        GameScreen screen = play.getGame().getGamescreen();
        for(JButton b: unitb) {
            screen.add(b);
        }
        screen.add(roundstart);
    }

    private void unitSelected() {
        play.setUnitClicked(true);
    }

    public int getSelectedUnit() {
        return selectedUnit;
    }

    public void drawUpgradeArea(Graphics g) {
        if(play.isUnitClicked()) {
            g.drawImage(play.getUnits().getUnitsprites().get(play.getClickedUnit().getType()), 200, 650, 64,64,null);
            if(isUnitMenuNotShown) {
                GameScreen screen = play.getGame().getGamescreen();
                screen.add(sell);
                screen.add(upgradepath1);
                screen.add(upgradepath2);
                isUnitMenuNotShown = false;
            }
            Unit unit = play.getClickedUnit();
            int type = unit.getType();
            int index1 = unit.getUpgradeindex1();
            int index2 = unit.getUpgradeindex2();
            price1 = UnitTypes.getUpgradepath1Prices(type, index1);
            price2 = UnitTypes.getUpgradepath1Prices(type, index2);
            drawText(g, 390, 640, "Tier "+index1+"|"+price1+" Gold");
            drawText(g, 390, 670, "Tier "+index2+"|"+price2+" Gold");
            drawText(g,390,700,play.getClickedUnit().getSellValue()+" Gold");  
        }
    }
    
    public void initUpgradeButtons(Unit u) {
        notEnoughGold = false;
        if(upgradepath1.getActionListeners().length!=0) {
            upgradepath1.removeActionListener(upgradepath1.getActionListeners()[0]);
        }
        if(upgradepath2.getActionListeners().length!=0) {
            upgradepath2.removeActionListener(upgradepath2.getActionListeners()[0]);
        }
        upgradepath1.setEnabled(true);
        upgradepath2.setEnabled(true);
        int uindex1 = u.getUpgradeindex1();
        int uindex2 = u.getUpgradeindex2();
        if((uindex1>2 && uindex2==2)||uindex2>2) {
            upgradepath2.setEnabled(false);
        }
        if(uindex1>2||(uindex1==2 && uindex2>2)) {
            upgradepath1.setEnabled(false);
        }
        ActionListener damageUpgrade = (e->{upgradeDamage(u);});
        ActionListener rangeUpgrade = (e->upgradeRange(u));
        ActionListener firerateUpgrade = (e->upgradeFirerate(u));
        switch (u.getType()) {
            case ANTI_VIRUS:
                if(uindex1<=1) {
                    setToDamageUpgrade(upgradepath1, damageUpgrade);
                } else {
                    setToFirerateUpgrade(upgradepath1, firerateUpgrade);
                }
                if(uindex2<=1) {
                    setToRangeUpgrade(upgradepath2, rangeUpgrade);
                } else if(uindex2>=2) {
                    upgradepath2.setText("Camoview");
                    upgradepath2.addActionListener(e->upgradeCamoDetection(u));
                }
                break;
            case DEFENDER:
                 if(uindex1<=1) {
                    setToDamageUpgrade(upgradepath1, damageUpgrade);
                } else {
                    setToFirerateUpgrade(upgradepath1, firerateUpgrade);
                }
                if(uindex2<=1) {
                    setToRangeUpgrade(upgradepath2, rangeUpgrade);
                } else {
                    upgradepath2.setText("Piercing Up");
                    upgradepath2.addActionListener(e->upgradePiercing(u));
                }
                break;
            case CANNON:
                setToDamageUpgrade(upgradepath1, damageUpgrade);
                if(uindex2<=1) {
                    setToRangeUpgrade(upgradepath2, rangeUpgrade);
                } else {
                    setToFirerateUpgrade(upgradepath2, firerateUpgrade);
                }
                break;
        }
    }

    private void upgradeCamoDetection(Unit u) {
        if(hasEnoughGold(price2)) {
            u.setCanDetectCamo(true);
            u.incUpgradeindex2();
            u.incSellValue(price2);
            initUpgradeButtons(u);
            play.reduceGold(price2);
            notEnoughGold = false;
        } else {
            notEnoughGold = true;
        }
    }

    private void upgradePiercing(Unit u) {
        if(hasEnoughGold(price2)) {
            ((Defender) u).upgradePiercing();
            u.incSellValue(price2);
            initUpgradeButtons(u);
            play.reduceGold(price2);
            notEnoughGold = false;
        } else {
            notEnoughGold = true;
        }
    }

    private void upgradeDamage(Unit u) {
        //int price = UnitTypes.getUpgradepath1Prices(u.getType(), u.getUpgradeindex1());
        if(hasEnoughGold(price1)) {
            play.reduceGold(price1);
            u.upgradeDamage();
            u.incSellValue(price1);
            initUpgradeButtons(u);
            notEnoughGold = false;
        } else {
            notEnoughGold = true;
        }
        
    }

    private void upgradeRange(Unit u) {
        if(hasEnoughGold(price2)) {
            play.reduceGold(price2);
            u.upgradeRange();
            u.incSellValue(price2);
            initUpgradeButtons(u);
            notEnoughGold = false;
        } else {
            notEnoughGold = true;
        }
    }

    private void upgradeFirerate(Unit u) {
        int price;
        if(u.getType()==ANTI_VIRUS) {
            price = price1;
        } else {
            price = price2;
        }
        if(hasEnoughGold(price)) {
            play.reduceGold(price);
            u.upgradeFirerate();
            u.incSellValue(price);
            initUpgradeButtons(u);
            notEnoughGold = false;
        } else {
            notEnoughGold = true;
        }
       
    }

    private void setToDamageUpgrade(JButton upgrade, ActionListener upgradeaction) {
        upgrade.setText("Damage Up");
        upgrade.addActionListener(upgradeaction);
    }

    private void setToRangeUpgrade(JButton upgrade, ActionListener upgradeaction) {
        upgrade.setText("Range Up");
        upgrade.addActionListener(upgradeaction);
    }

    private void setToFirerateUpgrade(JButton upgrade, ActionListener upgradeaction) {
        upgrade.setText("Firerate Up");
        upgrade.addActionListener(upgradeaction);
    }

    public void removeUpgradeArea() {
        GameScreen screen = play.getGame().getGamescreen();
        screen.remove(sell);
        screen.remove(upgradepath1);
        screen.remove(upgradepath2);
    }

    public JButton getRoundstart() {
        return roundstart;
    }

    public JButton getSell() {
        return sell;
    }

    public void reset() {
        isUnitMenuNotShown = true;
        roundstart.setEnabled(true);
        removeUpgradeArea();
    }

    public boolean hasEnoughGold(int price) {
        return price<=play.getGold();
    }

    public void setUnitMenuNotShown(boolean isUnitMenuNotShown) {
        this.isUnitMenuNotShown = isUnitMenuNotShown;
    }

    public void printNotEnoughGold(Graphics g) {
        g.setColor(Color.RED);
        g.drawString("Nicht Genug Gold", 480, 680+g.getFontMetrics().getHeight());
    }

    public void setNotEnoughGold(boolean notEnoughGold) {
        this.notEnoughGold = notEnoughGold;
    }
}