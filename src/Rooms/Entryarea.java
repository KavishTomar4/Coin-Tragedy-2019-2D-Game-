/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;

public class Entryarea
extends rooms {
    public Entryarea(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.RoomBounds.x = 0;
        this.RoomBounds.y = 0;
        this.RoomBounds.width = 450;
        this.RoomBounds.height = 220;
        this.ChaseRegulator.x = 0;
        this.ChaseRegulator.y = 0;
        this.ChaseRegulator.width = 450;
        this.ChaseRegulator.height = 220;
        Entryarea.CorrectionBounds.x = 0;
        Entryarea.CorrectionBounds.y = 0;
        Entryarea.CorrectionBounds.width = 0;
        Entryarea.CorrectionBounds.height = 0;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Entry_area, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

