/*
 * Decompiled with CFR 0.152.
 */
package EnemyWall;

import EnemyWall.enemywall;
import Handler.handler;
import java.awt.Graphics;

public class GroundFloorRecoilWall
extends enemywall {
    public GroundFloorRecoilWall(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.GroundWallBounds.x = 0;
        this.GroundWallBounds.y = 0;
        this.GroundWallBounds.width = 20;
        this.GroundWallBounds.height = 900;
        this.leftSideStopBound.x = -50;
        this.leftSideStopBound.y = -400;
        this.leftSideStopBound.width = 20;
        this.leftSideStopBound.height = 900;
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
    }
}

