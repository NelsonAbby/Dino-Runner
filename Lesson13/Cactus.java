
import java.awt.Color;
import java.awt.Graphics;

public class Cactus extends Obstacle {

    public Cactus(int x) {
        super(x, 290, 30, 60, 6);
    }

    // Override the parent's draw method
    @Override
    public void draw(Graphics g) {

        g.setColor(new Color(34, 139, 34));

        // Main cactus body
        g.fillRect(x + 10, y, 12, height);

        // Left cactus arm
        g.fillRect(x, y + 20, 12, 8);
        g.fillRect(x, y + 12, 8, 16);

        // Right cactus arm
        g.fillRect(x + 20, y + 30, 12, 8);
        g.fillRect(x + 24, y + 22, 8, 16);
    }
}
