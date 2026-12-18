/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntity;

import Assets.assets;
import CollectableEntity.collectableentity;
import Handler.handler;
import java.awt.Graphics;

public class Refrigirator
extends collectableentity {
    public Refrigirator(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.Refrigirator, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

