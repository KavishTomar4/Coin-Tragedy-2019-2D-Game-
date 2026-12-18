/*
 * Decompiled with CFR 0.152.
 */
package States;

import Assets.assets;
import Handler.handler;
import States.states;
import UIManager.VictoryMenuButton;
import java.awt.Graphics;

public class Instructionstate
extends states {
    VictoryMenuButton menuButton;

    public Instructionstate(handler handler2) {
        super(handler2);
        this.menuButton = new VictoryMenuButton(handler2, 5.0f, 5.0f, 120, 30);
    }

    @Override
    public void update() {
        this.menuButton.update();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.InstructionPage, 0, 0, this.handler.getGame().getWidth(), this.handler.getGame().getHeight(), null);
        this.menuButton.render(g);
    }
}

