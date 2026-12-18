/*
 * Decompiled with CFR 0.152.
 */
package EnemyWall;

import Entity.Entity;
import Handler.handler;
import java.awt.Rectangle;

public abstract class enemywall
extends Entity {
    public Rectangle wallBounds = new Rectangle();
    Rectangle LeftSideBounds = new Rectangle();
    Rectangle GroundWallBounds = new Rectangle();
    Rectangle starterpointBounds = new Rectangle();
    public Rectangle leftSideStopBound = new Rectangle();

    public enemywall(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
    }

    public Rectangle getWallBounds(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.wallBounds.x + xOffset), (int)(this.y + (float)this.wallBounds.y + yOffset), this.wallBounds.width, this.wallBounds.height);
    }

    public Rectangle getLeftSideBounds(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.LeftSideBounds.x + xOffset), (int)(this.y + (float)this.LeftSideBounds.y + yOffset), this.LeftSideBounds.width, this.LeftSideBounds.height);
    }

    public Rectangle getGroundWallBounds(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.GroundWallBounds.x + xOffset), (int)(this.y + (float)this.GroundWallBounds.y + yOffset), this.GroundWallBounds.width, this.GroundWallBounds.height);
    }

    public Rectangle getStarterBound(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.starterpointBounds.x + xOffset), (int)(this.y + (float)this.starterpointBounds.y + yOffset), this.starterpointBounds.width, this.starterpointBounds.height);
    }

    public Rectangle leftSideStopBound(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.leftSideStopBound.x + xOffset), (int)(this.y + (float)this.leftSideStopBound.y + yOffset), this.leftSideStopBound.width, this.leftSideStopBound.height);
    }
}

