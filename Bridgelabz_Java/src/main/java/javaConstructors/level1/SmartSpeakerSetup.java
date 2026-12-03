package javaConstructors.level1;

/**
 * Problem 7 (GCR — Java Constructors Level 1 Assignment)
 * Configure a smart speaker using overloaded constructors
 * with default and custom settings.
 *
 * Author : Hemang
 * Date : 29-09-2026
 */

public class SmartSpeakerSetup {

    private String brand;
    private String model;
    private int volume;

    // Chain the no-argument constructor to a useful default setup.
    public SmartSpeakerSetup() {
        this("Generic", "Home Speaker", 5);
    }

    // Let callers choose a brand and model while keeping a default volume.
    public SmartSpeakerSetup(String brand, String model) {
        this(brand, model, 5);
    }

    // Store all settings in one constructor.
    public SmartSpeakerSetup(String brand, String model, int volume) {
        this.brand = brand;
        this.model = model;
        this.volume = volume;
    }

    public void displaySettings() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Volume: " + volume);
    }

    public static void main(String[] args) {
        // Create speakers through different constructor signatures.
        SmartSpeakerSetup defaultSpeaker = new SmartSpeakerSetup();
        SmartSpeakerSetup customSpeaker =
                new SmartSpeakerSetup("SoundCo", "Mini", 8);

        System.out.println("Default Speaker:");
        defaultSpeaker.displaySettings();
        System.out.println("Custom Speaker:");
        customSpeaker.displaySettings();
    }
}
