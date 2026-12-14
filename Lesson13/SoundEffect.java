
import java.io.File;
import javax.sound.sampled.*;

public class SoundEffect implements GameEffect {

    private Clip jumpClip;

    public SoundEffect() {

        try {
            File soundFile = new File("sounds/jump.wav");

            AudioInputStream audioStream =
                AudioSystem.getAudioInputStream(soundFile);

            jumpClip = AudioSystem.getClip();
            jumpClip.open(audioStream);

            audioStream.close();

        } catch (Exception e) {
            System.out.println("Could not load jump sound: " + e.getMessage());
        }
    }

    // Plays the jump sound.
    @Override
    public void activate() {

        if (jumpClip != null) {
            jumpClip.stop();
            jumpClip.setFramePosition(0);
            jumpClip.start();
        }
    }
}
