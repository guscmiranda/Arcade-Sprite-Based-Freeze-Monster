package spriteframework.sprite;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import spriteframework.Commons;

public class PlayerXY extends Sprite{
    protected int width;
    protected int height;


    public PlayerXY() {
        loadImage();
        getImageDimensions();
        resetState();
    }

    protected void loadImage () {
        ImageIcon ii = new ImageIcon("images/player.png");
        width = ii.getImage().getWidth(null);
        height = ii.getImage().getHeight(null);
        setImage(ii.getImage());
    }

    public void act() {

        x += dx;
        y += dy;

        if (x <= 2) {
            x = 2;
        }

        if (x >= Commons.getBoardWidth() - imageWidth) {
            x = Commons.getBoardWidth() - imageWidth;
        }

        if (y <= 2) {
            y = 2;
        }

        if (y >= Commons.getBoardHeight() - imageHeight) {
            y = Commons.getBoardHeight() - imageHeight;
        }

    }

    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_LEFT) {
            dx = -2;
        }

        if (key == KeyEvent.VK_RIGHT) {
            dx = 2;
        }

        if (key == KeyEvent.VK_UP) {
            dy = -2;
        }

        if (key == KeyEvent.VK_DOWN) {
            dy = 2;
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

        if (key == KeyEvent.VK_UP) {
            dy = 0;
        }

        if (key == KeyEvent.VK_DOWN) {
            dy = 0;
        }

    }

    private void resetState() {
        setX(Commons.INIT_PLAYER_X);
        setY(Commons.INIT_PLAYER_Y);
    }
}