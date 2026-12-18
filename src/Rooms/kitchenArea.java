/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;

public class kitchenArea
extends rooms {
    public kitchenArea(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.RoomBounds.x = 0;
        this.RoomBounds.y = 0;
        this.RoomBounds.width = 522;
        this.RoomBounds.height = 220;
        this.ChaseRegulator.x = 0;
        this.ChaseRegulator.y = 0;
        this.ChaseRegulator.width = 519;
        this.ChaseRegulator.height = 220;
        kitchenArea.CorrectionBounds.x = 0;
        kitchenArea.CorrectionBounds.y = 0;
        kitchenArea.CorrectionBounds.width = 0;
        kitchenArea.CorrectionBounds.height = 0;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Kitchen_area, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }
}

