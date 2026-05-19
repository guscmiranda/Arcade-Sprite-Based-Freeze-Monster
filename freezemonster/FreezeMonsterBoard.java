package freezemonster;

import java.awt.*;

import java.awt.event.KeyEvent;
import java.util.Random;

import javax.swing.ImageIcon;

import spriteframework.AbstractBoard;
import spriteframework.sprite.BadSprite;
import spriteframework.sprite.Player;

import freezemonster.sprite.*;

import static freezemonster.FreezeMonsterCommons.*;


public class FreezeMonsterBoard extends AbstractBoard{
    private Ray shot;
    private int deaths = 0;
    private String explImg = "images/explosion.png";

    protected Player createPlayer(){
        return new Woody();
    }

    protected void createBadSprites() {  // create sprites
        int id = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Monster monster = new Monster(MONSTER_INIT_X + 50 * i,
                        MONSTER_INIT_Y + 50 * j, id);
                badSprites.add(monster);
                id++;
            }
        }
    }

    protected void createOtherSprites() {
        shot = new Ray();
    }

    private void drawShot(Graphics g) {

        if (shot.isVisible()) {
            g.drawImage(shot.getImage(), shot.getX(), shot.getY(), this);
        }
    }

    // Override
    protected void drawOtherSprites(Graphics g) {
        drawShot(g);
    }

    protected void processOtherSprites(Player player, KeyEvent e) {
        int x = player.getX();
        int y = player.getY();

        int key = e.getKeyCode();

        if (key == KeyEvent.VK_SPACE) {

            if (inGame) {

                if (!shot.isVisible()) { /// se o tiro já tiver saído da tela pode dar outro

                    shot = new Ray(x, y, player.direction);
                }
            }
        }
    }

//    private void gameOver(Graphics g) {
//
//        g.setColor(Color.black);
//        g.fillRect(0, 0, Commons.BOARD_WIDTH, Commons.BOARD_HEIGHT);
//
//        g.setColor(new Color(0, 32, 48));
//        g.fillRect(50, Commons.BOARD_WIDTH / 2 - 30, Commons.BOARD_WIDTH - 100, 50);
//        g.setColor(Color.white);
//        g.drawRect(50, Commons.BOARD_WIDTH / 2 - 30, Commons.BOARD_WIDTH - 100, 50);
//
//        Font small = new Font("Helvetica", Font.BOLD, 14);
//        FontMetrics fontMetrics = this.getFontMetrics(small);
//
//        g.setColor(Color.white);
//        g.setFont(small);
//        g.drawString(message, (Commons.BOARD_WIDTH - fontMetrics.stringWidth(message)) / 2,
//                Commons.BOARD_WIDTH / 2);
//    }

    protected void update() {

        if (deaths == NUMBER_OF_MONSTERS_TO_DESTROY) {
            inGame = false;
            timer.stop();
            message = "Game won!";
        }

        /// player
        for (Player player : players) {
            player.act();
        }

        /// shot
        if (shot.isVisible()) {
            for (BadSprite monster : badSprites) {
                if (!monster.isFreezing() && shot.isVisible()) {
                    if (hasCollision(shot, monster)) {
                        Monster imgMonster = (Monster)monster;
                        String frzImg = imgMonster.frozeImage;
                        ImageIcon ii = new ImageIcon(frzImg);
                        Image scaledImage = ii.getImage().getScaledInstance(MONSTER_WIDTH, MONSTER_HEIGHT, Image.SCALE_SMOOTH);
                        monster.setImage(scaledImage);
                        monster.setFreezing(true);
                        deaths++;
                        shot.die();
                    }
                }
            }
            if (outOfBounds(shot)) {
                shot.die();
            } else {
                shot.setX(shot.getX() + shot.getDx());
                shot.setY(shot.getY() + shot.getDy());
            }
        }

        /// movimentação e teste de colisão
        for (BadSprite monster : badSprites) {
            if (!monster.isFreezing()) {
                // update polimórfico pra cada mostro
                monster.update();

                Player player = players.getFirst();
                if (hasCollision(player, monster)) {
                    player.setDying(true);
                }
            }
        }

        /// bombs
        updateOtherSprites();
    }



    protected void updateOtherSprites() {
        Random generator = new Random();

        for (BadSprite monster : badSprites) {
            if(!monster.isFreezing()){

                int shotChance = generator.nextInt(15);
                Gosma bomb = ((Monster)monster).getBomb();

                if (shotChance == CHANCE && monster.isVisible() && bomb.isDestroyed()) {
                    bomb.setDestroyed(false);
                    bomb.setX(monster.getX());
                    bomb.setY(monster.getY());

                }
                Player player = players.getFirst();

                if (player.isVisible() && !bomb.isDestroyed()) {

                    if (hasCollision(bomb, player)) {
                        ImageIcon ii = new ImageIcon(explImg);
                        player.setImage(ii.getImage());
                        player.setDying(true);
                        bomb.setDestroyed(true);
                    }

                }

                if (!bomb.isDestroyed()) {
                    // Destroi se colidir com o ray
                    if(hasCollision(bomb, shot)){
                        bomb.setDestroyed(true);
                    }

                    bomb.setX(bomb.getX() + bomb.getDx());
                    bomb.setY(bomb.getY() + bomb.getDy());

                    // Destroi se sair da tela
                    if (outOfBounds(bomb)) {
                        bomb.setDestroyed(true);
                    }
                }
            } else{
                Gosma bomb = ((Monster) monster).getBomb();
                if (!bomb.isDestroyed()) {
                    bomb.setDestroyed(true);
                }
            }
        }
    }


}


