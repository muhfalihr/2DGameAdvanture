package object;

import entity.Entity;
import main.GamePanel;

public class ObjHeart extends Entity {

    GamePanel gp;

    public ObjHeart(GamePanel gp) {
        super(gp);
        this.gp = gp;

        type = type_pickupOnly;
        name = "Heart";
        value = 2;
        down1 = setup("/objects/hearts/heart_full", gp.tileSize, gp.tileSize);
        image = setup("/objects/hearts/heart_full", gp.tileSize, gp.tileSize);
        image2 = setup("/objects/hearts/heart_half", gp.tileSize, gp.tileSize);
        image3 = setup("/objects/hearts/heart_blank", gp.tileSize, gp.tileSize);
    }

    @Override
    public void use(Entity entity) {
        gp.playSE(2);
        gp.ui.addMessage("Life +"+value);
        entity.life+=value;
    }
}
