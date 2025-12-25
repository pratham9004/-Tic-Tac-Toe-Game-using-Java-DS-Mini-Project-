/**
 * GameBoard class - Manages the Tic Tac Toe board using a 2D array.
 * Handles win and draw detection using linear search.
 * DSA Usage: 2D Array for board representation, Linear Search for win condition checking.
 */
public class GameBoard {
    private char[][] board;
    private static final int SIZE = 3;

    /**
     * Constructor to initialize the board with empty spaces.
     */
    public GameBoard() {
        board = new char[SIZE][SIZE];
        resetBoard();
    }

    /**
     * Resets the board to empty state.
     */
    public void resetBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Makes a move on the board if the position is valid and empty.
     * @param row Row index
     * @param col Column index
     * @param symbol Player symbol
     * @return True if move was successful, false otherwise
     */
    public boolean makeMove(int row, int col, char symbol) {
        if (row >= 0 && row < SIZE && col >= 0 && col < SIZE && board[row][col] == ' ') {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }

    /**
     * Undoes a move by clearing the position.
     * @param row Row index
     * @param col Column index
     */
    public void undoMove(int row, int col) {
        if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
            board[row][col] = ' ';
        }
    }

    /**
     * Checks for a win condition using linear search on rows, columns, and diagonals.
     * @param symbol Player symbol to check
     * @return True if the player has won, false otherwise
     */
    public boolean checkWin(char symbol) {
        // Check rows
        for (int i = 0; i < SIZE; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
        }
        // Check columns
        for (int j = 0; j < SIZE; j++) {
            if (board[0][j] == symbol && board[1][j] == symbol && board[2][j] == symbol) {
                return true;
            }
        }
        // Check diagonals
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }
        return false;
    }

    /**
     * Checks if the board is full (draw condition).
     * @return True if draw, false otherwise
     */
    public boolean isDraw() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Gets the symbol at a specific position.
     * @param row Row index
     * @param col Column index
     * @return Symbol at position, or ' ' if invalid
     */
    public char getSymbol(int row, int col) {
        if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
            return board[row][col];
        }
        return ' ';
    }

    /**
     * Gets the winning positions if there's a win.
     * @param symbol Player symbol
     * @return Array of int[] {row, col} for winning positions, or null if no win
     */
    public int[][] getWinningPositions(char symbol) {
        // Check rows
        for (int i = 0; i < SIZE; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return new int[][]{{i, 0}, {i, 1}, {i, 2}};
            }
        }
        // Check columns
        for (int j = 0; j < SIZE; j++) {
            if (board[0][j] == symbol && board[1][j] == symbol && board[2][j] == symbol) {
                return new int[][]{{0, j}, {1, j}, {2, j}};
            }
        }
        // Check diagonals
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return new int[][]{{0, 0}, {1, 1}, {2, 2}};
        }
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return new int[][]{{0, 2}, {1, 1}, {2, 0}};
        }
        return null;
    }
}
