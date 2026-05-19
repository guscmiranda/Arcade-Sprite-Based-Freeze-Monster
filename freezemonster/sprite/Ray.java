package freezemonster.sprite;

import javax.swing.ImageIcon;
import spriteframework.sprite.BadSprite;
import java.awt.*;
import static freezemonster.FreezeMonsterCommons.RAY_SPEED;


public class Ray extends BadSprite {

    public Ray() {
        this.setVisible(false);
    }

    public Ray(int x, int y, int direction) {
        initShot(x, y);

        if(direction == 1)
            setDx(-RAY_SPEED);
        if(direction == 2)
            setDx(RAY_SPEED);
        if(direction == 3)
            setDy(-RAY_SPEED);
        if(direction == 4)
            setDy(RAY_SPEED);
    }

    private void initShot(int x, int y) {

        String shotImg = "images/ray.png";
        ImageIcon ii = new ImageIcon(shotImg);
        Image scaledImage = ii.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        setImage(scaledImage);

        super.imageWidth = 25;
        super.imageHeight = 25;

        int H_SPACE = 6;
        setX(x + H_SPACE);

        int V_SPACE = 1;
        setY(y - V_SPACE);
    }
}
