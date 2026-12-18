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

public class RetryButton {
    handler handler;
    float x;
    float y;
    int width;
    int height;
    public Rectangle retryBound;

    public RetryButton(handler handler2, float x, float y, int width, int height) {
        this.handler = handler2;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.retryBound = new Rectangle();
        this.retryBound.x = (int)x;
        this.retryBound.y = (int)y;
        this.retryBound.width = width;
        this.retryBound.height = height;
    }

    public void update() {
    }

    public void render(Graphics g) {
        if (!this.handler.getGame().getUi().clickableBound.intersects(this.retryBound)) {
            g.drawImage(assets.retryButton[0], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.retryBound)) {
            g.drawImage(assets.retryButton[1], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        this.changeState();
    }

    public void changeState() {
        if (this.handler.getGame().getUi().clickableBound.intersects(this.retryBound) && this.handler.getGame().getUi().Clicked) {
            this.handler.getWorld().getCounter().index = 0;
            if (this.handler.getWorld().getCounter().index == 0) {
                this.handler.getWorld().getCame().collectionCount = 12;
            }
            StaticEntityAnimation.hidingCounter = 0;
            this.handler.getWorld().removeCoin();
            this.handler.getWorld().Coin();
            this.handler.getWorld().getEm().getZuth().youloose = false;
            this.handler.getWorld().getEm().getZuth().LosingClip.setFramePosition(0);
            this.handler.getWorld().getEm().getZuth().x = 10.0f;
            this.handler.getWorld().getEm().getZuth().y = 926.0f;
            states.setstates(this.handler.getGame().getGameState());
            this.handler.getWorld().getZ().x = 358.0f;
            this.handler.getWorld().getZ().y = 455.0f;
        }
    }
}

