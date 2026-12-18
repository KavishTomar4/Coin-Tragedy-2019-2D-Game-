/*
 * Decompiled with CFR 0.152.
 */
package StaticEntity;

import Entity.Entity;
import Handler.handler;
import java.awt.Rectangle;

public abstract class staticentity
extends Entity {
    protected handler handler;

    public staticentity(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.handler = handler2;
    }

    public Rectangle getSBounds() {
        return this.bounds;
    }

    public boolean isCollideable() {
        return false;
    }
}

