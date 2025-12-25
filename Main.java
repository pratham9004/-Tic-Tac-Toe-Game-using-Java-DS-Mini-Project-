import javax.swing.SwingUtilities;

/**
 * Main class - Entry point of the Tic Tac Toe application.
 * Launches the GUI on the Event Dispatch Thread for thread safety.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeUI());
    }
}
