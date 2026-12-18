/*
 * Decompiled with CFR 0.152.
 */
package MainGame;

import MainGame.Game;

public class launcher {
    public static void main(String[] args) {
        try {
            Game game = new Game("Coin Tragedy", 800, 480);
            game.start();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

