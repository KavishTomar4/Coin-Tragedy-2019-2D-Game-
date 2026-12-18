/*
 * Decompiled with CFR 0.152.
 */
package KeyManager;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class keymanager
implements KeyListener {
    private boolean[] keys = new boolean[256];
    public boolean left;
    public boolean right;
    public boolean Sup;
    public boolean Sdown;
    public boolean hide;
    public boolean collect;
    public boolean pause;
    public boolean Run;

    public void update() {
        this.left = this.keys[65];
        this.right = this.keys[68];
        this.Sup = this.keys[79];
        this.Sdown = this.keys[76];
        this.collect = this.keys[82];
        this.Run = this.keys[16];
        this.pause = this.keys[27];
        this.hide = this.keys[70];
    }

    @Override
    public void keyPressed(KeyEvent e) {
        this.keys[e.getKeyCode()] = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        this.keys[e.getKeyCode()] = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}

