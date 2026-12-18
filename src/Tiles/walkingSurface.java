/*
 * Decompiled with CFR 0.152.
 */
package Tiles;

import Assets.assets;
import Tiles.Tile;

public class walkingSurface
extends Tile {
    public walkingSurface(int id) {
        super(assets.WalkableSurface, id);
    }

    @Override
    public boolean isSolid() {
        return true;
    }
}

