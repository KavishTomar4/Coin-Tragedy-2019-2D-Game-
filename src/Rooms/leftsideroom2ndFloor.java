/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;

public class leftsideroom2ndFloor
extends rooms {
    public leftsideroom2ndFloor(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.RoomBounds.x = 0;
        this.RoomBounds.y = 0;
        this.RoomBounds.width = 290;
        this.RoomBounds.height = 250;
        this.ChaseRegulator.x = 0;
        this.ChaseRegulator.y = 0;
        this.ChaseRegulator.width = 290;
        this.ChaseRegulator.height = 250;
        leftsideroom2ndFloor.CorrectionBounds.x = 0;
        leftsideroom2ndFloor.CorrectionBounds.y = 0;
        leftsideroom2ndFloor.CorrectionBounds.width = 0;
        leftsideroom2ndFloor.CorrectionBounds.height = 0;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Se_floor_leftsideroom, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

