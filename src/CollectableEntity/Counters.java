/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntity;

import Handler.handler;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class Counters {
    handler handler;
    BufferedImage[] CounterNum;
    public int index = 0;
    public int count;
    public boolean checkCount = false;
    public boolean OnSort2 = false;
    public boolean Escape = false;

    public Counters(handler handler2, BufferedImage[] CounterNum) {
        this.handler = handler2;
        this.CounterNum = CounterNum;
    }

    public void update() {
        if (this.handler.getWorld().getCame().CounterRegulator()) {
            ++this.index;
            if (this.index == this.CounterNum.length - 1) {
                this.index += 0;
                this.Escape = true;
            }
        }
    }

    public void render(Graphics g) {
    }

    public BufferedImage getCounter() {
        return this.CounterNum[this.index];
    }
}

