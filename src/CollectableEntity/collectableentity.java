/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntity;

import Entity.Entity;
import Handler.handler;
import java.awt.Rectangle;

public abstract class collectableentity
extends Entity {
    public Rectangle CoinBound = new Rectangle();
    public Rectangle CoinBound1 = new Rectangle();
    public Rectangle CoinBound2 = new Rectangle();
    public Rectangle CoinBound3 = new Rectangle();
    public Rectangle CoinBound4 = new Rectangle();
    public Rectangle CoinBound5 = new Rectangle();
    public Rectangle CoinBound6 = new Rectangle();
    public Rectangle CoinBound7 = new Rectangle();
    public Rectangle CoinBound8 = new Rectangle();
    public Rectangle CoinBound9 = new Rectangle();
    public Rectangle CoinBound10 = new Rectangle();
    public Rectangle CoinBound11 = new Rectangle();

    public collectableentity(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
    }

    public Rectangle getCoinBound(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound.x + xOffset), (int)(this.y + (float)this.CoinBound.y + xOffset), this.CoinBound.width, this.CoinBound.height);
    }

    public Rectangle getCoinBound1(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound1.x + xOffset), (int)(this.y + (float)this.CoinBound1.y + xOffset), this.CoinBound1.width, this.CoinBound1.height);
    }

    public Rectangle getCoinBound2(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound2.x + xOffset), (int)(this.y + (float)this.CoinBound2.x + xOffset), this.CoinBound2.width, this.CoinBound2.height);
    }

    public Rectangle getCoinBound3(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound3.x + xOffset), (int)(this.y + (float)this.CoinBound3.y + xOffset), this.CoinBound3.width, this.CoinBound3.height);
    }

    public Rectangle getCoinBound4(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound4.x + xOffset), (int)(this.y + (float)this.CoinBound4.y + xOffset), this.CoinBound4.width, this.CoinBound4.height);
    }

    public Rectangle getCoinBound5(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound5.x + xOffset), (int)(this.y + (float)this.CoinBound5.y + xOffset), this.CoinBound5.width, this.CoinBound5.height);
    }

    public Rectangle getCoinBound6(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound6.x + xOffset), (int)(this.y + (float)this.CoinBound6.y + xOffset), this.CoinBound6.width, this.CoinBound6.height);
    }

    public Rectangle getCoinBound7(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound7.x + xOffset), (int)(this.y + (float)this.CoinBound7.y + xOffset), this.CoinBound7.width, this.CoinBound7.height);
    }

    public Rectangle getCoinBound8(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound8.x + xOffset), (int)(this.y + (float)this.CoinBound8.y + xOffset), this.CoinBound8.width, this.CoinBound8.height);
    }

    public Rectangle getCoinBound9(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound9.x + xOffset), (int)(this.y + (float)this.CoinBound9.y + xOffset), this.CoinBound9.width, this.CoinBound9.height);
    }

    public Rectangle getCoinBound10(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound10.x + xOffset), (int)(this.y + (float)this.CoinBound10.y + xOffset), this.CoinBound10.width, this.CoinBound10.height);
    }

    public Rectangle getCoinBound11(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.CoinBound11.x + xOffset), (int)(this.y + (float)this.CoinBound11.y + xOffset), this.CoinBound11.width, this.CoinBound11.height);
    }
}

