/*
 * Decompiled with CFR 0.152.
 */
package UIManager;

import Animations.StaticEntityAnimation;
import Assets.assets;
import Handler.handler;
import States.states;
import java.awt.Graphics;
import java.awt.Rectangle;

public class MainMenuButton {
    float x;
    float y;
    int width;
    int height;
    public Rectangle mainmenuBound;
    public handler handler;

    public MainMenuButton(handler handler2, float x, float y, int width, int height) {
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
        if (this.handler.getWorld().getEm().getZuth().youloose || this.handler.getWorld().getEm().getZuth().EscapeCount) {
            this.handler.getWorld().getEm().getZuth().EscapeCount = false;
            this.changeState();
        }
    }

    public void changeState() {
        if (this.handler.getGame().getUi().clickableBound.intersects(this.mainmenuBound) && this.handler.getGame().getUi().Clicked) {
            this.handler.getWorld().getCounter().index = 0;
            if (this.handler.getWorld().getCounter().index == 0) {
                this.handler.getWorld().getCame().collectionCount = 12;
            }
            this.handler.getWorld().removeCoin();
            StaticEntityAnimation.hidingCounter = 0;
            this.handler.getWorld().Coin();
            this.handler.getWorld().getEm().getZuth().youloose = false;
            this.handler.getWorld().getEm().getZuth().x = 10.0f;
            this.handler.getWorld().getEm().getZuth().y = 926.0f;
            states.setstates(this.handler.getGame().getMenustates());
            this.handler.getWorld().getZ().x = 358.0f;
            this.handler.getWorld().getZ().y = 455.0f;
        }
    }
}

