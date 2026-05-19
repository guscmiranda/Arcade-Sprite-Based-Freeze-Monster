package freezemonster;

import java.awt.EventQueue;

import freezemonster.FreezeMonsterBoard;
import spaceinvaders.SpaceInvadersCommons;
import spriteframework.AbstractBoard;
import spriteframework.CommonsManager;
import spriteframework.MainFrame;

public class FreezeMonsterGame extends MainFrame {


    public FreezeMonsterGame () {
        super("Freeze Monster");
    }

    protected  AbstractBoard createBoard() {
        return new FreezeMonsterBoard();
    }

    public static void main(String[] args) {

        EventQueue.invokeLater(() -> {
            CommonsManager.setInstance(new FreezeMonsterCommons());
            new FreezeMonsterGame();
        });
    }

}
