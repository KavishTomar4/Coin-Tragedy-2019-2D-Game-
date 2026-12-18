/*
 * Decompiled with CFR 0.152.
 */
package States;

import CollectableEntity.coin;
import CollectableEntity.coin1;
import CollectableEntity.coin2;
import CollectableEntity.coin3;
import CollectableEntity.coin4;
import CollectableEntity.coin5;
import CollectableEntity.housestructure;
import Handler.handler;
import States.states;
import World.world;
import java.awt.Graphics;

public class gamestates
extends states {
    handler hl;
    private world wl;
    housestructure hs;
    coin cn;
    coin1 cn1;
    coin2 cn2;
    coin3 cn3;
    coin4 cn4;
    coin5 cn5;

    public gamestates(handler handler2) {
        super(handler2);
        this.wl = new world(handler2, "/worldFile/WorldFile.txt");
        handler2.setWorld(this.wl);
        this.hs = new housestructure(handler2, 100.0f, 34.0f, 1500, 1000);
    }

    @Override
    public void update() {
        this.wl.update();
        this.hs.update();
    }

    @Override
    public void render(Graphics g) {
        this.wl.render(g);
        this.hs.render(g);
    }
}

