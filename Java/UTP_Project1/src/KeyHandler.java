import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyHandler extends KeyAdapter {
    private GameJNI gameJNI;
    private GamePanel gamePanel;

    public KeyHandler(GameJNI gameJNI, GamePanel gamePanel) {
        this.gameJNI = gameJNI;
        this.gamePanel = gamePanel;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();

        switch (keyCode) {
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                moveSelector(-1, 0);
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                moveSelector(1, 0);
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                moveSelector(0, -1);
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                moveSelector(0, 1);
                break;

            case KeyEvent.VK_ENTER:
            case KeyEvent.VK_SPACE:
                placeMark();
                break;

            default:
                break;
        }

        gamePanel.repaint();
    }

    private void moveSelector(int rowDelta, int colDelta) {
        int newRow = gamePanel.getSelectorRow() + rowDelta;
        int newCol = gamePanel.getSelectorCol() + colDelta;

        if (newRow >= 0 && newRow < GamePanel.GRID_SIZE) {
            gamePanel.setSelectorRow(newRow);
        }
        if (newCol >= 0 && newCol < GamePanel.GRID_SIZE) {
            gamePanel.setSelectorCol(newCol);
        }
    }

    private void placeMark() {
        int row = gamePanel.getSelectorRow();
        int col = gamePanel.getSelectorCol();

        MouseHandler.success(col, row, gameJNI, gamePanel);
    }
}
