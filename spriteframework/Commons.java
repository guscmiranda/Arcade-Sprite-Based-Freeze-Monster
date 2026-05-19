package spriteframework;

import java.awt.*;

public abstract class Commons {

    private static int boardWidth;
    private static int boardHeight;
    private static String background;
    private static Color lineColor;
    public static final int GROUND = 290;
    public static final int BOARD_BOTTOM = 40;
    public static final int BORDER_RIGHT = 30;
    public static final int BORDER_LEFT = 5;
    public static final int INIT_PLAYER_X = 310;
    public static final int INIT_PLAYER_Y = 280;
    public static final int DELAY = 17;
    public static final int PLAYER_MS = 1;

    public Commons(int boardWidth, int boardHeight, String bgLink, Color lineColor) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        this.background = bgLink;
        this.lineColor = lineColor;
    }

    public static int getBoardWidth() {
        return boardWidth;
    }

    public static int getBoardHeight() {
        return boardHeight;
    }

    public static String getBackground() {
        return background;
    }

    public static void setBackground(String background) {
        Commons.background = background;
    }

    public static Color getLineColor() {
        return lineColor;
    }

    public static void setLineColor(Color lineColor) {
        Commons.lineColor = lineColor;
    }

    public void setBoardWidth(int boardWidth) {
        this.boardWidth = boardWidth;
    }

    public void setBoardHeight(int boardHeight) {
        this.boardHeight = boardHeight;
    }

}

