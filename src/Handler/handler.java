/*
 * Decompiled with CFR 0.152.
 */
package Handler;

import KeyManager.keymanager;
import LoadImage.camera;
import MainGame.Game;
import World.world;

public class handler {
    public Game game;
    private world world;

    public handler(Game game) {
        this.game = game;
    }

    public int getWidth() {
        return this.game.getWidth();
    }

    public Game getGame() {
        return this.game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public int getHeight() {
        return this.game.getHeight();
    }

    public keymanager getKeyManager() {
        return this.game.getKeyManager();
    }

    public camera getCamera() {
        return this.game.getCamera();
    }

    public world getWorld() {
        return this.world;
    }

    public void setWorld(world world2) {
        this.world = world2;
    }
}

