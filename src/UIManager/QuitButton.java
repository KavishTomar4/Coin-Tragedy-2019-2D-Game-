/*
 * Decompiled with CFR 0.152.
 */
package UIManager;

import Assets.assets;
import Handler.handler;
import java.awt.Graphics;
import java.awt.Rectangle;

public class QuitButton {
    handler handler;
    float x;
    float y;
    int width;
    int height;
    public Rectangle quitBound;

    public QuitButton(handler handler2, float x, float y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.handler = handler2;
        this.quitBound = new Rectangle();
        this.quitBound.x = (int)x;
        this.quitBound.y = (int)y;
        this.quitBound.width = width;
        this.quitBound.height = height;
    }

    public void update() {
    }

    public void render(Graphics g) {
        if (!this.handler.getGame().getUi().clickableBound.intersects(this.quitBound)) {
            g.drawImage(assets.QuitButton[0], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.quitBound)) {
            g.drawImage(assets.QuitButton[1], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.quitBound) && this.handler.getGame().getUi().Clicked) {
            System.exit(0);
        }
    }
}

