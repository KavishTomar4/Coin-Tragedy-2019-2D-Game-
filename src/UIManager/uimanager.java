/*
 * Decompiled with CFR 0.152.
 */
package UIManager;

import Handler.handler;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class uimanager
implements MouseListener,
MouseMotionListener {
    public Rectangle clickableBound;
    handler handler;
    public boolean Clicked;
    float x;
    float y;
    AudioInputStream ClickSound;
    Clip ClickClip;

    public uimanager(handler handler2) {
        this.handler = handler2;
        try {
            URL click = this.getClass().getResource("/Audio/menu_click.wav");
            this.ClickSound = AudioSystem.getAudioInputStream(click);
            this.ClickClip = AudioSystem.getClip();
            this.ClickClip.open(this.ClickSound);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.clickableBound = new Rectangle();
    }

    public void update() {
    }

    @Override
    public void mouseClicked(MouseEvent m) {
    }

    @Override
    public void mousePressed(MouseEvent m) {
        this.Clicked = true;
        if (this.Clicked) {
            this.ClickClip.start();
        }
    }

    @Override
    public void mouseEntered(MouseEvent m) {
    }

    @Override
    public void mouseExited(MouseEvent m) {
    }

    @Override
    public void mouseReleased(MouseEvent m) {
        this.Clicked = false;
        this.ClickClip.setFramePosition(0);
    }

    @Override
    public void mouseMoved(MouseEvent m) {
        this.x = m.getX();
        this.y = m.getY();
        this.clickableBound.x = (int)this.x;
        this.clickableBound.y = (int)this.y;
        this.clickableBound.width = 20;
        this.clickableBound.height = 20;
    }

    @Override
    public void mouseDragged(MouseEvent m) {
    }
}

