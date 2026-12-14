
import java.awt.Color;
import java.awt.Graphics;

public class Airplane extends Obstacle {

    private int propellerFrame = 0;

    public Airplane(int x) {

        // Airplane flying above the ground
        super(x, 215, 65, 30, 6);
    }

    // Override move to animate the propeller
    @Override
    public void move() {

        super.move();

        // Switch propeller animation frames
        propellerFrame++;

        if (propellerFrame > 1) {
            propellerFrame = 0;
        }
    }

    // Draw an 8-bit airplane
    @Override
    public void draw(Graphics g) {

    // Main airplane body
        g.setColor(new Color(70, 130, 180));
        g.fillRect(x + 10, y + 12, 45, 8);

        // Nose facing RIGHT
        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(x + 50, y + 10, 10, 12);

        // Cockpit
        g.setColor(Color.CYAN);
        g.fillRect(x + 32, y + 7, 10, 5);

        // Top wing
        g.setColor(new Color(100, 149, 237));
        g.fillRect(x + 20, y + 5, 28, 6);

        // Bottom wing
        g.fillRect(x + 20, y + 21, 28, 5);

        // Tail on LEFT
        g.setColor(Color.BLUE);
        g.fillRect(x + 5, y + 9, 10, 11);

        // Tail fin
        g.fillRect(x + 5, y + 2, 8, 10);

        // Propeller at the RIGHT nose
        g.setColor(Color.DARK_GRAY);

        if (propellerFrame == 0) {
            g.fillRect(x + 61, y + 4, 3, 22);
        } else {
            g.fillRect(x + 56, y + 13, 12, 3);
        }

        // Small wheels
        g.setColor(Color.BLACK);
        g.fillRect(x + 25, y + 26, 5, 4);
        g.fillRect(x + 42, y + 26, 5, 4);
    }
}
