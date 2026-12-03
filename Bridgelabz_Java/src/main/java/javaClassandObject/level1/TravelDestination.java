package javaClassandObject.level1;

/**
 * Problem 8 (GCR — Java Class and Object Level 1 Assignment)
 * Create a TravelDestination class with a city, country,
 * and planned trip duration.
 *
 * Author : Hemang
 * Date : 28-09-2026
 */

public class TravelDestination {

    // Keep the destination and length of the trip together.
    private String city;
    private String country;
    private int days;

    // Set the trip details when constructing the object.
    public TravelDestination(String city, String country, int days) {
        this.city = city;
        this.country = country;
        this.days = days;
    }

    // Display the plan using this object's fields.
    public void displayTripPlan() {
        System.out.println("Destination: " + city + ", " + country);
        System.out.println("Trip Duration: " + days + " days");
    }

    public static void main(String[] args) {
        // Create a destination object for a sample trip.
        TravelDestination trip = new TravelDestination("Kyoto", "Japan", 5);

        // Display the saved travel plan.
        trip.displayTripPlan();
    }
}
