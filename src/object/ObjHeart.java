package object;

import entity.Entity;
import main.GamePanel;

public class ObjHeart extends Entity {
    public ObjHeart(GamePanel gp) {
        super(gp);
        name = "Heart";
        image = setup("/objects/hearts/heart_full", gp.tileSize, gp.tileSize);
        image2 = setup("/objects/hearts/heart_half", gp.tileSize, gp.tileSize);
        image3 = setup("/objects/hearts/heart_blank", gp.tileSize, gp.tileSize);
    }
}
