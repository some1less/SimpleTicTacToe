import javax.swing.*;

public class GameWindow extends JFrame {

    public GameWindow(){

        setTitle("The simplest Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        GamePanel panel = new GamePanel();
        add(panel);
        pack();
        setLocationRelativeTo(null);

    }
}
