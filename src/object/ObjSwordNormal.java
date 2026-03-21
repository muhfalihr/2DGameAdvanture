package object;

import entity.Entity;
import main.GamePanel;

public class ObjSwordNormal extends Entity {
    public ObjSwordNormal(GamePanel gp) {
        super(gp);

        name = "Normal Sword";
        down1 = setup("/objects/weapons/sword_normal", gp.tileSize, gp.tileSize);
        attackValue = 1;
    }
}
