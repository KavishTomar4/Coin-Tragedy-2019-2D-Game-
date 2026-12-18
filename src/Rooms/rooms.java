/*
 * Decompiled with CFR 0.152.
 */
package Rooms;

import Entity.Entity;
import Handler.handler;
import java.awt.Rectangle;

public abstract class rooms
extends Entity {
    public Rectangle RoomBounds = new Rectangle();
    public Rectangle ChaseRegulator = new Rectangle();
    public static Rectangle CorrectionBounds;

    public rooms(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        CorrectionBounds = new Rectangle();
    }

    public Rectangle getRoomBounds(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.RoomBounds.x + xOffset), (int)(this.y + (float)this.RoomBounds.y + yOffset), this.RoomBounds.width, this.RoomBounds.height);
    }

    public Rectangle getRegulator() {
        return new Rectangle((int)(this.x + (float)this.ChaseRegulator.x), (int)(this.y + (float)this.ChaseRegulator.y), this.ChaseRegulator.width, this.ChaseRegulator.height);
    }

    public Rectangle getCorrectionBounds() {
        return new Rectangle((int)(this.x + (float)rooms.CorrectionBounds.x), (int)(this.y + (float)rooms.CorrectionBounds.y), rooms.CorrectionBounds.width, rooms.CorrectionBounds.height);
    }
}

