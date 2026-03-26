package object;

import entity.Entity;
import main.GamePanel;

public class ObjAxe extends Entity {
    public ObjAxe(GamePanel gp) {
        super(gp);

        type = type_axe;
        name = "Woodcutter's Axe";
        down1 = setup("/objects/weapons/axe", gp.tileSize, gp.tileSize);
        attackValue = 2;
        attackArea.width = 30;
        attackArea.height = 30;
        description = "[Woodcutter's Axe]\nA bit rusty but still\ncan cut some trees.";
    }
}
