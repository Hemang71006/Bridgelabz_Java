package javaClassandObject.level1;

/**
 * Problem 9 (GCR — Java Class and Object Level 1 Assignment)
 * Create a MusicTrack class with a title, artist, and duration.
 * Add methods to play and display the track.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class MusicTrack {

    // Store the values that describe one music track.
    private String title;
    private String artist;
    private int durationSeconds;

    // Receive the track details through the constructor.
    public MusicTrack(String title, String artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    // Convert seconds into minutes and remaining seconds for display.
    public void displayDetails() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;

        System.out.println("Track: " + title);
        System.out.println("Artist: " + artist);
        System.out.println("Duration: " + minutes + "m " + seconds + "s");
    }

    // Simulate playing the track by displaying its title.
    public void play() {
        System.out.println("Now playing: " + title);
    }

    public static void main(String[] args) {
        // Make one track object and use both of its methods.
        MusicTrack track = new MusicTrack("Sunrise", "Asha", 215);
        track.displayDetails();
        track.play();
    }
}
