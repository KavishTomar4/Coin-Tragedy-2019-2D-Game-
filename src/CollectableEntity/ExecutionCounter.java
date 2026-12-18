/*
 * Decompiled with CFR 0.152.
 */
package CollectableEntity;

import Handler.handler;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExecutionCounter {
    handler handler;
    public int patternCount;
    int Num;
    int pCount;
    public boolean TAKE;
    public Date d1;
    String str;
    SimpleDateFormat spf;
    FileInputStream fis;
    FileOutputStream bw;
    int i;
    int a;

    public ExecutionCounter(handler handler2) {
    }

    public void ExecuteTest() {
        try {
            this.fis = new FileInputStream("res/TimesManagement.txt");
            this.bw = new FileOutputStream("res/TimesManagement.txt");
            this.i = this.fis.read();
            if (this.i != -1) {
                this.i = this.fis.read() + 1;
                System.out.println(this.i);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}

