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

public class StartButton {
    float x;
    float y;
    int width;
    int height;
    public Rectangle StartBound;
    public boolean ZakitiPos;
    handler handler;

    public StartButton(handler handler2, float x, float y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.StartBound = new Rectangle();
        this.handler = handler2;
        this.StartBound.x = (int)x;
        this.StartBound.y = (int)y;
        this.StartBound.width = width;
        this.StartBound.height = height;
    }

    public void update() {
    }

    public void render(Graphics g) {
        if (!this.handler.getGame().getUi().clickableBound.intersects(this.StartBound)) {
            g.drawImage(assets.startButton[0], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.StartBound)) {
            g.drawImage(assets.startButton[1], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        this.changeState();
    }

    public void changeState() {
        if (this.handler.getGame().getUi().clickableBound.intersects(this.StartBound) && this.handler.getGame().getUi().Clicked) {
            this.handler.getWorld().getCounter().index = 0;
            if (this.handler.getWorld().getCounter().index == 0) {
                this.handler.getWorld().getCame().collectionCount = 12;
            }
            this.handler.getWorld().removeCoin();
            StaticEntityAnimation.hidingCounter = 0;
            this.handler.getWorld().getEm().getZuth().WinningClip.setFramePosition(0);
            this.handler.getWorld().Coin();
            this.handler.getWorld().getEm().getZuth().x = 10.0f;
            this.handler.getWorld().getEm().getZuth().y = 926.0f;
            states.setstates(this.handler.getGame().getGameState());
            this.handler.getWorld().getZ().x = 358.0f;
            this.handler.getWorld().getZ().y = 455.0f;
        }
    }
}

