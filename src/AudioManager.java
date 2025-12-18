import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.application.Platform;

import java.io.File;

/**
 * A class to manage both background music and one-shot sound effects.
 */
class AudioManager {

    private MediaPlayer backgroundMusicPlayer;
    private boolean isMusicPlaying = false;

    /**
     * Plays the background music on a loop.
     * If music is already playing, it stops the old one and starts over.
     * @param filePath The path to the MP3 file.
     */
    public void playBackgroundMusic(String filePath) {
        Platform.runLater(() -> {
            try {
                if (isMusicPlaying && backgroundMusicPlayer != null) {
                    backgroundMusicPlayer.stop();
                }

                File file = new File(filePath);
                if (!file.exists()) {
                    System.out.println("Audio file not found: " + filePath);
                    return;
                }

                String mediaUrl = file.toURI().toString();
                Media media = new Media(mediaUrl);
                backgroundMusicPlayer = new MediaPlayer(media);

                // This makes the music loop forever
                backgroundMusicPlayer.setCycleCount(MediaPlayer.INDEFINITE);

                // Set volume to a reasonable level (0.0 to 1.0)
                backgroundMusicPlayer.setVolume(0.5);

                backgroundMusicPlayer.play();
                isMusicPlaying = true;
                System.out.println("Background music is playing...");

            } catch (Exception e) {
                System.out.println("Error playing background music: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    /**
     * Stops the background music if it is playing.
     */
    public void stopBackgroundMusic() {
        Platform.runLater(() -> {
            if (isMusicPlaying && backgroundMusicPlayer != null) {
                backgroundMusicPlayer.stop();
                isMusicPlaying = false;
                System.out.println("Background music stopped.");
            } else {
                System.out.println("Background music is not currently playing.");
            }
        });
    }

    /**
     * Plays a sound effect *once*.
     * This creates a new player every time so it can overlap
     * with the background music and other sound effects.
     * @param filePath The path to the sound effect file.
     */
    public void playSoundEffect(String filePath) {
        Platform.runLater(() -> {
            try {
                File file = new File(filePath);
                if (!file.exists()) {
                    System.out.println("Sound effect file not found: " + filePath);
                    return;
                }

                String mediaUrl = file.toURI().toString();
                Media media = new Media(mediaUrl);

                // Create a new, local player just for this sound
                MediaPlayer soundEffectPlayer = new MediaPlayer(media);

                // Set volume
                soundEffectPlayer.setVolume(0.7);

                // Auto-dispose after playing
                soundEffectPlayer.setOnEndOfMedia(() -> soundEffectPlayer.dispose());

                soundEffectPlayer.play();
                System.out.println("Playing sound effect...");

            } catch (Exception e) {
                System.out.println("Error playing sound effect: " + e.getMessage());
            }
        });
    }

    /**
     * Clean up resources when done
     */
    public void dispose() {
        Platform.runLater(() -> {
            if (backgroundMusicPlayer != null) {
                backgroundMusicPlayer.stop();
                backgroundMusicPlayer.dispose();
            }
        });
    }
}