/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntity;

import Assets.assets;
import CollectableEntity.collectableentity;
import Handler.handler;
import java.awt.Graphics;

public class painting2
extends collectableentity {
    public painting2(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.painting2, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

