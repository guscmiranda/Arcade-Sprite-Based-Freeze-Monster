package freezemonster.sprite;

import java.awt.*;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.ImageIcon;

import freezemonster.FreezeMonsterBoard;

import freezemonster.FreezeMonsterCommons;
import spriteframework.Commons;
import spriteframework.sprite.BadSprite;
import spriteframework.sprite.BadnessBoxSprite;

import static freezemonster.FreezeMonsterCommons.*;
import static spriteframework.Commons.BOARD_BOTTOM;
import static spriteframework.Commons.BORDER_LEFT;


/// é o alien
public class Monster extends BadnessBoxSprite {

    private int dx, dy; // direção de movimento
    private Random random = new Random();
    private Gosma bomb;
    public String frozeImage;

    // cada alien tem SUA bomba que quando é destruída pode ser reutilizada,
    // por isso lança uma única por vez


    public Monster(int x, int y, int id) {
        initBomber(x, y, id);
        generateRandomDirection(); // direção inicial aleatória
    }


/// ADICIONEI PRA ATUALIZAR DIREÇÃO
    private void generateRandomDirection() {
        // dx e dy serão -1, 0 ou 1, evitando ficar parado
        do {
            dx = random.nextInt(3) - 1;
            dy = random.nextInt(3) - 1;
        } while (dx == 0 && dy == 0);

        // Atualiza a direção com base no movimento
        if (dx == -1) {
            direction = 1; // esquerda
        } else if (dx == 1) {
            direction = 2; // direita
        } else if (dy == -1) {
            direction = 3; // cima
        } else if (dy == 1) {
            direction = 4; // baixo
        }
    }


    private void initBomber(int x, int y, int id) {
        this.x = x;
        this.y = y;

        bomb = new Gosma(x, y, this.direction);

        String alienImg = "images/monster" + id + ".png";
        this.frozeImage = "images/monster" + id + "bg.png";
        ImageIcon ii = new ImageIcon(alienImg);
        Image scaledImage = ii.getImage().getScaledInstance(MONSTER_WIDTH, MONSTER_HEIGHT, Image.SCALE_SMOOTH);
        setImage(scaledImage);

        imageWidth = MONSTER_WIDTH;
        imageHeight = MONSTER_HEIGHT;
    }

    public Gosma getBomb() {
        return bomb;
    }

    @Override
    public LinkedList<BadSprite> getBadnesses() {
        LinkedList<BadSprite> aBomb = new LinkedList<BadSprite>();
        aBomb.add(bomb);
        return aBomb;
    }

    @Override
    public void update() {

        // Rebate nos limites da tela
        if (x < BORDER_LEFT || x > FreezeMonsterCommons.getBoardWidth() - MONSTER_WIDTH) {
            dx = -dx;
        }

        // Verifica colisão com o chão
        if (y <= 0 ||y >=  FreezeMonsterCommons.getBoardHeight() - MONSTER_HEIGHT - BOARD_BOTTOM) {
            dy = -dy;  // Inverte a direção vertical (quicar)
        }

        x += dx* MONSTER_MS;
        y += dy* MONSTER_MS;

        if (random.nextInt(500) < 2) {
            generateRandomDirection();
        }

        // Se a bomba estiver destruída, cria uma nova com a direção atual
        if (bomb.isDestroyed()) {
            bomb = new Gosma(x, y, direction);
        }


    }
}