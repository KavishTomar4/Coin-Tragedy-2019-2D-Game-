/*
 * Decompiled with CFR 0.152.
 */
package Entity;

import Animations.animation;
import Assets.assets;
import CollectableEntity.coin;
import CollectableEntity.collectableentity;
import CollectableEntityManager.collectableentitymanager;
import EnemyZakiti.Zakiti;
import Entity.Creature;
import Handler.handler;
import States.states;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Zuth
extends Creature {
    animation animRight = new animation(assets.zuthRight, 200);
    animation animLeft = new animation(assets.zuthLeft, 200);
    float gravity;
    collectableentitymanager cem;
    coin coin;
    public boolean chaseHimAnyway;
    public boolean canHide = false;
    public int HidingCounter = 0;
    public boolean canGoUp = false;
    public boolean onlyGoUp = false;
    public boolean goDown = false;
    boolean canGotoAnotherFloor = false;
    public boolean youloose;
    public boolean EscapeCount = false;
    AudioInputStream ais;
    Clip clip;
    File file;
    AudioInputStream WinningSound;
    public Clip WinningClip;
    AudioInputStream LosingSound;
    public Clip LosingClip;
    AudioInputStream HidingSound;
    Clip HidingClip;

    public Zuth(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.bounds.x = 43;
        this.bounds.y = 69;
        this.bounds.width = 14;
        this.bounds.height = 32;
        this.Sbounds.x = 43;
        this.Sbounds.y = 53;
        this.Sbounds.width = 14;
        this.Sbounds.height = 40;
        this.gravity = 6.0f;
        this.cem = new collectableentitymanager(handler2);
        this.coin = new coin(handler2, x, y, width, height);
        try {
            URL walkingURL = this.getClass().getResource("/Audio/stepstone_1.wav");
            this.ais = AudioSystem.getAudioInputStream(walkingURL);
            this.clip = AudioSystem.getClip();
            this.clip.open(this.ais);
            this.clip.setFramePosition(0);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        try {
            URL uri = this.getClass().getResource("/Audio/341985__unadamlar__goodresult.wav");
            this.WinningSound = AudioSystem.getAudioInputStream(uri);
            this.WinningClip = AudioSystem.getClip();
            this.WinningClip.open(this.WinningSound);
            URL losinguri = this.getClass().getResource("/Audio/450616__breviceps__8-bit-error.wav");
            this.LosingSound = AudioSystem.getAudioInputStream(losinguri);
            this.LosingClip = AudioSystem.getClip();
            this.LosingClip.open(this.LosingSound);
            URL hiding = this.getClass().getResource("/Audio/wardrobe.wav");
            this.HidingSound = AudioSystem.getAudioInputStream(hiding);
            this.HidingClip = AudioSystem.getClip();
            this.HidingClip.open(this.HidingSound);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update() {
        this.animRight.update();
        this.animLeft.update();
        this.input();
        this.move();
        this.handler.getCamera().createOnEntity(this);
        this.handler.getCamera().checkMoves();
        if (!(this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)))) {
            if (this.y > 571.0f && this.y <= 716.0f) {
                this.y = 690.0f;
            }
            if ((double)this.y > 236.0 && (double)this.y < 491.0) {
                this.y = 455.0f;
            }
            if (this.y < 961.0f && this.y > 850.0f) {
                this.y = 926.0f;
            }
        }
    }

    @Override
    public void render(Graphics g) {
        if (!(this.checkHideAbleBounds() || this.handler.getKeyManager().hide || this.handler.getWorld().getZ().checkGrabbed())) {
            g.drawImage(this.getFrame(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            this.canHide = false;
        }
        if (!this.checkHideAbleBounds() && this.handler.getKeyManager().hide) {
            g.drawImage(this.getFrame(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            this.canHide = false;
        }
        if (this.checkHideAbleBounds() && !this.handler.getKeyManager().hide) {
            g.drawImage(this.getFrame(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            this.canHide = false;
        }
        if (this.checkHideAbleBounds() && this.handler.getKeyManager().hide) {
            this.handler.getWorld().getZ();
            if (!Zakiti.grabbed) {
                g.drawImage(assets.hiddenZuth, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
                this.canHide = true;
            }
        }
        this.handler.getWorld().getZ();
        if (Zakiti.grabbed && this.canHide && this.handler.getKeyManager().hide) {
            g.drawImage(this.getFrame(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            this.XMove = 0.0f;
            this.canHide = false;
        }
        this.handler.getWorld().getZ();
        if (Zakiti.grabbed) {
            this.canHide = false;
        }
        if (this.canHide) {
            this.HidingClip.start();
        }
        if (!this.canHide) {
            this.HidingClip.setFramePosition(0);
        }
    }

    public void input() {
        this.XMove = 0.0f;
        if (this.handler.getKeyManager().left && !this.checkCollision(this.XMove, 0.0f)) {
            this.XMove -= speed;
        }
        if (this.handler.getKeyManager().right && !this.checkCollision(this.XMove, 0.0f)) {
            this.XMove += speed;
        }
        if (this.handler.getKeyManager().Run && this.handler.getKeyManager().right) {
            this.XMove = this.XMove + speed + 4.0f;
        } else if (this.handler.getKeyManager().Run && this.handler.getKeyManager().left) {
            this.XMove = this.XMove - speed - 4.0f;
        }
        if (this.getBounds(0.0f, 0.0f).intersects(this.handler.getWorld().getWinwall().getWallBound()) && this.handler.getKeyManager().left) {
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getZ().checkGrabbed() && !this.canHide) {
            this.XMove = 0.0f;
            this.youloose = true;
            this.LosingClip.start();
        }
        if (this.youloose) {
            // empty if block
        }
        if (this.getBounds(0.0f, 0.0f).intersects(this.handler.getWorld().getWall().waller) && this.handler.getKeyManager().right) {
            this.XMove = 0.0f;
        }
        if (this.getBounds(0.0f, 0.0f).intersects(this.handler.getWorld().getGfrcw().leftSideStopBound(0.0f, 0.0f)) && this.handler.getKeyManager().left) {
            this.XMove = 0.0f;
        }
        if (this.handler.getKeyManager().pause && states.getStates() == this.handler.getGame().getGameState()) {
            states.setstates(this.handler.getGame().getPausestate());
            this.EscapeCount = true;
        }
        if (this.handler.getKeyManager().right || this.handler.getKeyManager().left) {
            this.clip.loop(-1);
            this.clip.start();
        }
        if (!this.handler.getKeyManager().right && !this.handler.getKeyManager().left) {
            this.clip.stop();
            this.clip.setFramePosition(0);
        } else if (this.canHide && this.handler.getKeyManager().right) {
            this.XMove = 0.0f;
        } else if (this.canHide && this.handler.getKeyManager().left) {
            this.XMove = 0.0f;
        } else if (this.handler.getWorld().getWinwall().wallBound.intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left) {
            this.XMove = 0.0f;
        }
        if (!this.handler.getWorld().getWall().waller.intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getKeyManager().right) {
            // empty if block
        }
        if (this.handler.getWorld().winner) {
            this.WinningClip.start();
        }
        this.lowerStairsMechanism();
        this.upperStairsMechanism();
        this.animRight.speed = this.handler.getKeyManager().Run && this.handler.getKeyManager().right ? 60 : 170;
        this.animLeft.speed = this.handler.getKeyManager().Run && this.handler.getKeyManager().left ? 60 : 170;
    }

    public boolean checkSbounds(float xOffset, float yOffset) {
        for (collectableentity ce : this.handler.getWorld().getCame().getCollectentity()) {
            if (ce.equals(this)) continue;
            if (ce.getCoinBound(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound1(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound2(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound3(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound4(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound5(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound6(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound7(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound8(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound9(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (ce.getCoinBound10(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) {
                return true;
            }
            if (!ce.getCoinBound11(0.0f, 0.0f).intersects(this.getSbounds(xOffset, yOffset))) continue;
            return true;
        }
        return false;
    }

    public void lowerStairsMechanism() {
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.handler.getKeyManager().Sup && !(this.x > 1220.0f) || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.handler.getKeyManager().Sup && !(this.x > 1220.0f)) {
            this.x += 3.0f;
            this.y -= 2.1f;
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.y < 926.0f || this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.y < 926.0f || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.y < 690.0f || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.y < 690.0f) {
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.handler.getKeyManager().Sup && !(this.x > 1220.0f)) {
            this.x += 3.0f;
            this.y -= 2.1f;
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.handler.getKeyManager().Sup && this.y < 926.0f || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.handler.getKeyManager().Sup && this.y < 690.0f) {
            this.x += 3.0f;
            this.y -= 2.1f;
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left || this.handler.getWorld().getStairs1stFloor().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left) {
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sdown || this.handler.getWorld().getStairs1stFloor().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sdown) {
            this.x -= 3.0f;
            this.y += 2.1f;
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sdown || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sdown) {
            this.x -= 3.0f;
            this.y += 2.0f;
            this.XMove = 0.0f;
        }
    }

    public void upperStairsMechanism() {
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getWorld().getStairs().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getWorld().getStairs1stFloor().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup) {
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup || this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup) {
            this.XMove = 0.0f;
        }
        if (this.handler.getWorld().getStairs().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup || this.handler.getWorld().getStairs1stFloor().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup) {
            this.x -= 3.0f;
            this.y -= 2.1f;
            this.XMove = 0.0f;
            this.canGotoAnotherFloor = true;
        }
        if (this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup && this.canGotoAnotherFloor || this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sup && this.canGotoAnotherFloor) {
            this.x -= 3.0f;
            this.y -= 1.59f;
            this.XMove = 0.0f;
        }
        if (this.handler.getKeyManager().right && this.canGotoAnotherFloor && this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getKeyManager().left && this.canGotoAnotherFloor && this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getKeyManager().right && this.canGotoAnotherFloor && this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getKeyManager().left && this.canGotoAnotherFloor && this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f))) {
            this.XMove = 0.0f;
        }
        if (this.handler.getKeyManager().right && this.handler.getKeyManager().Sdown && this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.canGotoAnotherFloor && !(this.x > 1180.0f) || this.handler.getKeyManager().right && this.handler.getKeyManager().Sdown && this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.canGotoAnotherFloor) {
            this.x += 3.0f;
            this.y += 1.8f;
            this.XMove = 0.0f;
        }
        if (this.handler.getKeyManager().right && this.handler.getKeyManager().Sdown && this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.canGotoAnotherFloor && this.x > 1170.0f && this.y > 690.0f) {
            this.x += 3.0f;
            this.y += 1.8f;
            this.XMove = 0.0f;
        }
        if (this.handler.getKeyManager().right && this.handler.getKeyManager().Sdown && this.handler.getWorld().getStairs().getStopBound().intersects(this.getBounds(0.0f, 0.0f)) || this.handler.getKeyManager().right && this.handler.getKeyManager().Sdown && this.handler.getWorld().getStairs1stFloor().getStopBound().intersects(this.getBounds(0.0f, 0.0f))) {
            this.canGotoAnotherFloor = false;
        }
        if (this.y == 690.0f && this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right) {
            this.XMove += speed;
        }
        if (this.y <= 690.0f && this.handler.getWorld().getStairs().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left) {
            this.XMove -= speed;
        }
        if (this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().right && this.handler.getKeyManager().Sup) {
            this.canGotoAnotherFloor = true;
        }
        if (this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sdown) {
            this.canGotoAnotherFloor = true;
        }
        if (this.handler.getWorld().getStairs1stFloor().getUpperStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sdown) {
            this.canGotoAnotherFloor = false;
        }
        if (this.handler.getWorld().getStairs1stFloor().getLowerStairBounds().intersects(this.getBounds(0.0f, 0.0f)) && this.handler.getKeyManager().left && this.handler.getKeyManager().Sdown) {
            this.canGotoAnotherFloor = true;
        }
    }

    public BufferedImage getFrame() {
        if (this.handler.getKeyManager().right) {
            return this.animRight.addImage();
        }
        if (this.handler.getKeyManager().left) {
            return this.animLeft.addImage();
        }
        if (!this.handler.getKeyManager().right) {
            return assets.Zuth_standing;
        }
        return assets.Zuth_standingLeft;
    }
}

