/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntity;

import Assets.assets;
import CollectableEntity.collectableentity;
import Handler.handler;
import java.awt.Graphics;
import java.net.URL;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class coin11
extends collectableentity {
    public Clip clip;
    AudioInputStream ais;

    public coin11(handler handler2, float x, float y, int width, int height) {
        super(handler2, x, y, width, height);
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
        if (this.handler.getWorld().getCame().getCollectionCount() == 1 && this.handler.getWorld().getCounter().index != 11) {
            g.drawImage(assets.coin, (int)(this.x - this.handler.getCamera().getxOffset()), (int)(this.y - this.handler.getCamera().getyOffset()), this.width, this.height, null);
            this.CoinBound11.x = 1;
            this.CoinBound11.y = 1;
            this.CoinBound11.width = 19;
            this.CoinBound11.height = 20;
        }
        if (this.handler.getWorld().getEm().getZuth().getBounds(0.0f, 0.0f).intersects(this.getCoinBound11(0.0f, 0.0f))) {
            this.clip.start();
        }
    }
}

