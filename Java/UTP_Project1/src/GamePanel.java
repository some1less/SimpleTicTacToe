import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Color;

public class GamePanel extends JPanel {

    public static final int GRID_SIZE = 5;   // Grid size (5x5)
    public static final int CELL_SIZE = 80;  // Size of each cell in pixels

    private PlayerEnum[][] board;
    private int selectorRow = 0;
    private int selectorCol = 0;
    private GameJNI gameJNI;

    public GamePanel() {
        setPreferredSize(new Dimension(GRID_SIZE * CELL_SIZE, GRID_SIZE * CELL_SIZE));
        setBackground(Color.WHITE);

        gameJNI = new GameJNI();

        board = new PlayerEnum[GRID_SIZE][GRID_SIZE];
        for (int y = 0; y < GRID_SIZE; y++) {
            for (int x = 0; x < GRID_SIZE; x++) {
                board[y][x] = PlayerEnum.NONE;
            }
        }

        KeyHandler keyHandler = new KeyHandler(gameJNI, this);
        setFocusable(true);
        addKeyListener(keyHandler);

        MouseHandler mouseHandler = new MouseHandler(gameJNI, this);
        addMouseListener(mouseHandler);

        startGame();
    }

    public void startGame() {
        gameJNI.start();

        for (int y = 0; y < GRID_SIZE; y++) {
            for (int x = 0; x < GRID_SIZE; x++) {
                board[y][x] = PlayerEnum.NONE;
            }
        }

        selectorRow = 0;
        selectorCol = 0;

        repaint();
    }

    public void updateBoardState() {
        board = gameJNI.getBoardState();
    }

    public void handleGameOver(PlayerEnum winner) {
        String message;
        if (winner == PlayerEnum.DRAW) {
            message = "The game is a draw!";
        } else {
            message = "Player " + winner.getVal() + " wins!";
        }

        JOptionPane.showMessageDialog(this, message);

        int response = JOptionPane.showConfirmDialog(this, "Do you want to play again?", "Game Over", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            startGame();
        } else {
            System.exit(0);
        }
    }

    public int getSelectorRow() {
        return selectorRow;
    }

    public void setSelectorRow(int selectorRow) {
        this.selectorRow = selectorRow;
    }

    public int getSelectorCol() {
        return selectorCol;
    }

    public void setSelectorCol(int selectorCol) {
        this.selectorCol = selectorCol;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawGrid(g);
        drawMarks(g);
        drawSelector(g);
    }

    private void drawGrid(Graphics g) {
        g.setColor(Color.BLACK);

        // Draw vertical lines
        for (int i = 1; i < GRID_SIZE; i++) {
            int x = i * CELL_SIZE;
            g.drawLine(x, 0, x, GRID_SIZE * CELL_SIZE);
        }

        // Draw horizontal lines
        for (int i = 1; i < GRID_SIZE; i++) {
            int y = i * CELL_SIZE;
            g.drawLine(0, y, GRID_SIZE * CELL_SIZE, y);
        }
    }

    private void drawMarks(Graphics g) {         // Draw X and O marks
        for (int y = 0; y < GRID_SIZE; y++) {
            for (int x = 0; x < GRID_SIZE; x++) {
                PlayerEnum player = board[y][x];
                if (player != PlayerEnum.NONE) {
                    drawMark(g, player, x, y);
                }
            }
        }
    }

    private void drawMark(Graphics g, PlayerEnum player, int x, int y) {
        // Draw X
        if (player == PlayerEnum.PLAYER1) {
            g.setColor(Color.RED);
            g.drawLine(x * CELL_SIZE + 10, y * CELL_SIZE + 10,
                    (x + 1) * CELL_SIZE - 10, (y + 1) * CELL_SIZE - 10);
            g.drawLine((x + 1) * CELL_SIZE - 10, y * CELL_SIZE + 10,
                    x * CELL_SIZE + 10, (y + 1) * CELL_SIZE - 10);
            // Draw O
        } else if (player == PlayerEnum.PLAYER2) {
            g.setColor(Color.BLUE);
            g.drawOval(x * CELL_SIZE + 10, y * CELL_SIZE + 10,
                    CELL_SIZE - 20, CELL_SIZE - 20);
        }
    }

    private void drawSelector(Graphics g) {
        int x = selectorCol * CELL_SIZE;
        int y = selectorRow * CELL_SIZE;

        g.setColor(new Color(0, 255, 0, 100));
        g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
    }
}
