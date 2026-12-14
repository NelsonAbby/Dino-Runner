
import java.awt.Graphics;
import java.awt.Rectangle;

public class Obstacle {

    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected int speed;

    // First constructor
    public Obstacle(int x, int y, int width, int height) {
        this(x, y, width, height, 6);
    }

    // Overloaded constructor: allows a custom speed
    public Obstacle(int x, int y, int width, int height, int speed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.speed = speed;
    }

    // Move obstacle toward the dinosaur
    public void move() {
        x -= speed;
    }

    // Draw the obstacle
    public void draw(Graphics g) {
        g.fillRect(x, y, width, height);
    }

    // Get collision boundaries
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    // Check whether obstacle has left the screen
    public boolean isOffScreen() {
        return x + width < 0;
    }

        // Change the obstacle's movement speed
    public void setSpeed(int newSpeed) {
        speed = newSpeed;
    }
}
