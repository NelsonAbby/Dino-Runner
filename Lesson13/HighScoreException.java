// Custom exception class for high-score errors.
public class HighScoreException extends Exception {

    // Constructor that accepts an error message.
    public HighScoreException(String message) {
        super(message);
    }

    // Constructor that accepts an error message and original error.
    public HighScoreException(String message, Throwable cause) {
        super(message, cause);
    }
}
