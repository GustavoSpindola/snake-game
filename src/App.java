import javax.swing.*;

public class App {

    public static void main(String[] args) {

        int boardWidth= 600;
        int boardHeight = boardWidth;

        SnakeGame snakeGame = new SnakeGame(boardWidth, boardHeight);

        JFrame frame = new JFrame();

        frame.setTitle("Snake Game");
        frame.add(snakeGame);
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        snakeGame.requestFocus();

    }
}
