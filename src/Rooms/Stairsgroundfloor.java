/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;

public class Stairsgroundfloor
extends rooms {
    public Stairsgroundfloor(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        Stairsgroundfloor.CorrectionBounds.x = 0;
        Stairsgroundfloor.CorrectionBounds.y = 0;
        Stairsgroundfloor.CorrectionBounds.width = 0;
        Stairsgroundfloor.CorrectionBounds.height = 0;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Stairs_area, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

