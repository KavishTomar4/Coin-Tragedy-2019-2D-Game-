/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntityManager;

import CollectableEntity.coin;
import CollectableEntity.collectableentity;
import Handler.handler;
import java.awt.Graphics;
import java.util.ArrayList;

public class collectableentitymanager {
    handler handler;
    int i;
    public boolean isActive = true;
    collectableentity ce;
    coin c;
    public boolean Collected;
    public int collectionCount = 12;
    ArrayList<collectableentity> collectentity = new ArrayList();

    public int getCollectionCount() {
        return this.collectionCount;
    }

    public void setCollectionCount(int collectionCount) {
        this.collectionCount = collectionCount;
    }

    public collectableentitymanager(handler handler2) {
        this.handler = handler2;
    }

    public void update() {
        if (this.handler.getWorld().getCounter().index == 0) {
            this.collectionCount = 12;
        }
        this.i = 0;
        while (this.i < this.collectentity.size()) {
            collectableentity ce = this.collectentity.get(this.i);
            ce.update();
            ++this.i;
        }
    }

    public void render(Graphics g) {
        this.i = 0;
        while (this.i < this.collectentity.size()) {
            collectableentity ce = this.collectentity.get(this.i);
            if (this.CounterRegulator()) {
                this.removeCollectableentity(ce);
                this.Collected = true;
                --this.collectionCount;
            }
            ce.render(g);
            ++this.i;
        }
    }

    public boolean CounterRegulator() {
        return this.handler.getWorld().getEm().getZuth().checkSbounds(0.0f, 0.0f);
    }

    public void addCollectableentity(collectableentity ce) {
        this.collectentity.add(ce);
    }

    public void removeCollectableentity(collectableentity ce) {
        this.collectentity.remove(ce);
    }

    public ArrayList<collectableentity> getCollectentity() {
        return this.collectentity;
    }

    public void setCollectentity(ArrayList<collectableentity> collectentity) {
        this.collectentity = collectentity;
    }
}

