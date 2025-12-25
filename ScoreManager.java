import java.util.*;

/**
 * ScoreManager class - Manages player scores using HashMap.
 * Provides leaderboard functionality with sorting.
 * DSA Usage: HashMap for storing player scores, Sorting for leaderboard display.
 */
public class ScoreManager {
    private Map<String, Integer> scores;

    /**
     * Constructor to initialize the score map.
     */
    public ScoreManager() {
        scores = new HashMap<>();
    }

    /**
     * Increments the score for a player.
     * @param playerName Name of the player
     */
    public void incrementScore(String playerName) {
        scores.put(playerName, scores.getOrDefault(playerName, 0) + 1);
    }

    /**
     * Gets the score for a player.
     * @param playerName Name of the player
     * @return Score of the player
     */
    public int getScore(String playerName) {
        return scores.getOrDefault(playerName, 0);
    }

    /**
     * Gets the leaderboard as a sorted list of entries (score descending).
     * @return List of Map.Entry<String, Integer> sorted by score
     */
    public List<Map.Entry<String, Integer>> getLeaderboard() {
        List<Map.Entry<String, Integer>> list = new ArrayList<>(scores.entrySet());
        list.sort((a, b) -> b.getValue().compareTo(a.getValue())); // Sort descending by score
        return list;
    }

    /**
     * Resets all scores.
     */
    public void resetScores() {
        scores.clear();
    }
}
