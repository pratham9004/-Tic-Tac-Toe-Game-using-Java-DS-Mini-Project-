/**
 * Player class - Represents a player in the Tic Tac Toe game.
 * Stores the player's name and symbol (X or O).
 */
public class Player {
    private String name;
    private char symbol;

    /**
     * Constructor to initialize player with name and symbol.
     * @param name Player's name
     * @param symbol Player's symbol ('X' or 'O')
     */
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    /**
     * Gets the player's name.
     * @return Player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the player's symbol.
     * @return Player's symbol
     */
    public char getSymbol() {
        return symbol;
    }
}
