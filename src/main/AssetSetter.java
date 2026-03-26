package main;

import entity.NpcOldMan;
import monster.MonGreenSlime;
import object.ObjAxe;
import object.ObjCoinBronze;
import object.ObjHeart;
import object.ObjManaCrystal;
import object.ObjPotionRed;
import object.ObjShieldBlue;
import tile_interactive.ITDryTree;

public class AssetSetter {
    GamePanel gp;

    public AssetSetter(GamePanel gp){
        this.gp = gp;
    }

    public void setObject() {
        int i = 0;
        gp.obj[i] = new ObjCoinBronze(gp);
        gp.obj[i].worldX = gp.tileSize*25;
        gp.obj[i].worldY = gp.tileSize*23;
        i++;
        gp.obj[i] = new ObjCoinBronze(gp);
        gp.obj[i].worldX = gp.tileSize*21;
        gp.obj[i].worldY = gp.tileSize*19;
        i++;
        gp.obj[i] = new ObjCoinBronze(gp);
        gp.obj[i].worldX = gp.tileSize*26;
        gp.obj[i].worldY = gp.tileSize*21;
        i++;
        gp.obj[i] = new ObjAxe(gp);
        gp.obj[i].worldX = gp.tileSize*33;
        gp.obj[i].worldY = gp.tileSize*21;
        i++;
        gp.obj[i] = new ObjShieldBlue(gp);
        gp.obj[i].worldX = gp.tileSize*35;
        gp.obj[i].worldY = gp.tileSize*21;
        i++;
        gp.obj[i] = new ObjPotionRed(gp);
        gp.obj[i].worldX = gp.tileSize*22;
        gp.obj[i].worldY = gp.tileSize*27;
        i++;
        gp.obj[i] = new ObjHeart(gp);
        gp.obj[i].worldX = gp.tileSize*22;
        gp.obj[i].worldY = gp.tileSize*29;
        i++;
        gp.obj[i] = new ObjManaCrystal(gp);
        gp.obj[i].worldX = gp.tileSize*22;
        gp.obj[i].worldY = gp.tileSize*31;
        i++;
    }

    public void setNpc() {
        gp.npc[0] = new NpcOldMan(gp);
        gp.npc[0].worldX = gp.tileSize*21;
        gp.npc[0].worldY = gp.tileSize*21;
    }

    public void setMonster() {
        int i = 0;
        gp.monster[i] = new MonGreenSlime(gp);
        gp.monster[i].worldX = gp.tileSize*21;
        gp.monster[i].worldY = gp.tileSize*38;
        i++;
        gp.monster[i] = new MonGreenSlime(gp);
        gp.monster[i].worldX = gp.tileSize*23;
        gp.monster[i].worldY = gp.tileSize*42;
        i++;
        gp.monster[i] = new MonGreenSlime(gp);
        gp.monster[i].worldX = gp.tileSize*24;
        gp.monster[i].worldY = gp.tileSize*37;
        i++;
        gp.monster[i] = new MonGreenSlime(gp);
        gp.monster[i].worldX = gp.tileSize*34;
        gp.monster[i].worldY = gp.tileSize*42;
        i++;
        gp.monster[i] = new MonGreenSlime(gp);
        gp.monster[i].worldX = gp.tileSize*38;
        gp.monster[i].worldY = gp.tileSize*42;
        i++;
    }

    public void setInteractiveTile() {
        int i = 0;
        gp.iTile[i] = new ITDryTree(gp, 27, 12); i++;
        gp.iTile[i] = new ITDryTree(gp, 28, 12); i++;
        gp.iTile[i] = new ITDryTree(gp, 29, 12); i++;
        gp.iTile[i] = new ITDryTree(gp, 30, 12); i++;
        gp.iTile[i] = new ITDryTree(gp, 31, 12); i++;
        gp.iTile[i] = new ITDryTree(gp, 32, 12); i++;
        gp.iTile[i] = new ITDryTree(gp, 33, 12); i++;

        gp.iTile[i] = new ITDryTree(gp, 30, 20); i++;
        gp.iTile[i] = new ITDryTree(gp, 30, 21); i++;
        gp.iTile[i] = new ITDryTree(gp, 30, 22); i++;
        gp.iTile[i] = new ITDryTree(gp, 20, 20); i++;
        gp.iTile[i] = new ITDryTree(gp, 20, 21); i++;
        gp.iTile[i] = new ITDryTree(gp, 20, 22); i++;
        gp.iTile[i] = new ITDryTree(gp, 22, 24); i++;
        gp.iTile[i] = new ITDryTree(gp, 23, 24); i++;
        gp.iTile[i] = new ITDryTree(gp, 24, 24); i++;
    }
}
