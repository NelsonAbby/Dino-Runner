
public class GameManager {

    private boolean gameStarted;
    private boolean gameOver;
    private int score;

    public GameManager() {
        gameStarted = false;
        gameOver = false;
        score = 0;
    }

    // Start or restart the game
    public void startGame() {
        gameStarted = true;
        gameOver = false;
        score = 0;
    }

    // End the game
    public void endGame() {
        gameStarted = false;
        gameOver = true;
    }

    // Add points to the score
    public void addScore(int points) {
        score += points;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getScore() {
        return score;
    }
}
