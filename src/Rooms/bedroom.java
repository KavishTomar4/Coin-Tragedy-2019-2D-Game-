/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Color;
import java.awt.Graphics;

public class bedroom
extends rooms {
    public bedroom(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.RoomBounds.x = 0;
        this.RoomBounds.y = 0;
        this.RoomBounds.width = 320;
        this.RoomBounds.height = 250;
        this.ChaseRegulator.x = 0;
        this.ChaseRegulator.y = 0;
        this.ChaseRegulator.width = 320;
        this.ChaseRegulator.height = 250;
        bedroom.CorrectionBounds.x = 0;
        bedroom.CorrectionBounds.y = 0;
        bedroom.CorrectionBounds.width = 320;
        bedroom.CorrectionBounds.height = 250;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.bedroom, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
        g.setColor(Color.CYAN);
        g.fillRect((int)(this.x + (float)bedroom.CorrectionBounds.x - this.handler.getCamera().getxOffset()), (int)(this.y + (float)bedroom.CorrectionBounds.y - this.handler.getCamera().getyOffset()), bedroom.CorrectionBounds.width, bedroom.CorrectionBounds.height);
    }

    public boolean isCollideable() {
        return false;
    }
}

