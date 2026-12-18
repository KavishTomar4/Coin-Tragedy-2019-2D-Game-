/*
 * Decompiled with CFR 0.152.
 */
package LoadImage;

import Entity.Entity;
import MainGame.Game;
import World.world;

public class camera {
    Game game;
    private float xOffset;
    private float yOffset;

    public camera(Game game, float xOffset, float yOffset) {
        this.game = game;
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }

    public float getyOffset() {
        return this.yOffset;
    }

    public void setyOffset(float yOffset) {
        this.yOffset = yOffset;
    }

    public void move(float xAmt, float yAmt) {
        this.xOffset += xAmt;
        this.yOffset += yAmt;
    }

    public void createOnEntity(Entity e) {
        this.xOffset = e.getX() - (float)(this.game.getWidth() / 2) + e.getWidth() / 2.0f;
        this.yOffset = e.getY() - (float)(this.game.getHeight() / 2) + (float)(e.getHeight() / 2);
    }

    public float getxOffset() {
        return this.xOffset;
    }

    public void setxOffset(float xOffset) {
        this.xOffset = xOffset;
    }

    public void checkMoves() {
        if (this.xOffset < 0.0f) {
            this.xOffset = 0.0f;
        }
        if (this.xOffset > (float)(this.game.getWidth() - world.width)) {
            this.xOffset = this.game.getWidth() - world.width;
        }
    }
}

