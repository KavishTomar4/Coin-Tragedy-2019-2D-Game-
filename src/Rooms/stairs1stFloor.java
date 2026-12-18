/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;

public class stairs1stFloor
extends rooms {
    public stairs1stFloor(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        stairs1stFloor.CorrectionBounds.x = 0;
        stairs1stFloor.CorrectionBounds.y = 0;
        stairs1stFloor.CorrectionBounds.width = 0;
        stairs1stFloor.CorrectionBounds.height = 0;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.stairs_area1, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

