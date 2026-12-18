/*
 * Decompiled with CFR 0.152.
 */
package UIManager;

import Assets.assets;
import Handler.handler;
import States.states;
import java.awt.Graphics;
import java.awt.Rectangle;

public class PauseButton {
    public Rectangle pauseBound = new Rectangle();
    handler handler;
    float x;
    float y;
    int width;
    int height;

    public PauseButton(handler handler2, float x, float y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.handler = handler2;
        this.pauseBound.x = (int)x;
        this.pauseBound.y = (int)y;
        this.pauseBound.width = width;
        this.pauseBound.height = height;
    }

    public void update() {
    }

    public void render(Graphics g) {
        if (!this.handler.getGame().getUi().clickableBound.intersects(this.pauseBound)) {
            g.drawImage(assets.ReturnButton[0], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.pauseBound)) {
            g.drawImage(assets.ReturnButton[1], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        this.change();
    }

    public void change() {
        if (this.handler.getGame().getUi().clickableBound.intersects(this.pauseBound) && this.handler.getGame().getUi().Clicked) {
            states.setstates(this.handler.getGame().getGameState());
        }
    }
}

