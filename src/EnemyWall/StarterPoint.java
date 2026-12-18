/*
 * Decompiled with CFR 0.152.
 */
package EnemyWall;

import Assets.assets;
import EnemyWall.enemywall;
import Handler.handler;
import java.awt.Graphics;

public class StarterPoint
extends enemywall {
    public StarterPoint(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.starterpointBounds.x = 10;
        this.starterpointBounds.y = 0;
        this.starterpointBounds.width = 50;
        this.starterpointBounds.height = 490;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.wall, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
    }
}

