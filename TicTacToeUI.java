import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Map;

/**
 * TicTacToeUI class - Main GUI class using Java Swing.
 * Handles all UI components, game logic, and user interactions.
 */
public class TicTacToeUI extends JFrame {
    private GameBoard gameBoard;
    private UndoStack undoStack;
    private ScoreManager scoreManager;
    private Player player1, player2;
    private Player currentPlayer;
    private JButton[][] buttons;
    private JLabel statusLabel;
    private JLabel scoreboardLabel;
    private JButton undoButton;
    private JButton restartButton;
    private boolean gameOver;

    // Color constants for modern dark theme
    private static final Color BG_COLOR = new Color(30, 30, 30);
    private static final Color PANEL_BG = new Color(45, 45, 45);
    private static final Color BUTTON_BG = new Color(60, 60, 60);
    private static final Color BUTTON_HOVER = new Color(80, 80, 80);
    private static final Color TEXT_COLOR = Color.WHITE;
    private static final Color ACCENT_COLOR = new Color(100, 200, 255);
    private static final Color WIN_HIGHLIGHT = new Color(100, 255, 100);
    private static final Color X_COLOR = new Color(255, 100, 100);
    private static final Color O_COLOR = new Color(100, 255, 255);

    /**
     * Constructor to set up the GUI and initialize game components.
     */
    public TicTacToeUI() {
        gameBoard = new GameBoard();
        undoStack = new UndoStack();
        scoreManager = new ScoreManager();
        gameOver = false;

        // Get player names
        String name1 = JOptionPane.showInputDialog(this, "Enter Player 1 name (X):");
        if (name1 == null || name1.trim().isEmpty()) name1 = "Player 1";
        String name2 = JOptionPane.showInputDialog(this, "Enter Player 2 name (O):");
        if (name2 == null || name2.trim().isEmpty()) name2 = "Player 2";

        player1 = new Player(name1, 'X');
        player2 = new Player(name2, 'O');
        currentPlayer = player1;

        initializeUI();
        updateUI();
    }

    /**
     * Initializes the UI components.
     */
    private void initializeUI() {
        setTitle("Tic Tac Toe – DSA Mini Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_COLOR);

        // Game board panel
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBackground(BG_COLOR);
        boardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        buttons = new JButton[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                final int row = i;
                final int col = j;
                buttons[row][col] = new JButton("");
                buttons[row][col].setFont(new Font("Segoe UI", Font.BOLD, 72));
                buttons[row][col].setBackground(BUTTON_BG);
                buttons[row][col].setForeground(TEXT_COLOR);
                buttons[row][col].setFocusPainted(false);
                buttons[row][col].setBorder(BorderFactory.createLineBorder(PANEL_BG, 2));
                buttons[row][col].setPreferredSize(new Dimension(120, 120));
                buttons[row][col].setOpaque(true);

                // Add hover effect
                buttons[row][col].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        if (buttons[row][col].getText().isEmpty() && !gameOver) {
                            buttons[row][col].setBackground(BUTTON_HOVER);
                        }
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        if (buttons[row][col].getText().isEmpty() && !gameOver) {
                            buttons[row][col].setBackground(BUTTON_BG);
                        }
                    }
                });

                buttons[row][col].addActionListener(e -> handleButtonClick(row, col));
                boardPanel.add(buttons[row][col]);
            }
        }

        // Control panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        controlPanel.setBackground(PANEL_BG);
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        undoButton = new JButton("Undo");
        undoButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        undoButton.setBackground(ACCENT_COLOR);
        undoButton.setForeground(Color.BLACK);
        undoButton.setFocusPainted(false);
        undoButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        undoButton.addActionListener(e -> handleUndo());
        restartButton = new JButton("Restart");
        restartButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        restartButton.setBackground(ACCENT_COLOR);
        restartButton.setForeground(Color.BLACK);
        restartButton.setFocusPainted(false);
        restartButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        restartButton.addActionListener(e -> handleRestart());
        controlPanel.add(undoButton);
        controlPanel.add(restartButton);

        // Status and scoreboard panel
        JPanel infoPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        infoPanel.setBackground(PANEL_BG);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        statusLabel = new JLabel("Turn: " + currentPlayer.getName() + " (" + currentPlayer.getSymbol() + ")", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        statusLabel.setForeground(TEXT_COLOR);
        scoreboardLabel = new JLabel(getScoreboardText(), SwingConstants.CENTER);
        scoreboardLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        scoreboardLabel.setForeground(TEXT_COLOR);
        infoPanel.add(statusLabel);
        infoPanel.add(scoreboardLabel);

        add(boardPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        add(infoPanel, BorderLayout.NORTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Handles button click on the game board.
     * @param row Row of the button
     * @param col Column of the button
     */
    private void handleButtonClick(int row, int col) {
        if (gameOver || !gameBoard.makeMove(row, col, currentPlayer.getSymbol())) {
            return;
        }

        undoStack.pushMove(new Move(row, col, currentPlayer.getSymbol()));
        buttons[row][col].setText(String.valueOf(currentPlayer.getSymbol()));
        buttons[row][col].setForeground(currentPlayer.getSymbol() == 'X' ? X_COLOR : O_COLOR);
        buttons[row][col].setBackground(BUTTON_BG); // Reset hover effect

        if (gameBoard.checkWin(currentPlayer.getSymbol())) {
            gameOver = true;
            highlightWinningButtons();
            scoreManager.incrementScore(currentPlayer.getName());
            statusLabel.setText(currentPlayer.getName() + " wins!");
            JOptionPane.showMessageDialog(this, currentPlayer.getName() + " wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
        } else if (gameBoard.isDraw()) {
            gameOver = true;
            statusLabel.setText("It's a draw!");
            JOptionPane.showMessageDialog(this, "It's a draw!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
        } else {
            switchPlayer();
        }

        updateUI();
    }

    /**
     * Handles undo button click.
     */
    private void handleUndo() {
        if (gameOver || undoStack.isEmpty()) {
            return;
        }

        Move lastMove = undoStack.popMove();
        gameBoard.undoMove(lastMove.getRow(), lastMove.getCol());
        buttons[lastMove.getRow()][lastMove.getCol()].setText("");
        switchPlayer();
        updateUI();
    }

    /**
     * Handles restart button click.
     */
    private void handleRestart() {
        gameBoard.resetBoard();
        undoStack.clear();
        gameOver = false;
        currentPlayer = player1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setBackground(BUTTON_BG);
                buttons[i][j].setForeground(TEXT_COLOR);
                buttons[i][j].setBorder(BorderFactory.createLineBorder(PANEL_BG, 2));
            }
        }
        updateUI();
    }

    /**
     * Switches the current player.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    /**
     * Updates the UI labels.
     */
    private void updateUI() {
        if (!gameOver) {
            statusLabel.setText("Turn: " + currentPlayer.getName() + " (" + currentPlayer.getSymbol() + ")");
        }
        scoreboardLabel.setText(getScoreboardText());
        undoButton.setEnabled(!undoStack.isEmpty() && !gameOver);
    }

    /**
     * Gets the scoreboard text.
     * @return Formatted scoreboard string
     */
    private String getScoreboardText() {
        List<Map.Entry<String, Integer>> leaderboard = scoreManager.getLeaderboard();
        StringBuilder sb = new StringBuilder("Scores: ");
        for (Map.Entry<String, Integer> entry : leaderboard) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append(" ");
        }
        return sb.toString().trim();
    }

    /**
     * Highlights the winning buttons.
     */
    private void highlightWinningButtons() {
        int[][] winningPositions = gameBoard.getWinningPositions(currentPlayer.getSymbol());
        if (winningPositions != null) {
            for (int[] pos : winningPositions) {
                buttons[pos[0]][pos[1]].setBackground(WIN_HIGHLIGHT);
                buttons[pos[0]][pos[1]].setBorder(BorderFactory.createLineBorder(Color.YELLOW, 3));
            }
        }
    }
}
