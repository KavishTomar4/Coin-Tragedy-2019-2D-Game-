/*
 * Decompiled with CFR 0.152.
 */
package LoadImage;

import MainGame.ResourceLoader;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class imageloader {
    public BufferedImage ImLoader(String inputStream) {
        try {
            return ImageIO.read(ResourceLoader.load(inputStream));
        }
        catch (IOException e) {
            System.exit(1);
            return null;
        }
    }
}

