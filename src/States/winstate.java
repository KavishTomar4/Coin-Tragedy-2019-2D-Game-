/*
 * Decompiled with CFR 0.152.
 */
package States;

import Assets.assets;
import Handler.handler;
import States.states;
import UIManager.VictoryMenuButton;
import java.awt.Graphics;

public class winstate
extends states {
    VictoryMenuButton mainmenuButton;

    public winstate(handler handler2) {
        super(handler2);
        this.mainmenuButton = new VictoryMenuButton(handler2, 322.0f, 250.0f, 155, 30);
    }

    @Override
    public void update() {
        this.handler.getGame().getUi().update();
        this.mainmenuButton.update();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.MenuScreen, 0, 0, this.handler.getGame().getWidth(), this.handler.getGame().getHeight(), null);
        g.drawImage(assets.VictorySign, 130, 50, 530, 90, null);
        this.mainmenuButton.render(g);
    }
}

