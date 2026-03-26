package object;

import entity.Entity;
import main.GamePanel;

public class ObjShieldWood extends Entity {
    public ObjShieldWood(GamePanel gp) {
        super(gp);

        type = type_shield;
        name = "Wood Shield";
        down1 = setup("/objects/weapons/shield_wood", gp.tileSize, gp.tileSize);
        defenseValue = 1;
    }
}
