/*
 * Decompiled with CFR 0.152.
 */
package MainGame;

import Assets.assets;
import Handler.handler;
import KeyManager.keymanager;
import LoadImage.camera;
import MainGame.display;
import States.Instructionstate;
import States.PauseState;
import States.gamestates;
import States.losestate;
import States.menustate;
import States.states;
import States.winstate;
import UIManager.uimanager;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.util.Date;

public class Game
implements Runnable {
    public Thread th1;
    private boolean running = false;
    private display ds;
    private String title;
    private int width;
    private int height;
    private BufferStrategy bs;
    Graphics g;
    private states gstates;
    private states menustates;
    private keymanager km;
    private camera cam;
    handler handler;
    public boolean newPattern = false;
    states winnerState;
    states loseState;
    states pausestate;
    public states Instructions;
    public int increaseCount;
    uimanager ui;
    public int count = 0;
    Date d;
    public static boolean success = false;
    public static int ExtendedWidth;
    public static int ExtendedHeight;
    int date;

    public display getDs() {
        return this.ds;
    }

    public void setDs(display ds) {
        this.ds = ds;
    }

    public Game(String title, int width, int height) {
        this.title = title;
        this.width = width;
        this.height = height;
        this.km = new keymanager();
        this.d = new Date();
        this.date = this.d.getSeconds();
    }

    public void init() {
        this.handler = new handler(this);
        this.ui = new uimanager(this.handler);
        this.ds = new display(this.title, this.width, this.height);
        this.ds.getFrame().addKeyListener(this.km);
        this.ds.getFrame().addMouseListener(this.ui);
        this.ds.getFrame().addMouseMotionListener(this.ui);
        this.ds.getCanvas().addMouseListener(this.ui);
        this.ds.getCanvas().addMouseMotionListener(this.ui);
        assets.init();
        this.cam = new camera(this, 0.0f, 0.0f);
        this.gstates = new gamestates(this.handler);
        this.menustates = new menustate(this.handler);
        this.winnerState = new winstate(this.handler);
        this.loseState = new losestate(this.handler);
        this.pausestate = new PauseState(this.handler);
        this.Instructions = new Instructionstate(this.handler);
        states.setstates(this.menustates);
    }

    public states getPausestate() {
        return this.pausestate;
    }

    public void setPausestate(states pausestate) {
        this.pausestate = pausestate;
    }

    public states getLoseState() {
        return this.loseState;
    }

    public void setLoseState(states loseState) {
        this.loseState = loseState;
    }

    public states getWinnerState() {
        return this.winnerState;
    }

    public void setWinnerState(states winnerState) {
        this.winnerState = winnerState;
    }

    public uimanager getUi() {
        return this.ui;
    }

    public void setUi(uimanager ui) {
        this.ui = ui;
    }

    public states getMenustates() {
        return this.menustates;
    }

    public void setMenustates(states menustates) {
        this.menustates = menustates;
    }

    public void update() {
        this.km.update();
        if (states.getStates() != null) {
            states.getStates().update();
        }
    }

    public void render() {
        this.bs = this.ds.getCanvas().getBufferStrategy();
        if (this.bs == null) {
            this.ds.getCanvas().createBufferStrategy(3);
            return;
        }
        this.g = this.bs.getDrawGraphics();
        this.g.clearRect(0, 0, this.width, this.height);
        if (states.getStates() != null) {
            states.getStates().render(this.g);
        }
        this.bs.show();
        this.g.dispose();
    }

    @Override
    public void run() {
        int fps = 60;
        double TimeperUpdate = 1000000000 / fps;
        double delta = 0.0;
        long lasttime = System.nanoTime();
        this.init();
        while (this.running) {
            long now = System.nanoTime();
            delta += (double)(now - lasttime) / TimeperUpdate;
            lasttime = now;
            if (!(delta >= 1.0)) continue;
            this.update();
            this.render();
            delta -= 1.0;
        }
    }

    public keymanager getKeyManager() {
        return this.km;
    }

    public camera getCamera() {
        return this.cam;
    }

    public states getGameState() {
        return this.gstates;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public synchronized void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        this.th1 = new Thread(this);
        this.th1.start();
        this.newPattern = true;
    }

    public synchronized void stop() {
        if (!this.running) {
            return;
        }
        this.running = false;
        try {
            this.th1.join();
            this.newPattern = false;
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

