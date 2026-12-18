/*
 * Decompiled with CFR 0.152.
 */
package HideableEntity;

import Animations.StaticEntityAnimation;
import Assets.assets;
import Handler.handler;
import HideableEntity.hideableEntity;
import java.awt.Graphics;

public class BigCupboard
extends hideableEntity {
    StaticEntityAnimation bigcupboard;

    public BigCupboard(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.bigcupboard = new StaticEntityAnimation(handler2, assets.BigCupboard);
        this.HideAbleBounds.x = 30;
        this.HideAbleBounds.y = 80;
        this.HideAbleBounds.width = 120;
        this.HideAbleBounds.height = 138;
    }

    @Override
    public void update() {
        this.bigcupboard.update();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(this.bigcupboard.getImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }
}

