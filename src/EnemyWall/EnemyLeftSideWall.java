/*
 * Decompiled with CFR 0.152.
 */
package EnemyWall;

import EnemyWall.enemywall;
import Handler.handler;
import java.awt.Graphics;

public class EnemyLeftSideWall
extends enemywall {
    public EnemyLeftSideWall(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.LeftSideBounds.x = 10;
        this.LeftSideBounds.y = 0;
        this.LeftSideBounds.width = 50;
        this.LeftSideBounds.height = 490;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
    }
}

