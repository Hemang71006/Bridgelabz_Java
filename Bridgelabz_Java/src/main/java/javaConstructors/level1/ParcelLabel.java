package javaConstructors.level1;

/**
 * Problem 10 (GCR — Java Constructors Level 1 Assignment)
 * Initialize an immutable parcel label with an optional destination.
 *
 * Author : Hemang
 * Date : 29-09-2026
 */

public class ParcelLabel {

    private final String trackingCode;
    private final String recipient;
    private final String destination;

    // Supply a default destination when one is not provided.
    public ParcelLabel(String trackingCode, String recipient) {
        this(trackingCode, recipient, "Local Delivery");
    }

    // Assign every final field during object construction.
    public ParcelLabel(String trackingCode, String recipient,
                       String destination) {
        if (trackingCode.isEmpty() || recipient.isEmpty()
                || destination.isEmpty()) {
            throw new IllegalArgumentException("Parcel details cannot be empty.");
        }

        this.trackingCode = trackingCode;
        this.recipient = recipient;
        this.destination = destination;
    }

    public void printLabel() {
        System.out.println("Tracking Code: " + trackingCode);
        System.out.println("Recipient: " + recipient);
        System.out.println("Destination: " + destination);
    }

    public static void main(String[] args) {
        // Compare constructor initialization with and without a destination.
        ParcelLabel localParcel = new ParcelLabel("PKG-101", "Maya");
        ParcelLabel internationalParcel =
                new ParcelLabel("PKG-102", "Arun", "Singapore");

        localParcel.printLabel();
        internationalParcel.printLabel();
    }
}
