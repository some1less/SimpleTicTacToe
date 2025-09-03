public class GameJNI {

    native boolean start();
    native PlayerEnum[][] getBoardState();
    native boolean move(int row, int col);
    native PlayerEnum endWinner();

}
