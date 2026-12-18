/*
 * Decompiled with CFR 0.152.
 */
package HideableEntity;

import Animations.StaticEntityAnimation;
import Assets.assets;
import Handler.handler;
import HideableEntity.hideableEntity;
import java.awt.Graphics;

public class Smallcupboard
extends hideableEntity {
    StaticEntityAnimation smallcupboard;

    public Smallcupboard(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.smallcupboard = new StaticEntityAnimation(handler2, assets.smallCupboard);
        this.HideAbleBounds.x = 25;
        this.HideAbleBounds.y = 90;
        this.HideAbleBounds.width = 120;
        this.HideAbleBounds.height = 35;
    }

    @Override
    public void update() {
        this.smallcupboard.update();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(this.smallcupboard.getImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }
}

