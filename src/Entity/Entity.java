/*
 * Decompiled with CFR 0.152.
 */
package Entity;

import EnemyZakiti.Zakiti;
import Handler.handler;
import HideableEntity.hideableEntity;
import MainGame.Game;
import World.world;
import java.awt.Graphics;
import java.awt.Rectangle;

public abstract class Entity {
    protected int width;
    protected int height;
    public float x;
    public float y;
    protected Game game;
    String path;
    world world;
    protected handler handler;
    public Rectangle bounds;
    public Rectangle Sbounds;

    public Entity(handler handler2, float x, float y, int width, int height) {
        this.handler = handler2;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.path = new String();
        this.bounds = new Rectangle(0, 0, width, height);
        this.Sbounds = new Rectangle(0, 0, width, height);
    }

    public abstract void update();

    public abstract void render(Graphics var1);

    public boolean checkCollision(float xOffset, float yOffset) {
        for (Entity e : this.handler.getWorld().getEm().getEntities()) {
            if (e.equals(this) || !e.getBounds(0.0f, 0.0f).intersects(this.getBounds(xOffset, yOffset))) continue;
            return true;
        }
        return false;
    }

    public boolean checkHideAbleBounds() {
        for (hideableEntity he : this.handler.getWorld().getHem().getHideEntity()) {
            if (!this.getSbounds(0.0f, 0.0f).intersects(he.getHideAbleBounds())) continue;
            this.handler.getWorld().getZ();
            if (Zakiti.grabbed) continue;
            return true;
        }
        return false;
    }

    public Rectangle getSbounds(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.Sbounds.x + xOffset), (int)(this.y + (float)this.Sbounds.y + xOffset), this.Sbounds.width, this.Sbounds.height);
    }

    public Rectangle getBounds(float xOffset, float yOffset) {
        return new Rectangle((int)(this.x + (float)this.bounds.x + xOffset), (int)(this.y + (float)this.bounds.y + xOffset), this.bounds.width, this.bounds.height);
    }

    public boolean isMolid() {
        return false;
    }

    public float getWidth() {
        return this.width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public float getX() {
        return this.x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return this.y;
    }

    public void setY(int y) {
        this.y = y;
    }
}

