
// Temp for hit box
//import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Dinosaur {

    private int x;
    private int y;
    private int width;
    private int height;

    private int velocityY;
    private boolean jumping;

    private final int GROUND_Y = 350;

    private Image dinosaurImage;

    public Dinosaur() {

        x = 100;
        width = 80;
        height = 83;

        y = GROUND_Y - height;

        velocityY = 0;
        jumping = false;

        // Load the dinosaur image from the images folder.
        try {
            dinosaurImage = ImageIO.read(
                new File("images/dino.png")
            );

            System.out.println("Dinosaur image loaded!");

        } catch (IOException e) {
            System.out.println("Could not load dinosaur image: "
                + e.getMessage());
        }
    }

    // Draw the dinosaur image.
    public void draw(Graphics g) {

        if (dinosaurImage != null) {

            g.drawImage(
                dinosaurImage,
                x,
                y,
                width,
                height,
                null
            );

            /* TEMPORARY: hitbox
            g.setColor(Color.RED);

            Rectangle bounds = getBounds();

            g.drawRect(
                bounds.x,
                bounds.y,
                bounds.width,
                bounds.height
            ); */

        } else {

            // Fallback if the image cannot be loaded.
            g.fillRect(x, y, width, height);
        }
    }

    // Make the dinosaur jump.
    public void jump() {

        if (!jumping) {

            velocityY = -15;
            jumping = true;

            System.out.println("JUMP STARTED!");
        }
    }

    // Update dinosaur movement.
    public void update() {

        if (jumping) {

            y += velocityY;
            velocityY += 1;

            if (y >= GROUND_Y - height) {

                y = GROUND_Y - height;
                velocityY = 0;
                jumping = false;

                System.out.println("LANDED!");
            }
        }
    }

    // Reset dinosaur position.
    public void reset() {

        y = GROUND_Y - height;
        velocityY = 0;
        jumping = false;
    }


    // Dinosaur's hitbox
    public Rectangle getBounds() {

        return new Rectangle(
            x + 8,
            y + 8,
            width - 35,
            height - 15
        );
    }
}
