/*
 * Decompiled with CFR 0.152.
 */
package Animations;

import java.awt.image.BufferedImage;

public class animation {
    BufferedImage[] image;
    public int speed;
    public int index;
    long timer = 0L;
    long lastTime;

    public animation(BufferedImage[] image, int speed) {
        this.image = image;
        this.speed = speed;
        this.index = 0;
        this.timer = 0L;
        this.lastTime = System.currentTimeMillis();
    }

    public void update() {
        this.timer = this.timer + System.currentTimeMillis() - this.lastTime;
        this.lastTime = System.currentTimeMillis();
        if (this.timer > (long)this.speed) {
            ++this.index;
            this.timer = 0L;
        }
        if (this.index >= this.image.length) {
            this.index = 0;
        }
    }

    public BufferedImage addImage() {
        return this.image[this.index];
    }
}

