
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Iterator;
import java.util.LinkedList;
import javax.swing.*;

public class GamePanel extends JPanel {

    private GameManager gameManager;
    private Dinosaur dinosaur;
    private Timer gameTimer;
    private HighScoreManager highScoreManager;
    private int highScore;

    // Game effects that implement the GameEffect interface
    private SoundEffect soundEffect;


    private LinkedList<Obstacle> obstacles;

    // Game tracking
    private int frameCount;
    private int currentObstacleSpeed;
    private int lastDifficultyScore;

    // Obstacle spawning
    private int obstacleSpawnTimer;
    private int nextSpawnTime;

    // Constructor
    public GamePanel(GameManager gameManager) {

        this.gameManager = gameManager;
        this.dinosaur = new Dinosaur();

        highScoreManager = new HighScoreManager();
        highScore = 0;

        // Load the previously saved high score.
        try {
            highScore = highScoreManager.loadHighScore();

            System.out.println("HIGH SCORE LOADED: " + highScore);

        } catch (HighScoreException e) {

            // Custom exception caught and handled without crashing the game.
            System.out.println("High-score loading error: " + e.getMessage());
        }

        soundEffect = new SoundEffect();

        obstacles = new LinkedList<>();

        frameCount = 0;
        currentObstacleSpeed = 6;
        lastDifficultyScore = 0;

        obstacleSpawnTimer = 0;
        nextSpawnTime = 150 + (int)(Math.random() * 90);

        setBackground(Color.WHITE);
        setFocusable(true);

        setupControls();

        // Game timer: approximately 60 updates per second
        gameTimer = new Timer(16, e -> {

            if (gameManager.isGameStarted()) {

                // Update dinosaur
                dinosaur.update();

                frameCount++;

                // Increase score once per second
                if (frameCount % 60 == 0) {

                    gameManager.addScore(1);

                }

                // Increase difficulty every 5 points
                if (gameManager.getScore() >= lastDifficultyScore + 5) {

                    lastDifficultyScore += 5;

                    // Increase obstacle speed
                    currentObstacleSpeed += 1;

                    // Increase speed of existing obstacles
                    for (Obstacle obstacle : obstacles) {
                        obstacle.setSpeed(currentObstacleSpeed);
                    }

                    System.out.println("DIFFICULTY INCREASED!");
                    System.out.println("OBSTACLE SPEED: " + currentObstacleSpeed);
                }

                // Spawn obstacles
                obstacleSpawnTimer++;

                if (obstacleSpawnTimer >= nextSpawnTime) {

                    obstacleSpawnTimer = 0;

                    // Create a random obstacle pattern
                    spawnObstaclePattern();

                    // Shorten spawn intervals as difficulty increases
                    int difficultyLevel = gameManager.getScore() / 5;

                    int minimumDelay = Math.max(35, 70 - difficultyLevel * 8);
                    int maximumDelay = Math.max(minimumDelay + 10, 110 - difficultyLevel * 10);

                    nextSpawnTime = minimumDelay +
                        (int)(Math.random() * (maximumDelay - minimumDelay + 1));
                }

                // Move and remove obstacles
                Iterator<Obstacle> iterator = obstacles.iterator();

                while (iterator.hasNext()) {

                    Obstacle obstacle = iterator.next();

                    obstacle.move();

                    if (obstacle.isOffScreen()) {
                        iterator.remove();
                    }
                }

                // Collision detection
                checkCollisions();

                repaint();
            }
        });
    }

    // Start or restart game
    public void startGame() {

        dinosaur.reset();

        obstacles.clear();

        frameCount = 0;

        currentObstacleSpeed = 6;
        lastDifficultyScore = 0;

        obstacleSpawnTimer = 0;
        nextSpawnTime = 70 + (int)(Math.random() * 41);

        gameManager.startGame();

        gameTimer.start();

        requestFocusInWindow();

        System.out.println("GAME TIMER STARTED!");

        repaint();
    }

    // Adds an obstacle using the current game speed
private void addObstacle(Obstacle obstacle) {
    obstacle.setSpeed(currentObstacleSpeed);
    obstacles.add(obstacle);
}

    // Creates a random cactus or airplane
private Obstacle createRandomObstacle(int x) {

    int choice = (int)(Math.random() * 100);

    Obstacle obstacle;

    if (choice < 70) {
        obstacle = new Cactus(x);
    } else {
        obstacle = new Airplane(x);
    }

    obstacle.setSpeed(currentObstacleSpeed);

    return obstacle;
}


// Creates different obstacle patterns
private void spawnObstaclePattern() {

    int patternChoice = (int)(Math.random() * 100);

    int startX = getWidth();

    // Early game: mostly individual obstacles
    if (gameManager.getScore() < 10) {

        if (patternChoice < 50) {

            // Pattern 1: Single obstacle
            addObstacle(createRandomObstacle(startX));
            System.out.println("SINGLE OBSTACLE 1!");

        } else if (patternChoice < 85) {

            // Pattern 2: Double cactus
            addObstacle(new Cactus(startX));

            Obstacle second = new Cactus(startX + 200);
            second.setSpeed(currentObstacleSpeed);
            addObstacle(second);

            System.out.println("DOUBLE CACTUS 1!");

        } else {

            // Pattern 3: Cactus followed by airplane
            addObstacle(new Cactus(startX));

            Obstacle second = new Airplane(startX + 180);
            second.setSpeed(currentObstacleSpeed);
            addObstacle(second);

            System.out.println("CACTUS + AIRPLANE 1!");
        }
    }

    // More complicated patterns as the score increases
    else {

        if (patternChoice < 10) {

            // Single obstacle
            addObstacle(createRandomObstacle(startX));
            System.out.println("SINGLE OBSTACLE 2!");

        } else if (patternChoice < 40) {

            // Double cactus
            addObstacle(new Cactus(startX));

            Obstacle second = new Cactus(startX + 50);
            second.setSpeed(currentObstacleSpeed);
            addObstacle(second);

            System.out.println("DOUBLE CACTUS 2!");

        } else if (patternChoice < 75) {

            // Cactus followed by airplane
            addObstacle(new Cactus(startX));

            Obstacle second = new Airplane(startX + 180);
            second.setSpeed(currentObstacleSpeed);
            addObstacle(second);

            System.out.println("CACTUS + AIRPLANE 2!");

        } else {

            // Triple obstacle pattern
            addObstacle(new Cactus(startX));

            addObstacle(createRandomObstacle(startX + 180));

            addObstacle(new Cactus(startX + 350));

            System.out.println("TRIPLE OBSTACLE!");
        }
    }
}

    // Collision detection
    private void checkCollisions() {

        for (Obstacle obstacle : obstacles) {

            if (dinosaur.getBounds().intersects(obstacle.getBounds())) {

                gameManager.endGame();
                checkHighScore();

                gameTimer.stop();

                System.out.println("GAME OVER!");

                break;
            }
        }
    }

    // Keyboard controls
    private void setupControls() {

        getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW).put(
            KeyStroke.getKeyStroke("pressed SPACE"),
            "jump"
        );

        getActionMap().put("jump", new AbstractAction() {

            @Override
            public void actionPerformed(ActionEvent e) {

                if (gameManager.isGameStarted()) {

                    dinosaur.jump();

                    // Activate sound when jumping
                    soundEffect.activate();

                    repaint();
                }
            }
        });
    }

    // Checks whether the player achieved a new high score.
    private void checkHighScore() {

        int currentScore = gameManager.getScore();

        if (currentScore > highScore) {

            try {

                highScoreManager.saveHighScore(currentScore);

                highScore = currentScore;

                System.out.println("NEW HIGH SCORE: " + highScore);

            } catch (HighScoreException e) {

                // Custom exception caught and handled without crashing the game.
                System.out.println("High-score saving error: " + e.getMessage());
            }
        }
    }

    // Draw game
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Ground
        g.setColor(Color.GRAY);
        g.drawLine(0, 350, getWidth(), 350);

        // Dinosaur
        dinosaur.draw(g);

        // Obstacles
        for (Obstacle obstacle : obstacles) {
            obstacle.draw(g);
        }

        // Title
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("DINO RUNNER", 300, 80);

        // Score
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        g.drawString(
            "Score: " + gameManager.getScore(),
            20,
            30
        );

        //High Score
        g.drawString("High Score: " + highScore, 20, 55);

        // Game instructions and Game Over screen
        if (gameManager.isGameStarted()) {

            g.drawString("Press SPACE to jump!", 300, 120);

        } else if (gameManager.isGameOver()) {

            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.setColor(Color.RED);
            g.drawString("GAME OVER!", 285, 190);

            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.setColor(Color.BLACK);

            g.drawString(
                "Final Score: " + gameManager.getScore(),
                320,
                230
            );

            g.drawString(
                "Click RESTART to play again!",
                270,
                265
            );

        } else {

            g.drawString("Press START to begin!", 300, 120);
        }
    }
}
