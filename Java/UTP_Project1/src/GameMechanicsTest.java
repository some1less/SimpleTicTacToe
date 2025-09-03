import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameMechanicsTest {

    private static int GRID_SIZE = 5;
    private GameJNI gameJNI = new GameJNI();;

    @BeforeAll
    public static void beforeAllMethod(){
        System.loadLibrary("UTP_Project");

    }

    @BeforeEach
    public void setup(){
        gameJNI.start();
    }

    @Test
    public void boardInitialization(){

        PlayerEnum[][] board = gameJNI.getBoardState();

        assertEquals(GRID_SIZE, board.length, "Board has to have " + GRID_SIZE + " rows");

        for (int row = 0; row < GRID_SIZE; row++){
            assertEquals(GRID_SIZE,board[row].length,"Row " + row + " has to have " + GRID_SIZE + " columns");
            for (int col = 0; col < GRID_SIZE; col++){
                assertEquals(PlayerEnum.NONE, board[row][col], "Cell [" + row + ", " + col + "] has to be NONE");
            }
        }
    }

    @Test
    public void playerSequentialMoves(){
        assertTrue(gameJNI.move(1, 1), "Player 1 move has to be valid.");
        assertTrue(gameJNI.move(0, 0), "Player 2 move has to be valid.");
        assertTrue(gameJNI.move(2, 2), "Player 1 move has to be valid.");
        assertTrue(gameJNI.move(0, 1), "Player 2 move has to be valid.");

        PlayerEnum[][] board = gameJNI.getBoardState();
        assertEquals(PlayerEnum.PLAYER1, board[1][1], "Cell (1,1) has to be occupied by p1.");
        assertEquals(PlayerEnum.PLAYER2, board[0][0], "Cell (0,0) has to be occupied by p2.");
        assertEquals(PlayerEnum.PLAYER1, board[2][2], "Cell (2,2) has to be occupied by p1.");
        assertEquals(PlayerEnum.PLAYER2, board[0][1], "Cell (0,1) has to be occupied by p2.");
    }

    @Test
    public void occupiedCell(){
        assertTrue(gameJNI.move(4,4),"Player 1 move should be valid");
        assertFalse(gameJNI.move(4,4), "Player 2 cannot move to occupied cell");
        assertFalse(gameJNI.move(4,4), "Player 1 cannot occupy already occupied cell again");

        PlayerEnum[][] board = gameJNI.getBoardState();
        assertEquals(PlayerEnum.PLAYER1, board[4][4], "Cell (4,4) is under player 1 occupation");
    }

    @Test
    public void cannotCapturePlayersCell(){
        assertTrue(gameJNI.move(2, 2), "Player 1 move has to be valid.");
        assertTrue(gameJNI.move(1, 1), "Player 2 move has to be valid.");
        assertFalse(gameJNI.move(1, 1),
                "Player 1 should not be able to move to a cell occupied by player 2");

        PlayerEnum[][] board = gameJNI.getBoardState();
        assertEquals(PlayerEnum.PLAYER2, board[1][1], "Cell (1,1) should remain occupied by player 2");
    }

    @Test
    public void verticalWinPlayerOne() {
        assertTrue(gameJNI.move(0, 1)); // player1 first
        assertTrue(gameJNI.move(0, 0)); // player2
        assertTrue(gameJNI.move(1, 1)); // player1
        assertTrue(gameJNI.move(1, 0)); // player2
        assertTrue(gameJNI.move(2, 1)); // player1 -- winner

        assertAll("Vertical win checking in column 1",
                () -> assertEquals(PlayerEnum.PLAYER1, gameJNI.endWinner(),
                        "Player 1 has to win by vertical line in column 1"),
                () -> {
                    PlayerEnum[][] board = gameJNI.getBoardState();
                    assertEquals(PlayerEnum.PLAYER1, board[0][1], "Cell (0,1) occupied by p1");
                    assertEquals(PlayerEnum.PLAYER1, board[1][1], "Cell (1,1) occupied by p1");
                    assertEquals(PlayerEnum.PLAYER1, board[2][1], "Cell (2,1) occupied by p1");
                }
        );
    }

    @Test
    public void verticalWinPlayerTwo() {
        assertTrue(gameJNI.move(0, 0)); // p1
        assertTrue(gameJNI.move(0, 1)); // p2
        assertTrue(gameJNI.move(1, 0)); //
        assertTrue(gameJNI.move(1, 1)); //
        assertTrue(gameJNI.move(2, 2)); //
        assertTrue(gameJNI.move(2, 1)); // p2 - wins

        assertAll("Vertical win checking in column 1",
                () -> assertEquals(PlayerEnum.PLAYER2, gameJNI.endWinner(),
                        "Player 2 has to win by vertical line in column 1"),
                () -> {
                    PlayerEnum[][] board = gameJNI.getBoardState();
                    assertEquals(PlayerEnum.PLAYER2, board[0][1], "Cell (0,1) occupied by p2");
                    assertEquals(PlayerEnum.PLAYER2, board[1][1], "Cell (1,1) occupied by p2");
                    assertEquals(PlayerEnum.PLAYER2, board[2][1], "Cell (2,1) occupied by p2");
                }
        );
    }

    @Test
    public void horizontalWinPlayerOne(){
        assertTrue(gameJNI.move(1, 0)); // p1
        assertTrue(gameJNI.move(0, 0)); // p2
        assertTrue(gameJNI.move(1, 1)); //
        assertTrue(gameJNI.move(0, 1)); //
        assertTrue(gameJNI.move(1, 2)); // p1 - wins

        assertAll("Horizontal win checking in row 1",
                () -> assertEquals(PlayerEnum.PLAYER1, gameJNI.endWinner(),
                        "Player 1 has to win by horizontal line in row 1"),
                () -> {
                    PlayerEnum[][] board = gameJNI.getBoardState();
                    assertEquals(PlayerEnum.PLAYER1, board[1][0], "Cell (1,0) occupied by p1");
                    assertEquals(PlayerEnum.PLAYER1, board[1][1], "Cell (1,1) occupied by p1");
                    assertEquals(PlayerEnum.PLAYER1, board[1][2], "Cell (1,2) occupied by p1");
                }
        );

    }

    @Test
    public void horizontalWinPlayerTwo(){
        assertTrue(gameJNI.move(0, 0)); // p1
        assertTrue(gameJNI.move(1, 0)); // p2
        assertTrue(gameJNI.move(0, 1)); //
        assertTrue(gameJNI.move(1, 1)); //
        assertTrue(gameJNI.move(2, 2)); //
        assertTrue(gameJNI.move(1,2)); // p2 - wins

        assertAll("Horizontal win checking in row 1",
                () -> assertEquals(PlayerEnum.PLAYER2, gameJNI.endWinner(),
                        "Player 2 has to win by horizontal line in row 1"),
                () -> {
                    PlayerEnum[][] board = gameJNI.getBoardState();
                    assertEquals(PlayerEnum.PLAYER2, board[1][0], "Cell (1,0) occupied by p2");
                    assertEquals(PlayerEnum.PLAYER2, board[1][1], "Cell (1,1) occupied by p2");
                    assertEquals(PlayerEnum.PLAYER2, board[1][2], "Cell (1,2) occupied by p2");
                }
        );
    }

    @Test
    public void diagonalWinPlayerOne(){
        assertTrue(gameJNI.move(2, 0)); // p1         |O|O| | | |
        assertTrue(gameJNI.move(0, 0)); // p2         | | | | | |
        assertTrue(gameJNI.move(3, 1)); //            |X| | | | |
        assertTrue(gameJNI.move(0, 1)); //            | |X| | | |
        assertTrue(gameJNI.move(4, 2)); // p1 - wins  | | |X| | |

        assertAll("Diagonal left-to-right win checking",
                () -> assertEquals(PlayerEnum.PLAYER1, gameJNI.endWinner(),
                        "Player 1 has to win by diagonal left-to-right line"),
                () -> {
                    PlayerEnum[][] board = gameJNI.getBoardState();
                    assertEquals(PlayerEnum.PLAYER1, board[3][1], "Cell (3,1) occupied by p1");
                    assertEquals(PlayerEnum.PLAYER1, board[2][0], "Cell (2,0) occupied by p1");
                    assertEquals(PlayerEnum.PLAYER1, board[4][2], "Cell (4,2) occupied by p1");
                }
        );

    }

    @Test
    public void diagonalWinPlayerTwo(){
        assertTrue(gameJNI.move(0, 0)); // p1         |X|X|O| | |
        assertTrue(gameJNI.move(0, 2)); // p2         |X|O| | | |
        assertTrue(gameJNI.move(0, 1)); //            |O| | | | |
        assertTrue(gameJNI.move(1, 1)); //            | | | | | |
        assertTrue(gameJNI.move(1, 0)); //            | | | | | |
        assertTrue(gameJNI.move(2,0)); // player 2 wins

        assertAll("Diagonal right-to-left win checking",
                () -> assertEquals(PlayerEnum.PLAYER2, gameJNI.endWinner(),
                        "Player 2 has to win by diagonal right-to-left line"),
                () -> {
                    PlayerEnum[][] board = gameJNI.getBoardState();
                    assertEquals(PlayerEnum.PLAYER2, board[0][2], "Cell (0,2) occupied by p2");
                    assertEquals(PlayerEnum.PLAYER2, board[1][1], "Cell (1,1) occupied by p2");
                    assertEquals(PlayerEnum.PLAYER2, board[2][0], "Cell (2,0) occupied by p2");
                }
        );

    }

    @Test
    public void drawAppearance(){
        assertTrue(gameJNI.move(0, 0)); // p1
        assertTrue(gameJNI.move(0, 1)); // p2
        assertTrue(gameJNI.move(0, 2)); // p1
        assertTrue(gameJNI.move(0, 3)); // p2
        assertTrue(gameJNI.move(0, 4)); // p1

        assertTrue(gameJNI.move(2, 0)); // p2
        assertTrue(gameJNI.move(2, 1)); // p1
        assertTrue(gameJNI.move(2, 2)); // p2
        assertTrue(gameJNI.move(2, 3)); // p1
        assertTrue(gameJNI.move(2, 4)); // p2

        assertTrue(gameJNI.move(1, 0)); // p1       |X|O|X|O|X|
        assertTrue(gameJNI.move(1, 1)); // p2       |X|O|X|O|X|
        assertTrue(gameJNI.move(1, 2)); // p1       |O|X|O|X|O|
        assertTrue(gameJNI.move(1, 3)); // p2       |O|X|O|X|O|
        assertTrue(gameJNI.move(1, 4)); // p1       |X|O|X|O|X|

        assertTrue(gameJNI.move(3, 0)); // p2
        assertTrue(gameJNI.move(3, 1)); // p1
        assertTrue(gameJNI.move(3, 2)); // p2
        assertTrue(gameJNI.move(3, 3)); // p1
        assertTrue(gameJNI.move(3, 4)); // p2

        assertTrue(gameJNI.move(4, 0)); // p1
        assertTrue(gameJNI.move(4, 1)); // p2
        assertTrue(gameJNI.move(4, 2)); // p1
        assertTrue(gameJNI.move(4, 3)); // p2
        assertTrue(gameJNI.move(4, 4)); // p1

        // the board is completely filled with no winning line

        PlayerEnum winner = gameJNI.endWinner();
        assertEquals(PlayerEnum.DRAW, winner, "The game should end in a draw.");
    }

}