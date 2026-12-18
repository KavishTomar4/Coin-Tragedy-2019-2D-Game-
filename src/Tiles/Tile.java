/*
 * Decompiled with CFR 0.152.
 */
package Tiles;

import Tiles.DirtTile;
import Tiles.SkyTile;
import Tiles.walkingSurface;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Tile {
    public static Tile[] tile = new Tile[256];
    public static Tile SkyTile = new SkyTile(0);
    public static Tile DirtTile = new DirtTile(1);
    public static Tile walkingSurface = new walkingSurface(2);
    BufferedImage image;
    public static final int width = 64;
    public static final int height = 64;
    int id;

    public Tile(BufferedImage image, int id) {
        this.image = image;
        this.id = id;
        Tile.tile[id] = this;
    }

    public void update() {
    }

    public void render(Graphics g, int x, int y) {
        g.drawImage(this.image, x, y, 64, 64, null);
    }

    public boolean isSolid() {
        return false;
    }
}

