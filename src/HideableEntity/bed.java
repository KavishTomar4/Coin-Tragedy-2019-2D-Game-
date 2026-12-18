/*
 * Decompiled with CFR 0.152.
 */
package HideableEntity;

import Assets.assets;
import Handler.handler;
import HideableEntity.hideableEntity;
import java.awt.Graphics;

public class bed
extends hideableEntity {
    public bed(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.HideAbleBounds.x = 31;
        this.HideAbleBounds.y = 29;
        this.HideAbleBounds.width = 100;
        this.HideAbleBounds.height = 100;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.bed, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }
}

