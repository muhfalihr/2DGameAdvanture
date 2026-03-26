package object;

import entity.Entity;
import main.GamePanel;

public class ObjShieldBlue extends Entity {
    public ObjShieldBlue(GamePanel gp) {
        super(gp);

        type = type_shield;
        name = "Blue Shield";
        down1 = setup("/objects/weapons/shield_blue", gp.tileSize, gp.tileSize);
        defenseValue = 1;
        description = "[" + name + "]\nA shiny blue shield.";
    }
}
