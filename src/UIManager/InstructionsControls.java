/*
 * Decompiled with CFR 0.152.
 */
package UIManager;

import Assets.assets;
import Handler.handler;
import States.states;
import java.awt.Graphics;
import java.awt.Rectangle;

public class InstructionsControls {
    handler handler;
    float x;
    float y;
    int width;
    int height;
    public Rectangle InstructionBound;

    public InstructionsControls(handler handler2, float x, float y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.handler = handler2;
        this.InstructionBound = new Rectangle();
        this.InstructionBound.x = (int)x;
        this.InstructionBound.y = (int)y;
        this.InstructionBound.width = width;
        this.InstructionBound.height = height;
    }

    public void update() {
    }

    public void render(Graphics g) {
        if (!this.handler.getGame().getUi().clickableBound.intersects(this.InstructionBound)) {
            g.drawImage(assets.InstructionsControls[0], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.InstructionBound)) {
            g.drawImage(assets.InstructionsControls[1], (int)this.x, (int)this.y, this.width, this.height, null);
        }
        if (this.handler.getGame().getUi().clickableBound.intersects(this.InstructionBound) && this.handler.getGame().getUi().Clicked) {
            states.setstates(this.handler.getGame().Instructions);
        }
    }
}

