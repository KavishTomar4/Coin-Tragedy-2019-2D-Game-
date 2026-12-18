/*
 * Decompiled with CFR 0.152.
 */
package LoadImage;

import MainGame.ResourceLoader;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class cropsheet {
    int x;
    int y;
    int width;
    int height;

    public cropsheet() {
        this.y = this.y = this.x;
        this.width = this.width;
        this.height = this.height;
    }

    public BufferedImage crop(String path, int x, int y, int width, int height) {
        BufferedImage image = null;
        try {
            image = ImageIO.read(ResourceLoader.load(path));
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return image.getSubimage(x, y, width, height);
    }
}

