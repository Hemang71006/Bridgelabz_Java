package javaConstructors.accessModifiersAndInstanceVsClass;

/**
 * Problem 7 (Access Modifiers)
 * Use public and protected booking details while
 * controlling ticket price through private data.
 *
 * Author : Hemang
 * Date : 29-09-2026
 */
public class FlightBooking {

    public String bookingCode;
    protected String passengerName;
    private double ticketPrice;

    FlightBooking(String bookingCode, String passengerName, double ticketPrice) {
        this.bookingCode = bookingCode;
        this.passengerName = passengerName;
        this.ticketPrice = ticketPrice;
    }

    // Return the price without allowing direct access to its field.
    public double getTicketPrice() {
        return ticketPrice;
    }

    public void applyDiscount(double discount) {
        if (discount > 0 && discount < ticketPrice) {
            ticketPrice -= discount;
        }
    }

    public static void main(String[] args) {
        // The subclass reads inherited booking details.
        DiscountFlightBooking booking =
                new DiscountFlightBooking("FL208", "Ravi", 12500.0);
        booking.displayBookingDetails();

        // Apply a discount through a public method and display the new price.
        booking.applyDiscount(1500.0);
        System.out.println("Discounted Ticket Price: " + booking.getTicketPrice());
    }
}

class DiscountFlightBooking extends FlightBooking {

    DiscountFlightBooking(String bookingCode, String passengerName,
                          double ticketPrice) {
        super(bookingCode, passengerName, ticketPrice);
    }

    void displayBookingDetails() {
        System.out.println("Booking Code: " + bookingCode);
        System.out.println("Passenger: " + passengerName);
        System.out.println("Ticket Price: " + getTicketPrice());
    }
}
