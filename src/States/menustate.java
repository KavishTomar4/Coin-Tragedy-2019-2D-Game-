/*
 * Decompiled with CFR 0.152.
 */
package States;

import Assets.assets;
import Handler.handler;
import States.states;
import UIManager.InstructionsControls;
import UIManager.QuitButton;
import UIManager.StartButton;
import java.awt.Graphics;

public class menustate
extends states {
    StartButton startbutton;
    QuitButton quitbutton;
    InstructionsControls InstructionButton;

    public menustate(handler handler2) {
        super(handler2);
        this.startbutton = new StartButton(handler2, 328.0f, 180.0f, 110, 35);
        this.quitbutton = new QuitButton(handler2, 331.0f, 320.0f, 110, 35);
        this.InstructionButton = new InstructionsControls(handler2, 220.0f, 250.0f, 350, 40);
    }

    @Override
    public void update() {
        this.startbutton.update();
        this.quitbutton.update();
        this.InstructionButton.update();
    }

    @Override
    public void render(Graphics g) {
        g.drawImage(assets.MenuScreen, 0, 0, this.handler.getGame().getWidth(), this.handler.getGame().getHeight(), null);
        g.drawImage(assets.GameTitle, 132, 50, 530, 90, null);
        g.drawImage(assets.credit, 560, 440, 230, 30, null);
        this.startbutton.render(g);
        this.quitbutton.render(g);
        this.InstructionButton.render(g);
    }
}

