/*
 * Decompiled with CFR 0.152.
 */
package HideableEntityManager;

import Handler.handler;
import HideableEntity.hideableEntity;
import java.awt.Graphics;
import java.util.ArrayList;

public class hideableentitymanager {
    handler handler;
    ArrayList<hideableEntity> hideEntity;
    int i;

    public hideableentitymanager(handler handler2) {
        this.handler = handler2;
        this.hideEntity = new ArrayList();
    }

    public void update() {
        this.i = 0;
        while (this.i < this.hideEntity.size()) {
            hideableEntity he = this.hideEntity.get(this.i);
            he.update();
            ++this.i;
        }
    }

    public void render(Graphics g) {
        this.i = 0;
        while (this.i < this.hideEntity.size()) {
            hideableEntity he = this.hideEntity.get(this.i);
            he.render(g);
            ++this.i;
        }
    }

    public ArrayList<hideableEntity> getHideEntity() {
        return this.hideEntity;
    }

    public void setHideEntity(ArrayList<hideableEntity> hideEntity) {
        this.hideEntity = hideEntity;
    }

    public void addHideableEntity(hideableEntity he) {
        this.hideEntity.add(he);
    }
}

