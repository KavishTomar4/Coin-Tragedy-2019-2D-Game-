/*
 * Decompiled with CFR 0.152.
 */
package EnemyZakiti;

import Entity.Entity;
import Handler.handler;
import Rooms.rooms;
import java.awt.Rectangle;

public abstract class enemyZakiti
extends Entity {
    public Rectangle EnemyBounds = new Rectangle();
    public Rectangle ForLowerStairBounds = new Rectangle();
    public Rectangle EnemyChase = new Rectangle();
    public Rectangle EnemyStops = new Rectangle();
    public Rectangle EnemyStopsLeft = new Rectangle();

    public enemyZakiti(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
    }

    public boolean checkroomsCollision(float xOffset, float yOffset) {
        for (rooms rms : this.handler.getWorld().getRoomsmanager().getCreateroom()) {
            if (rms.equals(this) || !rms.getRoomBounds(0.0f, 0.0f).intersects(this.getEnemyBounds(xOffset, yOffset))) continue;
            return true;
        }
        return false;
    }

    public boolean checkWallCollision(float xOffset, float yOffset) {
        return this.handler.getWorld().getWall().getWallBounds(0.0f, 0.0f).intersects(this.getEnemyBounds(xOffset, yOffset));
    }

    public boolean checkLeftSideWallCollision(float xOffset, float yOffset) {
        return this.handler.getWorld().getElsw().getLeftSideBounds(0.0f, 0.0f).intersects(this.getEnemyBounds(xOffset, yOffset));
    }

    public boolean checkUpperStairCollision(float xOffset, float yOffset) {
        if (this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getEnemyBounds(xOffset, yOffset))) {
            return true;
        }
        if (this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getEnemyBounds(xOffset, yOffset))) {
            return true;
        }
        if (this.checkroomsCollision(0.0f, 0.0f)) {
            return false;
        }
        return false;
    }

    public boolean checkLowerStairCollision(float xOffset, float yOffset) {
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getEnemyBounds(xOffset, yOffset))) {
            return true;
        }
        if (this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getEnemyBounds(xOffset, yOffset))) {
            return true;
        }
        if (this.checkroomsCollision(0.0f, 0.0f)) {
            return false;
        }
        return false;
    }

    public boolean checkGroundFloorReCollision(float xOffset, float yOffset) {
        return this.handler.getWorld().getGfrcw().getGroundWallBounds(0.0f, 0.0f).intersects(this.getEnemyBounds(xOffset, yOffset));
    }

    public boolean starterpointCollision(float xOffset, float yOffset) {
        return this.getEnemyBounds(0.0f, 0.0f).intersects(this.handler.getWorld().getSt().getStarterBound(xOffset, yOffset));
    }

    public boolean CheckChase() {
        return this.handler.getWorld().getEm().getZuth().getBounds(0.0f, 0.0f).intersects(this.getChaseBounds());
    }

    public boolean getChaseRegulator() {
        for (rooms rms : this.handler.getWorld().getRoomsmanager().getCreateroom()) {
            if (!this.getEnemyBounds(0.0f, 0.0f).intersects(rms.getRegulator())) continue;
            return true;
        }
        return false;
    }

    public Rectangle getEnemyBounds(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.EnemyBounds.x + xOffset), (int)(this.y + (float)this.EnemyBounds.y + yOffset), this.EnemyBounds.width, this.EnemyBounds.height);
    }

    public Rectangle getChaseBounds() {
        return new Rectangle((int)(this.x + (float)this.EnemyChase.x), (int)(this.y + (float)this.EnemyChase.y), this.EnemyChase.width, this.EnemyChase.height);
    }

    public Rectangle getEnemyGrabbed() {
        return new Rectangle((int)(this.x + (float)this.EnemyStops.x), (int)(this.y + (float)this.EnemyStops.y), this.EnemyStops.width, this.EnemyStops.height);
    }

    public Rectangle getEnemyGrabbedLeft() {
        return new Rectangle((int)(this.x + (float)this.EnemyStopsLeft.x), (int)(this.y + (float)this.EnemyStopsLeft.y), this.EnemyStopsLeft.width, this.EnemyStopsLeft.height);
    }
}

