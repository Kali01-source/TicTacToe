import javax.swing.*;
import java.awt.*;

public class UIManager {
    private static GameController gc;
    private static JButton[][] boardRepr;
    private static JFrame frame = new JFrame("TicTacToe");
    private static JPanel grid;

    public static void menuWindow() {
        frame = new JFrame("TicTacToe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 300);
        frame.setLayout(new BorderLayout());

        JPanel menupanel = new JPanel();
        menupanel.setLayout(new BoxLayout(menupanel, BoxLayout.Y_AXIS));

        JButton six = new JButton("6x6");
        JButton ten = new JButton("10x10");
        JButton fourteen = new JButton("14x14");
        JLabel title = new JLabel("Special TicTacToe");
        JLabel menutext = new JLabel("Choose the board size");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        six.setAlignmentX(Component.CENTER_ALIGNMENT);
        ten.setAlignmentX(Component.CENTER_ALIGNMENT);
        fourteen.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        menutext.setAlignmentX(Component.CENTER_ALIGNMENT);

        menupanel.add(Box.createVerticalGlue());
        menupanel.add(title);
        menupanel.add(Box.createVerticalStrut(20));
        menupanel.add(menutext);
        menupanel.add(Box.createVerticalStrut(10));
        menupanel.add(six);
        menupanel.add(Box.createVerticalStrut(10));
        menupanel.add(ten);
        menupanel.add(Box.createVerticalStrut(10));
        menupanel.add(fourteen);
        menupanel.add(Box.createVerticalGlue());

        six.addActionListener(e -> {
            gc = new GameController(6);
            frame.dispose();
            renderBoard();
        });
        ten.addActionListener(e -> {
            gc = new GameController(10);
            frame.dispose();
            renderBoard();
        });
        fourteen.addActionListener(e -> {
            gc = new GameController(14);
            frame.dispose();
            renderBoard();
        });

        frame.add(menupanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    public static void renderBoard() {
        Cell[][] cells = gc.getBoard().getCells();
        int rows = cells.length;
        int cols = cells[0].length;

        boardRepr = new JButton[rows][cols];
        grid = new JPanel(new GridLayout(rows, cols, 5, 5));

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                final int row = i;
                final int col = j;
                JButton btn = new JButton();
                boardRepr[i][j] = btn;
                btn.setFocusPainted(false);

                btn.addActionListener(e -> {
                    gc.playMove(row, col);
                    refreshButtons();
                });

                grid.add(btn);
            }
        }

        frame.getContentPane().removeAll();
        frame.add(grid, BorderLayout.CENTER);
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        refreshButtons();
    }

    private static void refreshButtons() {
        Cell[][] cells = gc.getBoard().getCells();

        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                JButton btn = boardRepr[i][j];
                switch (cells[i][j].getState()) {
                    case EMPTY -> {
                        btn.setText(" ");
                    }
                    case X -> {
                        btn.setText("X");
                    }
                    case O -> {
                        btn.setText("O");
                    }
                }
            }
        }

        grid.revalidate();
        grid.repaint();
    }

    public static void winDisplay(Cellstate winner) {
        frame.dispose();

        JFrame winFrame = new JFrame("Game Over");
        winFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        winFrame.setSize(400, 250);
        winFrame.setLayout(new BorderLayout());

        String message;
        if (winner == Cellstate.X) {
            message = "Player X wins!";
        } else if (winner == Cellstate.O) {
            message = "Player O wins!";
        } else {
            message = "It's a draw!";
        }

        JLabel label = new JLabel(message, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 28));

        JButton newGameButton = new JButton("New Game");
        newGameButton.setFont(new Font("Arial", Font.PLAIN, 18));
        newGameButton.setFocusPainted(false);
        newGameButton.setFocusable(false);

        newGameButton.addActionListener(e -> {
            winFrame.dispose();
            menuWindow();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(newGameButton);

        winFrame.add(label, BorderLayout.CENTER);
        winFrame.add(buttonPanel, BorderLayout.SOUTH);

        winFrame.setLocationRelativeTo(null);
        winFrame.setVisible(true);
    }
}
