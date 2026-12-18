/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Assets.assets;
import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;

public class firstfloor2windowroom
extends rooms {
    public firstfloor2windowroom(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.RoomBounds.x = 0;
        this.RoomBounds.y = 0;
        this.RoomBounds.width = 530;
        this.RoomBounds.height = 250;
        this.ChaseRegulator.x = 0;
        this.ChaseRegulator.y = 0;
        this.ChaseRegulator.width = 530;
        this.ChaseRegulator.height = 250;
        firstfloor2windowroom.CorrectionBounds.x = 0;
        firstfloor2windowroom.CorrectionBounds.y = 0;
        firstfloor2windowroom.CorrectionBounds.width = 0;
        firstfloor2windowroom.CorrectionBounds.height = 0;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Fnd_2windowroom, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

