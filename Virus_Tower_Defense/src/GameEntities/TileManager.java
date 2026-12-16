package GameEntities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class TileManager {
    private ArrayList<BufferedImage> tilesprites;
    private ArrayList<Tile> tiles;

    public TileManager(BufferedImage spritesheet) {
        tiles = new ArrayList<>();
        tilesprites = new ArrayList<>();
        getSprites(spritesheet);
        initTiles();
    }

    public void drawTile(Graphics g, int type, int posx, int posy) {
        g.drawImage(tiles.get(type).getSprite(), 32*posx,32*posy, null);
    }

    /**
     * draws the tiles of the level
     * @param g
     * @param lvl levellayout
     */
    public void draw(Graphics g, int[][] lvl) {
        for(int i = 0;i<20;i++) {
            for(int j = 0;j<20;j++) {
                int id = lvl[i][j];
                tiles.get(id).draw(g, i, j);
            }
        }
    }

    public ArrayList<Tile> getTiles() {
        return tiles;
    }

    private void initTiles() {
        for(int i = 0;i<7;i++) {
            tiles.add(new Tile(tilesprites.get(i)));
        }
    }

    private void getSprites(BufferedImage image) {
        for(int i=0;i<7;i++) {
            tilesprites.add(image.getSubimage(32*i, 0, 32, 32));
        }
    }
}
