package javaClassandObject.level1;

/**
 * Problem 10 (GCR — Java Class and Object Level 1 Assignment)
 * Create a TemperatureReading class that stores Celsius
 * and converts it to Fahrenheit.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class TemperatureReading {

    // Store one temperature reading in Celsius.
    private double celsius;

    // Initialize the reading when an object is created.
    public TemperatureReading(double celsius) {
        this.celsius = celsius;
    }

    // Convert Celsius to Fahrenheit using the standard formula.
    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    // Display both values for the same temperature.
    public void displayTemperatures() {
        System.out.println("Celsius: " + celsius);
        System.out.println("Fahrenheit: " + toFahrenheit());
    }

    public static void main(String[] args) {
        // Create an object for a sample room temperature.
        TemperatureReading reading = new TemperatureReading(22);

        // Display the reading in both units.
        reading.displayTemperatures();
    }
}
