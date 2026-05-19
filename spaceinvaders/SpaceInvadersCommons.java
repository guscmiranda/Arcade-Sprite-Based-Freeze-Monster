/*package spaceinvaders;


public interface Commons extends spriteframework.Commons{

    int BOMB_HEIGHT = 5;

    int ALIEN_HEIGHT = 12;
    int ALIEN_WIDTH = 12;
    int ALIEN_INIT_X = 150;
    int ALIEN_INIT_Y = 5;

    int GO_DOWN = 15;
    int NUMBER_OF_ALIENS_TO_DESTROY = 24;
    int CHANCE = 5;
    int PLAYER_WIDTH = 15;
    int PLAYER_HEIGHT = 10;
}*/

package spaceinvaders;

import spriteframework.Commons;

import java.awt.*;

public class SpaceInvadersCommons extends Commons {

    private static final SpaceInvadersCommons instance = new SpaceInvadersCommons();

    // Parâmetros específicos do Space Invaders
    public static final int BOMB_HEIGHT = 5;
    public static final int ALIEN_HEIGHT = 12;
    public static final int ALIEN_WIDTH = 12;
    public static final int ALIEN_INIT_X = 150;
    public static final int ALIEN_INIT_Y = 5;
    public static final int GO_DOWN = 15;
    public static final int NUMBER_OF_ALIENS_TO_DESTROY = 24;
    public static final int CHANCE = 5;
    public static final int PLAYER_WIDTH = 15;
    public static final int PLAYER_HEIGHT = 10;

    SpaceInvadersCommons() {
        super(358, 350, null, Color.GREEN); // Tamanho da janela específico do Space Invaders
    }
/*
    public static SpaceInvadersCommons getInstance() {
        return instance;
    }*/
}

