/*
 * Decompiled with CFR 0.152.
 */
package UIManager;

import Assets.assets;
import Handler.handler;
import States.states;
import java.awt.Graphics;
import java.awt.Rectangle;

public class VictoryMenuButton {
    float x;
    float y;
    int width;
    int height;
    public Rectangle mainmenuBound;
    public handler handler;

    public VictoryMenuButton(handler handler2, float x, float y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.handler = handler2;
        this.mainmenuBound = new Rectangle();
        this.mainmenuBound.x = (int)x;
        this.mainmenuBound.y = (int)y;
        this.mainmenuBound.width = width;
        this.mainmenuBound.height = height;
    }

    public void update() {
    }

    public void render(Graphics g) {
        if (!this.handler.getGame().getUi().clickableBound.intersects(this.mainmenuBound)) {
            g.drawImage(assets.mainmenuButton[0], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.mainmenuBound)) {
            g.drawImage(assets.mainmenuButton[1], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.mainmenuBound) && this.handler.getGame().getUi().Clicked) {
            states.setstates(this.handler.getGame().getMenustates());
        }
    }
}

