/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;

public class stairs2ndFloor
extends rooms {
    public stairs2ndFloor(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        stairs2ndFloor.CorrectionBounds.x = 0;
        stairs2ndFloor.CorrectionBounds.y = 0;
        stairs2ndFloor.CorrectionBounds.width = 0;
        stairs2ndFloor.CorrectionBounds.height = 0;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Se_floor_stairs_area, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isSolid() {
        return true;
    }
}

