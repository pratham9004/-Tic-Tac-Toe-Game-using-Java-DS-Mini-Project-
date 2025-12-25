/**
 * Move class - Represents a single move in the Tic Tac Toe game.
 * Stores the row, column, and the player who made the move.
 */
public class Move {
    private int row;
    private int col;
    private char playerSymbol;

    /**
     * Constructor to initialize a move with row, column, and player symbol.
     * @param row Row index (0-2)
     * @param col Column index (0-2)
     * @param playerSymbol Symbol of the player ('X' or 'O')
     */
    public Move(int row, int col, char playerSymbol) {
        this.row = row;
        this.col = col;
        this.playerSymbol = playerSymbol;
    }

    /**
     * Gets the row of the move.
     * @return Row index
     */
    public int getRow() {
        return row;
    }

    /**
     * Gets the column of the move.
     * @return Column index
     */
    public int getCol() {
        return col;
    }

    /**
     * Gets the player symbol of the move.
     * @return Player symbol
     */
    public char getPlayerSymbol() {
        return playerSymbol;
    }
}
