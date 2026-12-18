/*
 * Decompiled with CFR 0.152.
 */
package Entity;

import Entity.Entity;
import Handler.handler;
import MainGame.Game;

public abstract class Creature
extends Entity {
    Game game;
    public float XMove;
    protected float YMove;
    public static float speed = 3.5f;

    public Creature(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.game = this.game;
        this.XMove = 0.0f;
    }

    public void move() {
        this.x += this.XMove;
    }
}

