/*
 * Decompiled with CFR 0.152.
 */
package Stairs;

import Assets.assets;
import Entity.Entity;
import Handler.handler;
import java.awt.Graphics;
import java.awt.Rectangle;

public class stairs
extends Entity {
    public Rectangle upperstairbounds = new Rectangle();
    public Rectangle LowerStairBounds = new Rectangle();
    public Rectangle stopBound = new Rectangle();

    public stairs(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.upperstairbounds.x = 0;
        this.upperstairbounds.y = 95;
        this.upperstairbounds.width = 233;
        this.upperstairbounds.height = 110;
        this.LowerStairBounds.x = 17;
        this.LowerStairBounds.y = 216;
        this.LowerStairBounds.width = 225;
        this.LowerStairBounds.height = 117;
        this.stopBound.x = 170;
        this.stopBound.y = 211;
        this.stopBound.width = 29;
        this.stopBound.height = 20;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Stairs, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public Rectangle getUpperStairBounds() {
        return new Rectangle((int)(this.x + (float)this.upperstairbounds.x), (int)(this.y + (float)this.upperstairbounds.y), this.upperstairbounds.width, this.upperstairbounds.height);
    }

    public Rectangle getLowerStairBounds() {
        return new Rectangle((int)(this.x + (float)this.LowerStairBounds.x), (int)(this.y + (float)this.LowerStairBounds.y), this.LowerStairBounds.width, this.LowerStairBounds.height);
    }

    public Rectangle getStopBound() {
        return new Rectangle((int)(this.x + (float)this.stopBound.x), (int)(this.y + (float)this.stopBound.y), this.stopBound.width, this.stopBound.height);
    }
}

