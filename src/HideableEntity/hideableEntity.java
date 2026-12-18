/*
 * Decompiled with CFR 0.152.
 */
package HideableEntity;

import Entity.Entity;
import Handler.handler;
import java.awt.Rectangle;

public abstract class hideableEntity
extends Entity {
    public Rectangle HideAbleBounds = new Rectangle();

    public hideableEntity(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
    }

    public Rectangle getHideAbleBounds() {
        return new Rectangle((int)(this.x + (float)this.HideAbleBounds.x), (int)(this.y + (float)this.HideAbleBounds.y), this.HideAbleBounds.width, this.HideAbleBounds.height);
    }
}

