/*
 * Decompiled with CFR 0.152.
 */
package Animations;

import Handler.handler;
import java.awt.image.BufferedImage;

public class StaticEntityAnimation {
    BufferedImage[] image;
    int index;
    int speed;
    public boolean startAnimation;
    public boolean setFALSE;
    public static int hidingCounter = 0;
    handler handler;

    public StaticEntityAnimation(handler handler2, BufferedImage[] image) {
        this.handler = handler2;
        this.image = image;
        this.index = 0;
        this.speed = 0;
    }

    public void update() {
        if (this.handler.getWorld().getEm().getZuth().checkHideAbleBounds() && this.handler.getKeyManager().hide) {
            this.startAnimation = true;
        }
        if (this.startAnimation) {
            ++this.index;
            if (this.index == this.image.length) {
                this.index = 0;
                this.startAnimation = false;
                this.setFALSE = true;
            }
        }
        if (this.handler.getKeyManager().hide && this.setFALSE) {
            this.index = 0;
        }
        if (!this.handler.getKeyManager().hide && this.setFALSE && this.handler.getWorld().getZ().CheckChase()) {
            this.setFALSE = false;
            ++hidingCounter;
        }
    }

    public BufferedImage getImage() {
        return this.image[this.index];
    }
}

