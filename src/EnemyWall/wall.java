/*
 * Decompiled with CFR 0.152.
 */
package EnemyWall;

import EnemyWall.enemywall;
import Handler.handler;
import java.awt.Graphics;
import java.awt.Rectangle;

public class wall
extends enemywall {
    public Rectangle waller;

    public wall(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.wallBounds.x = 1387;
        this.wallBounds.y = 0;
        this.wallBounds.width = 10;
        this.wallBounds.height = 1000;
        this.waller = new Rectangle();
        this.waller.x = 1460;
        this.waller.y = 0;
        this.waller.width = 10;
        this.waller.height = 1000;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
    }
}

