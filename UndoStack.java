import java.util.ArrayList;
import java.util.Stack;

/**
 * UndoStack class - Manages undo functionality using Stack data structure.
 * Also maintains a full move history using ArrayList.
 * DSA Usage: Stack for LIFO undo operations, ArrayList for complete move history.
 */
public class UndoStack {
    private Stack<Move> undoStack;
    private ArrayList<Move> moveHistory;

    /**
     * Constructor to initialize the undo stack and move history.
     */
    public UndoStack() {
        undoStack = new Stack<>();
        moveHistory = new ArrayList<>();
    }

    /**
     * Pushes a move onto the undo stack and adds to history.
     * @param move The move to push
     */
    public void pushMove(Move move) {
        undoStack.push(move);
        moveHistory.add(move);
    }

    /**
     * Pops the last move from the undo stack.
     * @return The last move, or null if stack is empty
     */
    public Move popMove() {
        if (!undoStack.isEmpty()) {
            Move move = undoStack.pop();
            moveHistory.remove(moveHistory.size() - 1); // Remove from history as well
            return move;
        }
        return null;
    }

    /**
     * Checks if the undo stack is empty.
     * @return True if empty, false otherwise
     */
    public boolean isEmpty() {
        return undoStack.isEmpty();
    }

    /**
     * Clears the undo stack and move history.
     */
    public void clear() {
        undoStack.clear();
        moveHistory.clear();
    }

    /**
     * Gets the full move history.
     * @return ArrayList of all moves
     */
    public ArrayList<Move> getMoveHistory() {
        return new ArrayList<>(moveHistory); // Return a copy
    }
}
