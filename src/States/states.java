/*
 * Decompiled with CFR 0.152.
 */
package States;

import Handler.handler;
import MainGame.Game;
import java.awt.Graphics;

public abstract class states {
    handler handler;
    int count = 0;
    public static states currentstate = null;
    Game game;

    public states(handler handler2) {
        this.handler = handler2;
    }

    public static states setstates(states state) {
        currentstate = state;
        return currentstate;
    }

    public static states getStates() {
        return currentstate;
    }

    public abstract void update();

    public abstract void render(Graphics var1);
}

