
import java.awt.*;
import javax.swing.*;

public class GameWindow extends JFrame {

    private GameManager gameManager;
    private GamePanel gamePanel;

    public GameWindow() {

        gameManager = new GameManager();

        setTitle("Dino Runner");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // JFrame Layout Manager requirement.
        setLayout(new BorderLayout());

        gamePanel = new GamePanel(gameManager);

        // Create the Start/Restart button.
        JButton startButton = new JButton("START / RESTART");
        startButton.setToolTipText("Start a new game or try again");

        startButton.addActionListener(e -> {
            gamePanel.startGame();
        });

        startButton.setFocusable(false);

        // JLabel Swing component requirement.
        JLabel instructionLabel = new JLabel(
            "Avoid the cacti and airplanes! Press SPACE to jump."
        );

        // Create the bottom control panel.
        JPanel controlPanel = new JPanel();
        controlPanel.add(startButton);
        controlPanel.add(instructionLabel);

        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
