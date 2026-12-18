/*
 * Decompiled with CFR 0.152.
 */
package Entity;

import Entity.Entity;
import Handler.handler;
import java.awt.Graphics;
import java.awt.Rectangle;

public class WinningWall
extends Entity {
    public Rectangle wallBound = new Rectangle();

    public WinningWall(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.wallBound.x = -20;
        this.wallBound.y = 430;
        this.wallBound.width = 40;
        this.wallBound.height = 600;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
    }

    public Rectangle getWallBound() {
        return new Rectangle((int)(this.x + (float)this.wallBound.x), (int)(this.y + (float)this.wallBound.y), this.wallBound.width, this.wallBound.height);
    }
}

