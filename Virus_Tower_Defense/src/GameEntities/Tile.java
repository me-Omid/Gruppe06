package GameEntities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Tile {
    private BufferedImage sprite;

    public Tile(BufferedImage sprite) {
        this.sprite = sprite;
    }

     public void draw(Graphics g, int x, int y) {
        g.drawImage(sprite, x*32, y*32, null);
    }

    public BufferedImage getSprite() {
        return sprite;
    }

}
