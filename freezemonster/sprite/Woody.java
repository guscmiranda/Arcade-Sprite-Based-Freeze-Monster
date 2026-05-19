package freezemonster.sprite;

import freezemonster.FreezeMonsterCommons;
import spriteframework.sprite.Player;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

import static freezemonster.FreezeMonsterCommons.*;
import static spriteframework.Commons.BOARD_BOTTOM;

public class Woody extends Player {

    private int dy;

    public Woody() {
        loadImage();
        resetState();
    }

    protected void loadImage () {
        ImageIcon ii = new ImageIcon("images/woody.png");
        Image scaledImage = ii.getImage().getScaledInstance(PLAYER_WIDTH, PLAYER_HEIGHT, Image.SCALE_SMOOTH);
        setImage(scaledImage);

        imageWidth = PLAYER_WIDTH;
        imageHeight = PLAYER_HEIGHT;
    }

    public void act() {
        super.act();
        y += dy;

        if (y <= 2) {
            y = 2;
        }

        if (y >=  FreezeMonsterCommons.getBoardHeight() - imageHeight - BOARD_BOTTOM) {
            y =  FreezeMonsterCommons.getBoardHeight() - imageHeight - BOARD_BOTTOM;
        }
    }

    public void keyPressed(KeyEvent e) {
        super.keyPressed(e);

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_UP) {
            dy = -PLAYER_MS;
            super.direction = 3;
        }

        if (key == KeyEvent.VK_DOWN) {
            dy = PLAYER_MS;
            super.direction = 4;
        }
    }

    public void keyReleased(KeyEvent e) {
        super.keyReleased(e);
        int key = e.getKeyCode();

        if (key == KeyEvent.VK_UP) {
            super.direction = 3;
            dy = 0;
        }

        if (key == KeyEvent.VK_DOWN) {
            super.direction = 4;
            dy = 0;
        }

    }

    private void resetState() {
        setX(INIT_PLAYER_X);
        setY(INIT_PLAYER_Y);
    }
}

