import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Start the game application
        SwingUtilities.invokeLater(() -> {
            new GameWindow();
        });

    }
}
