import javax.swing.*;
import java.awt.*;

public class TicTacToeViewer extends JFrame {
    // TODO: Complete this class
    // Reference to the backend game object
    private TicTacToe a;

    // Window size constants
    private final int WINDOW_WIDTH = 500;
    private final int WINDOW_HEIGHT = 500;

    // Size for X and O images
    private final int IMAGE_HEIGHT = 80;
    private final int IMAGE_WIDTH = 80;

    // Images for the game pieces
    private Image X;
    private Image O;

    // Constructor to set up game window
    public TicTacToeViewer(TicTacToe a) {
        this.a = a; // Store reference data

        // Basic window setup
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("The Board");
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.setVisible(true);

        // Load images from Resources folder
        X = new ImageIcon("Resources/X.png").getImage();
        O = new ImageIcon("Resources/O.png").getImage();
    }

    // Paint to be called whenever the window needs to be redrawn
    public void paint(Graphics g) {
        super.paint(g); // Clears the board before redrawing.

        // Get the current board from backend
        Square[][] board = a.getBoard();

        // Starting position and size for each square to update grid
        int startX = 100;
        int startY = 100;
        int size = 100;

        // Loop through each collum and row of grid
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col ++) {

                // Calculating screen position for X's and O's
                int x = startX + col * size;
                int y = startY + row * size;

                // Checking if the square is a winning combination
                if (!board[row][col].isEmpty() &&
                board[row][col].getMarker() != null &&
                board[row][col].toString() != null) {
                    if (board[row][col].isWinningSquare()) {
                        // If it IS a winning combination, paint it green.
                        g.setColor(Color.GREEN);
                        g.fillRect(x, y, size, size);
                    }
                }

                // Drawing the square boarder
                g.setColor(Color.BLACK);
                g.drawRect(x, y, size, size);

                // Drawing the correct image in each square
                if (board[row][col].getMarker().equals(TicTacToe.X_MARKER)) {
                    g.drawImage(X, x + 10, y+10, IMAGE_WIDTH, IMAGE_HEIGHT, this);
                }
                else if (board[row][col].getMarker().equals(TicTacToe.O_MARKER)) {
                    g.drawImage(O, x + 10, y + 10, IMAGE_WIDTH, IMAGE_WIDTH, this);
                }
            }
        }

        //Drawing custom labels (0, 1, 2, etc...)
        g.setColor(Color.red);
        g.setFont(new Font("Arial", Font.ITALIC, 20));
        g.drawString("0", 150, 80);
        g.drawString("1", 250, 80);
        g.drawString("2", 350, 80);

        g.drawString("0", 70, 150);
        g.drawString("1", 70, 250);
        g.drawString("2", 70, 350);

        // Display game results if the game is over
        if (a.getGameOver()) {
            if (a.checkTie()) {

                // Tie message
                g.setColor(Color.black);
                g.setFont(new Font("Arial", Font.BOLD, 40));
                g.drawString("It's a Tie!", 160, 440);
            } else {

                // Winning message
                g.setColor(Color.black);
                g.setFont(new Font("Arial", Font.BOLD, 40));
                g.drawString(a.getWinner() + " Wins!", 175, 440);
            }
        }
    }
}
