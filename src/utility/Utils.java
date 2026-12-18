/*
 * Decompiled with CFR 0.152.
 */
package utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Utils {
    public String loadfileasWorld(String path) {
        StringBuilder sb = new StringBuilder();
        try {
            InputStream s = Utils.class.getResourceAsStream(path);
            InputStreamReader isr = new InputStreamReader(s);
            BufferedReader br = new BufferedReader(isr);
            try {
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line + "\n");
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    public static int returnNumber(String num) {
        return Integer.parseInt(num);
    }
}

