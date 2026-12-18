/*
 * Decompiled with CFR 0.152.
 */
package States;

import Assets.assets;
import Handler.handler;
import States.states;
import UIManager.MainMenuButton;
import UIManager.RetryButton;
import java.awt.Graphics;

public class losestate
extends states {
    RetryButton retrybutton;
    MainMenuButton menuButton;

    public losestate(handler handler2) {
        super(handler2);
        this.retrybutton = new RetryButton(handler2, 322.0f, 180.0f, 170, 49);
        this.menuButton = new MainMenuButton(handler2, 300.0f, 280.0f, 220, 49);
    }

    @Override
    public void update() {
        this.retrybutton.update();
        this.menuButton.update();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.MenuScreen, 0, 0, this.handler.getGame().getWidth(), this.handler.getGame().getHeight(), null);
        g.drawImage(assets.LoseSign, 142, 50, 530, 90, null);
        this.retrybutton.render(g);
        this.menuButton.render(g);
    }
}

