package object;

import entity.Entity;
import main.GamePanel;

public class ObjChest extends Entity {
    public ObjChest(GamePanel gp) {
        super(gp);
        name = "Chest";
        down1 = setup("/objects/chest", gp.tileSize, gp.tileSize);
    }
}
