
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class HighScoreManager {

    private final String fileName = "highscore.txt";

    // Read the saved high score from a file.
    // Throws our custom exception if the file contains invalid data
    // or cannot be read.
    public int loadHighScore() throws HighScoreException {

        File file = new File(fileName);

        // If no high-score file exists yet, start with 0.
        if (!file.exists()) {
            return 0;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line = reader.readLine();

            if (line == null || line.trim().isEmpty()) {
                throw new HighScoreException(
                    "The high-score file is empty."
                );
            }

            int highScore = Integer.parseInt(line.trim());

            if (highScore < 0) {
                throw new HighScoreException(
                    "The high score cannot be negative."
                );
            }

            return highScore;

        } catch (NumberFormatException e) {

            throw new HighScoreException(
                "The high-score file contains invalid data.", e
            );

        } catch (IOException e) {

            throw new HighScoreException(
                "Could not read the high-score file.", e
            );
        }
    }

    // Write a new high score to the file.
    // Throws our custom exception if the score is invalid
    // or the file cannot be written.
    public void saveHighScore(int score) throws HighScoreException {

        if (score < 0) {
            throw new HighScoreException(
                "Cannot save a negative high score."
            );
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName))) {

            writer.write(String.valueOf(score));

        } catch (IOException e) {

            throw new HighScoreException(
                "Could not save the high-score file.", e
            );
        }
    }
}
