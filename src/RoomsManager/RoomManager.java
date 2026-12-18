/*
 * Decompiled with CFR 0.152.
 */
package RoomsManager;

import Handler.handler;
import Rooms.rooms;
import java.awt.Graphics;
import java.util.ArrayList;

public class RoomManager {
    handler handler;
    public int i;
    ArrayList<rooms> createroom;

    public RoomManager(handler handler2) {
        this.handler = handler2;
        this.createroom = new ArrayList();
    }

    public void update() {
        this.i = 0;
        while (this.i < this.createroom.size()) {
            rooms rms = this.createroom.get(this.i);
            rms.update();
            ++this.i;
        }
    }

    public void render(Graphics g) {
        this.i = 0;
        while (this.i < this.createroom.size()) {
            rooms rms = this.createroom.get(this.i);
            rms.render(g);
            ++this.i;
        }
    }

    public void addRoom(rooms rms) {
        this.createroom.add(rms);
    }

    public ArrayList<rooms> getCreateroom() {
        return this.createroom;
    }

    public void setCreateroom(ArrayList<rooms> createroom) {
        this.createroom = createroom;
    }
}

