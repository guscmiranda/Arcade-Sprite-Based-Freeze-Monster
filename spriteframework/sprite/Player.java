package spriteframework.sprite;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import spriteframework.Commons;

public class Player extends Sprite{
    protected int width;


    public Player() {
        loadImage();
        getImageDimensions();
        resetState();
    }

    protected void loadImage () {
        ImageIcon ii = new ImageIcon("images/player.png");
        width = ii.getImage().getWidth(null);
        setImage(ii.getImage());
    }

    public void act() {

        x += dx;

        if (x <= 2) {
            x = 2;
        }

        if (x >= Commons.getBoardWidth() - (imageWidth/2) - Commons.BORDER_RIGHT) {
            x = Commons.getBoardWidth() - (imageWidth/2) - Commons.BORDER_RIGHT;
        }

    }

    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            super.direction = 1;
            dx = -Commons.PLAYER_MS;
        }

        if (key == KeyEvent.VK_RIGHT) {
            super.direction = 2;
            dx = Commons.PLAYER_MS;
        }

    }

    public void keyReleased(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            dx = 0;
        }

        if (key == KeyEvent.VK_RIGHT) {
            dx = 0;
        }

    }

    private void resetState() {
        setX(Commons.INIT_PLAYER_X);
        setY(Commons.INIT_PLAYER_Y);
    }
}