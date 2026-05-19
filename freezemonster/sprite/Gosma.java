package freezemonster.sprite;

import javax.swing.ImageIcon;
import spriteframework.sprite.BadSprite;
import java.awt.*;
import static freezemonster.FreezeMonsterCommons.GOSMA_SPEED;


public class Gosma extends BadSprite {

    private boolean destroyed;


/// MUDEI O CONSTRUTOR PRA INICIALIZAR COM A DIREÇÃO DO MOSTRO
    public Gosma(int x, int y, int direction) {
        initBomb(x, y);

        if(direction == 2)
            setDx(-GOSMA_SPEED);
        if(direction == 1)
            setDx(GOSMA_SPEED);
        if(direction == 4)
            setDy(-GOSMA_SPEED);
        if(direction == 3)
            setDy(GOSMA_SPEED);
    }

    private void initBomb(int x, int y) {

        setDestroyed(true);

        this.x = x;
        this.y = y;

        String bombImg = "images/gosma.png";
        ImageIcon ii = new ImageIcon(bombImg);
        Image scaledImage = ii.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        setImage(scaledImage);
    }

    public void setDestroyed(boolean destroyed) {

        this.destroyed = destroyed;
    }

    public boolean isDestroyed() {

        return destroyed;
    }

}

