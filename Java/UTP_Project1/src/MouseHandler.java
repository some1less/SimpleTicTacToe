import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseHandler extends MouseAdapter {
    private GameJNI gameJNI;
    private GamePanel gamePanel;

    public MouseHandler(GameJNI gameJNI, GamePanel gamePanel) {
        this.gameJNI = gameJNI;
        this.gamePanel = gamePanel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int col = e.getX() / GamePanel.CELL_SIZE;
        int row = e.getY() / GamePanel.CELL_SIZE;

        if (row >= 0 && row < GamePanel.GRID_SIZE && col >= 0 && col < GamePanel.GRID_SIZE) {
            gamePanel.setSelectorRow(row);
            gamePanel.setSelectorCol(col);

            success(col, row, gameJNI, gamePanel);

            gamePanel.repaint();
        }
    }

    public static boolean success(int col, int row, GameJNI gameJNI, GamePanel gamePanel) {
        boolean success = gameJNI.move(row, col);

        if (success) {
            gamePanel.repaint();

            gamePanel.updateBoardState(); // Update the board state

            PlayerEnum winner = gameJNI.endWinner();
            if (winner != PlayerEnum.NONE) {

                gamePanel.handleGameOver(winner);
            }
        } else {
            System.out.println("Cell already occupied. Choose another cell.");
        }
        return success;
    }
}
