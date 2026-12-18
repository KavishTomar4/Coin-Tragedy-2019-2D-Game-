/*
 * Decompiled with CFR 0.152.
 */
package EnemyZakiti;

import Animations.StaticEntityAnimation;
import Animations.animation;
import Assets.assets;
import EnemyZakiti.enemyZakiti;
import Handler.handler;
import java.awt.Graphics;

public class Zakiti
extends enemyZakiti {
    animation ZakitiLeft = new animation(assets.ZikitiLeft, 200);
    animation ZakitiRight = new animation(assets.ZakitiRight, 200);
    public animation ZakitiAttack;
    public animation ZaktiAttackLeftSide = new animation(assets.LeftFaceZakitiAttack, 60);
    public float EnemySpeed;
    public float secondFloorY;
    public int count;
    public boolean gotoSecond;
    public boolean goBack;
    public static boolean grabbed;
    public boolean TopDisplacement;
    public boolean cangoup;
    public boolean go2ndFloor;
    public boolean gofrom1stToSecond;
    public boolean SecondTopDisplacement;
    public boolean toSecond;
    public boolean TopFloor = false;
    public boolean UpperDisplacement = false;
    public boolean fromtoSecond = false;
    public boolean OnnTop = false;
    public boolean DownTop = false;
    public float groundMinY = 689.0f;
    public float groundMaxY = 799.0f;
    public float MaxY;
    public float MinY;
    public float MaxGroundValue;
    public boolean checkchase_1 = false;
    public float NumY = 570.5f;
    public boolean RunEnemyMoves = true;

    public Zakiti(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.EnemyChase.x = -470;
        this.EnemyChase.y = 15;
        this.EnemyChase.width = 1000;
        this.EnemyChase.height = 90;
        this.EnemyBounds.x = 43;
        this.EnemyBounds.y = 69;
        this.EnemyBounds.width = 24;
        this.EnemyBounds.height = 40;
        this.EnemyStopsLeft.x = 43;
        this.EnemyStopsLeft.y = 67;
        this.EnemyStopsLeft.width = 24;
        this.EnemyStopsLeft.height = 40;
        this.EnemySpeed = 6.0f;
        this.count = 0;
        this.goBack = false;
        this.TopDisplacement = false;
        this.cangoup = false;
        this.SecondTopDisplacement = false;
        this.toSecond = false;
        this.go2ndFloor = false;
        this.gofrom1stToSecond = false;
        this.ZakitiAttack = new animation(assets.ZakitiAttack, 60);
        this.MaxY = 570.0f;
        this.MinY = 455.0f;
        this.secondFloorY = 690.0f;
        this.MaxGroundValue = 981.0f;
    }

    @Override
    public void update() {
        this.ZakitiLeft.update();
        this.ZakitiRight.update();
        this.ZakitiAttack.update();
        this.ZaktiAttackLeftSide.update();
        if (!this.checkUpperStairCollision(0.0f, 0.0f) && !this.checkLowerStairCollision(0.0f, 0.0f)) {
            if ((double)this.y > 236.0 && (double)this.y < 491.0) {
                this.y = 455.0f;
            }
            if ((double)this.y > 491.0 && (double)this.y < 716.0) {
                this.y = 690.2008f;
            }
            if ((double)this.y > 716.0 && this.y < 951.0f) {
                this.y = 925.6028f;
            }
        }
        if (this.RunEnemyMoves) {
            this.EnemyMoves();
        }
    }

    @Override
    public void render(Graphics g) {
        if (this.RunEnemyMoves) {
            this.Motions(g);
        }
        if (!this.handler.getWorld().getEm().getZuth().canHide || StaticEntityAnimation.hidingCounter >= 4) {
            this.ChaseAI(g);
        }
        if (this.handler.getWorld().getEm().getZuth().canHide && StaticEntityAnimation.hidingCounter < 4) {
            this.RunEnemyMoves = true;
        }
        if (grabbed) {
            this.ChaseAI(g);
        }
        this.getGrabbed(g);
    }

    public void EnemyMoves() {
        if (this.checkroomsCollision(0.0f, 0.0f)) {
            this.EnemySpeed = 6.0f;
            this.x += this.EnemySpeed;
        }
        if (!this.SecondTopDisplacement && this.checkUpperStairCollision(0.0f, 0.0f)) {
            this.x += 3.0f;
            this.y += 1.4f;
        }
        if (this.checkWallCollision(this.x, 0.0f)) {
            this.x -= 3.0f;
            this.goBack = true;
        }
        if (this.goBack && this.checkUpperStairCollision(0.0f, 0.0f)) {
            this.x -= 4.0f;
            this.y -= 1.4f;
        }
        if (this.goBack && this.checkLowerStairCollision(0.0f, 0.0f)) {
            this.x -= 1.7f;
            this.y += 1.0f;
        }
        if (this.goBack && this.checkroomsCollision(0.0f, 0.0f)) {
            this.x -= this.EnemySpeed * 2.0f;
        }
        if (this.checkLeftSideWallCollision(0.0f, 0.0f)) {
            this.goBack = false;
        }
        if (this.checkGroundFloorReCollision(0.0f, 0.0f)) {
            this.goBack = false;
        }
        if (this.checkGroundFloorReCollision(0.0f, 0.0f)) {
            this.TopDisplacement = true;
        }
        if (this.TopDisplacement && this.checkLowerStairCollision(0.0f, 0.0f)) {
            this.x += 2.0f;
            this.y -= 1.0f;
        }
        if (this.TopDisplacement && this.checkUpperStairCollision(0.0f, 0.0f)) {
            this.x -= 1.49f;
            this.y -= 1.27f;
        }
        if (this.TopDisplacement && this.checkLeftSideWallCollision(0.0f, 0.0f)) {
            this.TopDisplacement = false;
            this.SecondTopDisplacement = true;
        }
        if (this.SecondTopDisplacement && this.checkUpperStairCollision(0.0f, 0.0f)) {
            this.x += 1.1f;
            this.y -= 0.1f;
        }
        if (this.SecondTopDisplacement && this.checkLowerStairCollision(0.0f, 0.0f)) {
            this.x += 1.7f;
            this.y -= 1.2f;
        }
        if (this.SecondTopDisplacement && this.goBack) {
            this.toSecond = true;
        }
        if (this.toSecond && this.checkUpperStairCollision(0.0f, 0.0f)) {
            this.x -= 0.799f;
            this.y -= 0.744f;
            this.SecondTopDisplacement = false;
        }
        if (this.y < this.MaxY && this.checkLeftSideWallCollision(0.0f, 0.0f)) {
            this.toSecond = false;
            this.SecondTopDisplacement = false;
            this.goBack = false;
            this.EnemySpeed = 6.0f;
            this.TopDisplacement = false;
        }
    }

    public void Motions(Graphics g) {
        if (this.y < this.MaxY && !this.OnnTop) {
            this.TopFloor = true;
        }
        if (this.TopFloor) {
            g.drawImage(this.ZakitiLeft.addImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
        }
        if (this.y >= this.MaxY && !this.OnnTop) {
            this.TopFloor = false;
        }
        if (!this.TopFloor) {
            g.drawImage(this.ZakitiRight.addImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
        }
        if (this.y >= this.MaxY && this.checkLeftSideWallCollision(0.0f, 0.0f)) {
            this.OnnTop = true;
            this.DownTop = false;
        }
        if (this.y >= this.MaxY && this.OnnTop) {
            this.TopFloor = true;
        }
        if (this.y > this.groundMaxY) {
            this.TopFloor = false;
            this.OnnTop = false;
        }
        if (!this.OnnTop && this.y > this.groundMaxY) {
            this.TopFloor = false;
        }
        if (this.checkGroundFloorReCollision(0.0f, 0.0f)) {
            this.DownTop = true;
        }
        if (this.DownTop && this.y > this.groundMaxY) {
            this.OnnTop = true;
        }
        if (this.OnnTop && this.y > this.groundMaxY) {
            this.TopFloor = true;
        }
        if (this.DownTop && this.y < this.groundMaxY) {
            this.OnnTop = false;
        }
        if (!this.OnnTop && this.y < this.groundMaxY) {
            this.TopFloor = false;
        }
        if (this.OnnTop && this.y < this.MaxY) {
            this.TopFloor = false;
        }
        if (this.checkLeftSideWallCollision(0.0f, 0.0f) && this.y < this.MaxY) {
            this.OnnTop = false;
            this.DownTop = false;
        }
    }

    public boolean checkGrabbed() {
        if (this.handler.getWorld().getEm().getZuth().getBounds(0.0f, 0.0f).intersects(this.getEnemyGrabbed()) || this.handler.getWorld().getEm().getZuth().getBounds(0.0f, 0.0f).intersects(this.getEnemyGrabbedLeft())) {
            return true;
        }
        if (this.handler.getWorld().getEm().getZuth().canHide && !grabbed) {
            return false;
        }
        return this.handler.getWorld().getEm().getZuth().canHide && grabbed;
    }

    public void ChaseAI(Graphics g) {
        if (this.CheckChase()) {
            this.RunEnemyMoves = false;
            this.EnemyChase.x = -380;
            this.EnemyChase.width = 880;
        }
        if (grabbed) {
            this.RunEnemyMoves = false;
        }
        if (!this.CheckChase()) {
            this.RunEnemyMoves = true;
            this.EnemyChase.width = 1000;
        }
        if (this.CheckChase() && !this.checkGrabbed()) {
            if (this.x > this.handler.getWorld().getEm().getZuth().getX()) {
                this.x -= 7.0f;
                g.drawImage(this.ZakitiRight.addImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            }
            if (this.x < this.handler.getWorld().getEm().getZuth().getX()) {
                this.x += 7.0f;
                g.drawImage(this.ZakitiLeft.addImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            }
            if (this.y > this.handler.getWorld().getEm().getZuth().getY()) {
                this.y -= 5.0f;
            }
            if (this.y < this.handler.getWorld().getEm().getZuth().getY()) {
                this.y += 5.0f;
            }
        }
    }

    public void getGrabbed(Graphics g) {
        if (this.checkGrabbed() && !this.handler.getWorld().getEm().getZuth().canHide || grabbed) {
            if (this.x > this.handler.getWorld().getEm().getZuth().getX()) {
                g.drawImage(this.ZaktiAttackLeftSide.addImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - 15.0f - this.handler.getCamera().getyOffset()), this.width + 15, this.height + 15, null);
                if (this.ZaktiAttackLeftSide.index == 5) {
                    try {
                        Thread.sleep(1000L);
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                grabbed = true;
            }
            if (this.x < this.handler.getWorld().getEm().getZuth().getX()) {
                g.drawImage(this.ZakitiAttack.addImage(), (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - 15.0f - this.handler.getCamera().getyOffset()), this.width + 15, this.height + 15, null);
                if (this.ZakitiAttack.index == 5) {
                    try {
                        Thread.sleep(1000L);
                    }
                    catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                grabbed = true;
            } else {
                grabbed = false;
            }
        }
    }
}

