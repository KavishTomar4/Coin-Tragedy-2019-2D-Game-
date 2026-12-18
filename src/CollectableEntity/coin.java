/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntity;

import Assets.assets;
import CollectableEntity.collectableentity;
import CollectableEntityManager.collectableentitymanager;
import Handler.handler;
import java.awt.Color;
import java.awt.Graphics;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class coin
extends collectableentity {
    collectableentitymanager cem;
    public Clip clip;
    AudioInputStream ais;

    public coin(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
        this.cem = new collectableentitymanager(handler2);
        try {
            URL uri = this.getClass().getResource("/Audio/sfx_coin_cluster3.wav");
            this.ais = AudioSystem.getAudioInputStream(uri);
            this.clip = AudioSystem.getClip();
            this.clip.open(this.ais);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update() {
    }

    @Override
    public void render(Graphics g) {
        if (this.handler.getWorld().getCame().getCollectionCount() == 12 && this.handler.getWorld().getCounter().index != 11) {
            g.drawImage(assets.coin, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            g.setColor(Color.RED);
            this.CoinBound.x = 1;
            this.CoinBound.y = 1;
            this.CoinBound.width = 19;
            this.CoinBound.height = 20;
        }
        if (this.handler.getWorld().getEm().getZuth().getBounds(0.0f, 0.0f).intersects(this.getCoinBound(0.0f, 0.0f))) {
            this.clip.start();
        }
    }
}

