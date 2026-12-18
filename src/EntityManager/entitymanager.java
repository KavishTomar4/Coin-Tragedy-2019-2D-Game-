/*
 * Decompiled with CFR 0.152.
 */
package EntityManager;

import Entity.Entity;
import Entity.Zuth;
import Handler.handler;
import java.awt.Graphics;
import java.util.ArrayList;

public class entitymanager {
    handler handler;
    Zuth zuth;
    private ArrayList<Entity> entities = new ArrayList();
    int i;

    public entitymanager(handler handler2) {
        this.handler = handler2;
        this.zuth = new Zuth(handler2, 10.0f, 926.0f, 100, 100);
    }

    public Zuth getZuth() {
        return this.zuth;
    }

    public void setZuth(Zuth zuth) {
        this.zuth = zuth;
    }

    public ArrayList<Entity> getEntities() {
        return this.entities;
    }

    public void setEntities(ArrayList<Entity> entities) {
        this.entities = entities;
    }

    public void update() {
        this.i = 0;
        while (this.i < this.entities.size()) {
            Entity e = this.entities.get(this.i);
            e.update();
            ++this.i;
        }
    }

    public void render(Graphics g) {
        for (Entity e : this.entities) {
            e.render(g);
        }
    }

    public void addEntity(Entity e) {
        this.entities.add(e);
    }

    public boolean isCollectable() {
        return true;
    }
}

