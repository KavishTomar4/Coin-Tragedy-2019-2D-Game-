/*
 * Decompiled with CFR 0.152.
 */
package HideableEntity;

import Assets.assets;
import Handler.handler;
import HideableEntity.hideableEntity;
import java.awt.Graphics;

public class sofa
extends hideableEntity {
    public sofa(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.sofa, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }

    public boolean isCollideable() {
        return false;
    }
}

