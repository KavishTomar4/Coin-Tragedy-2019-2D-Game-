/*
 * Decompiled with CFR 0.152.
 */
package World;

import Assets.assets;
import CollectableEntity.Counters;
import CollectableEntity.ExecutionCounter;
import CollectableEntity.Refrigirator;
import CollectableEntity.coin;
import CollectableEntity.coin1;
import CollectableEntity.coin10;
import CollectableEntity.coin11;
import CollectableEntity.coin2;
import CollectableEntity.coin3;
import CollectableEntity.coin4;
import CollectableEntity.coin5;
import CollectableEntity.coin6;
import CollectableEntity.coin7;
import CollectableEntity.coin8;
import CollectableEntity.coin9;
import CollectableEntity.painting1;
import CollectableEntity.painting2;
import CollectableEntityManager.collectableentitymanager;
import EnemyWall.EnemyLeftSideWall;
import EnemyWall.GroundFloorRecoilWall;
import EnemyWall.StarterPoint;
import EnemyWall.wall;
import EnemyZakiti.Zakiti;
import Entity.WinningWall;
import EntityManager.entitymanager;
import Handler.handler;
import HideableEntity.BigCupboard;
import HideableEntity.Smallcupboard;
import HideableEntity.bed;
import HideableEntity.sofa;
import HideableEntityManager.hideableentitymanager;
import MainGame.Game;
import Rooms.Entryarea;
import Rooms.Stairsgroundfloor;
import Rooms.bedroom;
import Rooms.firstfloor2windowroom;
import Rooms.kitchenArea;
import Rooms.leftsideroom2ndFloor;
import Rooms.middleroom2ndFloor;
import Rooms.stairs1stFloor;
import Rooms.stairs2ndFloor;
import RoomsManager.RoomManager;
import Stairs.stairs;
import States.states;
import Tiles.Tile;
import java.awt.Graphics;
import java.util.Random;
import utility.Utils;

public class world {
    String path;
    Game game;
    public static int width;
    public int height;
    private int[][] tl;
    int spawnX;
    int spawnY;
    entitymanager em;
    public RoomManager roomsmanager;
    public Counters counter;
    public boolean sort1 = true;
    public boolean sort2 = false;
    collectableentitymanager came;
    public ExecutionCounter ec;
    public hideableentitymanager hem;
    public stairs stairs;
    public stairs stairs1stFloor;
    WinningWall winwall;
    public boolean restart = true;
    public int i = 0;
    public boolean layCoins;
    public boolean winner;
    handler handler;
    Stairsgroundfloor sgf;
    wall wall;
    EnemyLeftSideWall elsw;
    StarterPoint st;
    GroundFloorRecoilWall gfrcw;
    Random gen;
    painting1 p1;
    painting2 p2;
    Refrigirator Rr;
    sofa sofa;
    Zakiti z;
    stairs2ndFloor s2f;
    public int CountDown = 2;
    coin cn;
    coin1 cn1;
    coin2 cn2;
    coin3 cn3;
    coin4 cn4;
    coin5 cn5;
    coin6 cn6;
    coin7 cn7;
    coin8 cn8;
    coin9 cn9;
    coin10 cn10;
    coin11 cn11;
    public boolean Coiner = true;

    public GroundFloorRecoilWall getGfrcw() {
        return this.gfrcw;
    }

    public void setGfrcw(GroundFloorRecoilWall gfrcw) {
        this.gfrcw = gfrcw;
    }

    public world(handler handler2, String path) {
        this.handler = handler2;
        this.em = new entitymanager(handler2);
        this.z = new Zakiti(handler2, 358.0f, 455.0f, 100, 100);
        this.loadWorld(path);
        this.sgf = new Stairsgroundfloor(handler2, 1200.0f, 808.0f, 273, 222);
        this.wall = new wall(handler2, 1472.0f, 300.0f, 150, 1000);
        this.elsw = new EnemyLeftSideWall(handler2, 354.0f, 300.0f, 10, 1000);
        this.st = new StarterPoint(handler2, 354.0f, 70.0f, 10, 1000);
        this.counter = new Counters(handler2, assets.Counter);
        this.restart = true;
        this.gfrcw = new GroundFloorRecoilWall(handler2, 250.0f, 300.0f, 30, 1000);
        this.p1 = new painting1(handler2, 450.0f, 870.0f, 100, 100);
        this.p2 = new painting2(handler2, 540.0f, 870.0f, 100, 100);
        this.Rr = new Refrigirator(handler2, 680.0f, 897.0f, 100, 130);
        this.sofa = new sofa(handler2, 600.0f, 650.0f, 160, 140);
        this.roomsmanager = new RoomManager(handler2);
        this.came = new collectableentitymanager(handler2);
        this.hem = new hideableentitymanager(handler2);
        this.hem.addHideableEntity(new BigCupboard(handler2, 367.0f, 589.0f, 167, 200));
        this.hem.addHideableEntity(new bed(handler2, 950.0f, 656.0f, 160, 134));
        this.hem.addHideableEntity(new Smallcupboard(handler2, 290.0f, 885.0f, 170, 140));
        this.gen = new Random();
        this.winwall = new WinningWall(handler2, -20.0f, 430.0f, 40, 600);
        this.roomsmanager.addRoom(new firstfloor2windowroom(handler2, 357.0f, 567.0f, 515, 222));
        this.roomsmanager.addRoom(new bedroom(handler2, 879.0f, 567.0f, 315, 222));
        this.roomsmanager.addRoom(new stairs1stFloor(handler2, 1193.0f, 567.0f, 279, 222));
        this.roomsmanager.addRoom(new leftsideroom2ndFloor(handler2, 357.0f, 317.0f, 289, 237));
        this.roomsmanager.addRoom(new middleroom2ndFloor(handler2, 656.0f, 315.0f, 540, 240));
        this.s2f = new stairs2ndFloor(handler2, 1193.0f, 317.0f, 280, 248);
        this.stairs1stFloor = new stairs(handler2, 1210.0f, 450.0f, 261, 337);
        this.stairs = new stairs(handler2, 1210.0f, 687.0f, 261, 337);
        this.roomsmanager.addRoom(new Entryarea(handler2, 229.0f, 808.0f, 450, 222));
        this.roomsmanager.addRoom(new kitchenArea(handler2, 688.0f, 808.0f, 507, 222));
        this.em.addEntity(this.em.getZuth());
    }

    public void Coin() {
        for (int i = 1; i <= 12; ++i) {
            this.cn = new coin(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn.y < 241.0f) {
                this.cn.y = 510.0f;
            } else if (this.cn.y < 510.0f && this.cn.y > 241.0f) {
                this.cn.y = 510.0f;
            } else if (this.cn.y == 496.0f) {
                this.cn.y = 510.0f;
            } else if (this.cn.y < 750.0f && this.cn.y > 496.0f) {
                this.cn.y = 750.0f;
            } else if (this.cn.y == 726.0f) {
                this.cn.y = 510.0f;
                this.cn.y = 750.0f;
                this.cn.y = 980.0f;
            } else if (this.cn.y < 980.0f && this.cn.y > 726.0f) {
                this.cn.y = 510.0f;
            }
            this.cn1 = new coin1(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn1.y < 241.0f) {
                this.cn1.y = 510.0f;
                ++i;
            } else if (this.cn1.y < 510.0f && this.cn1.y > 241.0f) {
                this.cn1.y = 510.0f;
            } else if (this.cn1.y == 496.0f) {
                this.cn1.y = 750.0f;
            } else if (this.cn1.y < 750.0f && this.cn1.y > 496.0f) {
                this.cn1.y = 750.0f;
            } else if (this.cn1.y == 726.0f) {
                this.cn1.y = 980.0f;
            } else if (this.cn1.y < 980.0f && this.cn1.y > 726.0f) {
                this.cn1.y = 980.0f;
            }
            this.cn2 = new coin2(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn2.y < 241.0f) {
                this.cn2.y = 510.0f;
            } else if (this.cn2.y < 510.0f && this.cn2.y > 241.0f) {
                this.cn2.y = 510.0f;
            } else if (this.cn2.y == 496.0f) {
                this.cn2.y = 750.0f;
            } else if (this.cn2.y < 750.0f && this.cn2.y > 496.0f) {
                this.cn2.y = 510.0f;
            } else if (this.cn2.y == 726.0f) {
                this.cn2.y = 980.0f;
            } else if (this.cn2.y < 980.0f && this.cn2.y > 726.0f) {
                this.cn2.y = 980.0f;
            }
            this.cn3 = new coin3(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn3.y < 241.0f) {
                this.cn3.y = 510.0f;
            } else if (this.cn3.y < 510.0f && this.cn3.y > 241.0f) {
                this.cn3.y = 510.0f;
            } else if (this.cn3.y == 496.0f) {
                this.cn3.y = 510.0f;
            } else if (this.cn3.y < 750.0f && this.cn3.y > 496.0f) {
                this.cn3.y = 510.0f;
            } else if (this.cn3.y == 726.0f) {
                this.cn3.y = 510.0f;
            } else if (this.cn3.y < 980.0f && this.cn3.y > 726.0f) {
                this.cn3.y = 980.0f;
            }
            this.cn4 = new coin4(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn4.y < 241.0f) {
                this.cn4.y = 510.0f;
            } else if (this.cn4.y < 510.0f && this.cn4.y > 241.0f) {
                this.cn4.y = 510.0f;
            } else if (this.cn4.y == 496.0f) {
                this.cn4.y = 510.0f;
            } else if (this.cn4.y < 750.0f && this.cn4.y > 496.0f) {
                this.cn4.y = 510.0f;
            } else if (this.cn4.y == 726.0f) {
                this.cn4.y = 510.0f;
            } else if (this.cn4.y < 980.0f && this.cn4.y > 726.0f) {
                this.cn4.y = 750.0f;
            }
            this.cn5 = new coin5(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn5.y < 241.0f) {
                this.cn5.y = 510.0f;
            } else if (this.cn5.y < 510.0f && this.cn5.y > 241.0f) {
                this.cn5.y = 510.0f;
            } else if (this.cn5.y == 496.0f) {
                this.cn5.y = 510.0f;
            } else if (this.cn5.y < 750.0f && this.cn5.y > 496.0f) {
                this.cn5.y = 510.0f;
            } else if (this.cn5.y == 726.0f) {
                this.cn5.y = 510.0f;
            } else if (this.cn5.y < 980.0f && this.cn5.y > 726.0f) {
                this.cn5.y = 980.0f;
            }
            this.cn6 = new coin6(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn6.y < 241.0f) {
                this.cn6.y = 980.0f;
                this.cn6.y = 750.0f;
            } else if (this.cn6.y < 510.0f && this.cn6.y > 241.0f) {
                this.cn6.y = 510.0f;
                this.cn6.y = 980.0f;
            } else if (this.cn6.y == 496.0f) {
                this.cn6.y = 750.0f;
            } else if (this.cn6.y < 750.0f && this.cn6.y > 496.0f) {
                this.cn6.y = 510.0f;
            } else if (this.cn6.y == 726.0f) {
                this.cn6.y = 510.0f;
            } else if (this.cn6.y < 980.0f && this.cn6.y > 726.0f) {
                this.cn6.y = 980.0f;
            }
            this.cn7 = new coin7(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn7.y < 241.0f) {
                this.cn7.y = 980.0f;
                this.cn7.y = 750.0f;
            } else if (this.cn7.y < 510.0f && this.cn7.y > 241.0f) {
                this.cn7.y = 750.0f;
                this.cn7.y = 980.0f;
            } else if (this.cn7.y == 496.0f) {
                this.cn7.y = 510.0f;
            } else if (this.cn7.y < 750.0f && this.cn7.y > 496.0f) {
                this.cn7.y = 510.0f;
            } else if (this.cn7.y == 726.0f) {
                this.cn7.y = 980.0f;
            } else if (this.cn7.y < 980.0f && this.cn7.y > 726.0f) {
                this.cn7.y = 980.0f;
            }
            this.cn8 = new coin8(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn8.y < 241.0f) {
                this.cn8.y = 980.0f;
                this.cn8.y = 750.0f;
            } else if (this.cn8.y < 510.0f && this.cn8.y > 241.0f) {
                this.cn8.y = 750.0f;
                this.cn8.y = 980.0f;
            } else if (this.cn8.y == 496.0f) {
                this.cn8.y = 510.0f;
            } else if (this.cn8.y < 750.0f && this.cn8.y > 496.0f) {
                this.cn8.y = 510.0f;
            } else if (this.cn8.y == 726.0f) {
                this.cn8.y = 980.0f;
            } else if (this.cn8.y < 980.0f && this.cn8.y > 726.0f) {
                this.cn8.y = 980.0f;
            }
            this.cn9 = new coin9(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn9.y < 241.0f) {
                this.cn9.y = 510.0f;
                this.cn9.y = 750.0f;
            } else if (this.cn9.y < 510.0f && this.cn9.y > 241.0f) {
                this.cn9.y = 510.0f;
            } else if (this.cn9.y == 496.0f) {
                this.cn9.y = 980.0f;
            } else if (this.cn9.y < 750.0f && this.cn9.y > 496.0f) {
                this.cn9.y = 750.0f;
            } else if (this.cn9.y == 726.0f) {
                this.cn9.y = 980.0f;
            } else if (this.cn9.y < 980.0f && this.cn9.y > 726.0f) {
                this.cn9.y = 980.0f;
            }
            this.cn10 = new coin10(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn10.y < 241.0f) {
                this.cn10.y = 980.0f;
                this.cn10.y = 750.0f;
            } else if (this.cn10.y < 510.0f && this.cn10.y > 241.0f) {
                this.cn9.y = 510.0f;
            } else if (this.cn10.y == 496.0f) {
                this.cn10.y = 980.0f;
            } else if (this.cn10.y < 750.0f && this.cn10.y > 496.0f) {
                this.cn10.y = 750.0f;
            } else if (this.cn10.y == 726.0f) {
                this.cn10.y = 980.0f;
            } else if (this.cn10.y < 980.0f && this.cn10.y > 726.0f) {
                this.cn10.y = 980.0f;
            }
            this.cn11 = new coin11(this.handler, 202 + this.gen.nextInt(893), 510 + this.gen.nextInt(470), 25, 25);
            if (this.cn11.y < 241.0f) {
                this.cn11.y = 510.0f;
                this.cn11.y = 510.0f;
                continue;
            }
            if (this.cn11.y < 510.0f && this.cn11.y > 241.0f) {
                this.cn9.y = 510.0f;
                continue;
            }
            if (this.cn11.y == 496.0f) {
                this.cn11.y = 510.0f;
                continue;
            }
            if (this.cn11.y < 750.0f && this.cn11.y > 496.0f) {
                this.cn11.y = 510.0f;
                continue;
            }
            if (this.cn11.y == 726.0f) {
                this.cn11.y = 510.0f;
                continue;
            }
            if (!(this.cn11.y < 980.0f) || !(this.cn11.y > 726.0f)) continue;
            this.cn10.y = 510.0f;
        }
        this.handler.getWorld().getCame().addCollectableentity(this.cn);
        this.handler.getWorld().getCame().addCollectableentity(this.cn1);
        this.handler.getWorld().getCame().addCollectableentity(this.cn2);
        this.handler.getWorld().getCame().addCollectableentity(this.cn3);
        this.handler.getWorld().getCame().addCollectableentity(this.cn4);
        this.handler.getWorld().getCame().addCollectableentity(this.cn5);
        this.handler.getWorld().getCame().addCollectableentity(this.cn6);
        this.handler.getWorld().getCame().addCollectableentity(this.cn7);
        this.handler.getWorld().getCame().addCollectableentity(this.cn8);
        this.handler.getWorld().getCame().addCollectableentity(this.cn9);
        this.handler.getWorld().getCame().addCollectableentity(this.cn10);
        this.handler.getWorld().getCame().addCollectableentity(this.cn11);
    }

    public void removeCoin() {
        this.handler.getWorld().getCame().removeCollectableentity(this.cn);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn1);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn2);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn3);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn4);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn5);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn6);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn7);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn8);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn9);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn10);
        this.handler.getWorld().getCame().removeCollectableentity(this.cn11);
    }

    public Counters getCounter() {
        return this.counter;
    }

    public void setCounter(Counters counter) {
        this.counter = counter;
    }

    public WinningWall getWinwall() {
        return this.winwall;
    }

    public void setWinwall(WinningWall winwall) {
        this.winwall = winwall;
    }

    public stairs getStairs1stFloor() {
        return this.stairs1stFloor;
    }

    public void setStairs1stFloor(stairs stairs1stFloor2) {
        this.stairs1stFloor = stairs1stFloor2;
    }

    public Zakiti getZ() {
        return this.z;
    }

    public void setZ(Zakiti z) {
        this.z = z;
    }

    public hideableentitymanager getHem() {
        return this.hem;
    }

    public void setHem(hideableentitymanager hem) {
        this.hem = hem;
    }

    public coin getCn() {
        return this.cn;
    }

    public void setCn(coin cn) {
        this.cn = cn;
    }

    public coin1 getCn1() {
        return this.cn1;
    }

    public void setCn1(coin1 cn1) {
        this.cn1 = cn1;
    }

    public coin2 getCn2() {
        return this.cn2;
    }

    public void setCn2(coin2 cn2) {
        this.cn2 = cn2;
    }

    public coin3 getCn3() {
        return this.cn3;
    }

    public void setCn3(coin3 cn3) {
        this.cn3 = cn3;
    }

    public coin4 getCn4() {
        return this.cn4;
    }

    public void setCn4(coin4 cn4) {
        this.cn4 = cn4;
    }

    public coin5 getCn5() {
        return this.cn5;
    }

    public void setCn5(coin5 cn5) {
        this.cn5 = cn5;
    }

    public StarterPoint getSt() {
        return this.st;
    }

    public void setSt(StarterPoint st) {
        this.st = st;
    }

    public RoomManager getRoomsmanager() {
        return this.roomsmanager;
    }

    public void setRoomsmanager(RoomManager roomsmanager) {
        this.roomsmanager = roomsmanager;
    }

    public EnemyLeftSideWall getElsw() {
        return this.elsw;
    }

    public void setElsw(EnemyLeftSideWall elsw) {
        this.elsw = elsw;
    }

    public wall getWall() {
        return this.wall;
    }

    public void setWall(wall wall2) {
        this.wall = wall2;
    }

    public void loadWorld(String path) {
        Utils utils = new Utils();
        String file = utils.loadfileasWorld(path);
        String[] t = file.split("\\s+");
        width = Utils.returnNumber(t[0]);
        this.height = Utils.returnNumber(t[1]);
        this.spawnX = Utils.returnNumber(t[2]);
        this.spawnY = Utils.returnNumber(t[3]);
        this.tl = new int[width][this.height];
        for (int x = 0; x < width; ++x) {
            for (int y = 0; y < this.height; ++y) {
                this.tl[x][y] = Utils.returnNumber(t[x + y * width + 4]);
            }
        }
    }

    public entitymanager getEm() {
        return this.em;
    }

    public void setEm(entitymanager em) {
        this.em = em;
    }

    public void update() {
        this.s2f.update();
        this.roomsmanager.update();
        if (this.handler.getWorld().getCounter().index == 11 && this.handler.getWorld().getWinwall().wallBound.intersects(this.getEm().getZuth().getBounds(0.0f, 0.0f))) {
            this.winner = true;
        }
        if (this.handler.getWorld().getCounter().index == 0) {
            this.winner = false;
        }
        if (this.winner) {
            this.handler.getWorld().getCounter().index = 0;
            states.setstates(this.handler.getGame().getWinnerState());
        }
        if (this.getEm().getZuth().youloose && this.getZ().ZakitiAttack.index == 5 || this.getEm().getZuth().youloose && this.getZ().ZaktiAttackLeftSide.index == 5) {
            states.setstates(this.handler.getGame().getLoseState());
        }
        if (this.getCounter().index == 0) {
            this.Coiner = false;
        }
        this.p1.update();
        this.p2.update();
        this.Rr.update();
        this.sofa.update();
        this.sgf.update();
        this.hem.update();
        this.came.update();
        this.stairs1stFloor.update();
        this.stairs.update();
        this.em.update();
        this.z.update();
        this.wall.update();
        this.elsw.update();
        this.st.update();
        this.gfrcw.update();
        this.counter.update();
        this.winwall.update();
    }

    public void render(Graphics g) {
        for (int y = 0; y < this.height; ++y) {
            for (int x = 0; x < width; ++x) {
                this.getTile(x, y).render(g, (int)((float)(x * 64) - this.handler.getCamera().getxOffset()), (int)((float)(y * 64) - this.handler.getCamera().getyOffset()));
            }
        }
        this.s2f.render(g);
        this.roomsmanager.render(g);
        this.sgf.render(g);
        this.p1.render(g);
        this.p2.render(g);
        this.Rr.render(g);
        this.sofa.render(g);
        this.hem.render(g);
        this.came.render(g);
        this.stairs1stFloor.render(g);
        this.stairs.render(g);
        this.em.render(g);
        this.z.render(g);
        this.wall.render(g);
        this.elsw.render(g);
        this.st.render(g);
        this.gfrcw.render(g);
        this.winwall.render(g);
        g.drawImage(this.counter.getCounter(), 350, -16, 70, 65, null);
    }

    public stairs getStairs() {
        return this.stairs;
    }

    public void setStairs(stairs stairs2) {
        this.stairs = stairs2;
    }

    public collectableentitymanager getCame() {
        return this.came;
    }

    public void setCame(collectableentitymanager came) {
        this.came = came;
    }

    public Tile getTile(int x, int y) {
        Tile t = Tile.tile[this.tl[x][y]];
        if (t == null) {
            return Tile.DirtTile;
        }
        return t;
    }

    public boolean ONsort2() {
        return this.counter.index >= 3;
    }
}

