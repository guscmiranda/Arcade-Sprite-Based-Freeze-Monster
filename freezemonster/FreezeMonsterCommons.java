/*package freezemonster;

public interface Commons extends spriteframework.Commons{

    int BOMB_HEIGHT = 5;

    int MONSTER_HEIGHT = 60;
    int MONSTER_WIDTH = 45;
    int MONSTER_INIT_X = 150;
    int MONSTER_INIT_Y = 5;

    int NUMBER_OF_MONSTERS_TO_DESTROY = 9;
    int CHANCE = 5;
    int PLAYER_WIDTH = 45;
    int PLAYER_HEIGHT = 60;

    int RAY_SPEED = 4;
    int GOSMA_SPEED = 5;
    int MONSTER_MS = 1;
    int PLAYER_MS = 2;
}*/

package freezemonster;


import spriteframework.Commons;

import java.awt.*;

public class FreezeMonsterCommons extends Commons {

    private static final FreezeMonsterCommons instance = new FreezeMonsterCommons();

    // Parâmetros específicos do Freeze Monster
    public static final int BOMB_HEIGHT = 5;
    public static final int MONSTER_HEIGHT = 75;
    public static final int MONSTER_WIDTH = 60;
    public static final int MONSTER_INIT_X = 150;
    public static final int MONSTER_INIT_Y = 5;
    public static final int NUMBER_OF_MONSTERS_TO_DESTROY = 9;
    public static final int CHANCE = 3;
    public static final int PLAYER_WIDTH = 60;
    public static final int PLAYER_HEIGHT = 75;
    public static final int RAY_SPEED = 4;
    public static final int GOSMA_SPEED = 1;
    public static final int MONSTER_MS = 1;

    public FreezeMonsterCommons() {
        super(865, 724, "images/arena.png", new Color(0,0,0,0)); // Tamanho da janela específico do Freeze Monster
    }



    /*public static FreezeMonsterCommons getInstance() {
        return instance;
    }*/
}


