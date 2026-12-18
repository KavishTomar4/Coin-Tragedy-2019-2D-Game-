/*
 * Decompiled with CFR 0.152.
 */
package States;

import Assets.assets;
import Handler.handler;
import States.states;
import UIManager.MainMenuButton;
import UIManager.PauseButton;
import java.awt.Graphics;

public class PauseState
extends states {
    PauseButton pausebutton;
    MainMenuButton mainmenu;

    public PauseState(handler handler2) {
        super(handler2);
        this.pausebutton = new PauseButton(handler2, 353.0f, 180.0f, 110, 35);
        this.mainmenu = new MainMenuButton(handler2, 334.0f, 240.0f, 155, 35);
    }

    @Override
    public void update() {
        this.pausebutton.update();
        this.mainmenu.update();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.MenuScreen, 0, 0, this.handler.getGame().getWidth(), this.handler.getGame().getHeight(), null);
        g.drawImage(assets.PauseTitle, 134, 50, 530, 90, null);
        this.pausebutton.render(g);
        this.mainmenu.render(g);
    }
}

