package object;

import entity.Entity;
import main.GamePanel;

public class ObjSwordNormal extends Entity {
    public ObjSwordNormal(GamePanel gp) {
        super(gp);

        type = type_sword;
        name = "Normal Sword";
        down1 = setup("/objects/weapons/sword_normal", gp.tileSize, gp.tileSize);
        attackValue = 1;
        description = "[" + name + "]\nAn old sword.";
        attackArea.width = 36;
        attackArea.height = 36;
    }
}
