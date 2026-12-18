/*
 * Decompiled with CFR 0.152.
 */
package Tiles;

import Assets.assets;
import Tiles.Tile;

public class DirtTile
extends Tile {
    public DirtTile(int id) {
        super(assets.Dirt, id);
    }

    @Override
    public boolean isSolid() {
        return true;
    }
}

