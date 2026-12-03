package javaClassandObject.level1;

/**
 * Problem 7 (GCR — Java Class and Object Level 1 Assignment)
 * Create a DeskLamp class with a color and an on/off state.
 * Add methods to switch the lamp on and off.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class DeskLamp {

    // These fields describe the lamp and its current state.
    private String color;
    private boolean isOn;

    // A new lamp starts in the off state.
    public DeskLamp(String color) {
        this.color = color;
        this.isOn = false;
    }

    // Change the object's state to on.
    public void turnOn() {
        isOn = true;
    }

    // Change the object's state to off.
    public void turnOff() {
        isOn = false;
    }

    // Report the current field values.
    public void displayStatus() {
        System.out.println("Lamp Color: " + color);
        System.out.println("Lamp is on: " + isOn);
    }

    public static void main(String[] args) {
        // Create the lamp and change its state through methods.
        DeskLamp lamp = new DeskLamp("White");
        lamp.turnOn();
        lamp.displayStatus();
        lamp.turnOff();
        lamp.displayStatus();
    }
}
