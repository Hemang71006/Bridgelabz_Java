package javaMultithreading;

/**
 * Problem 5: Synchronized Ticket Booking
 * Prevent two customers from booking the same remaining seats.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class TicketBookingSystem {

    // The available seat count is shared by all booking threads.
    static class TicketCounter {
        private int availableSeats;

        TicketCounter(int availableSeats) {
            this.availableSeats = availableSeats;
        }

        // Lock the check and seat deduction so bookings cannot overlap.
        synchronized void bookSeats(String customerName, int requestedSeats) {
            if (requestedSeats <= 0) {
                System.out.println(customerName + " requested an invalid seat count.");
                return;
            }

            if (requestedSeats <= availableSeats) {
                availableSeats -= requestedSeats;
                System.out.println(customerName + " booked "
                        + requestedSeats + " seat(s).");
            } else {
                System.out.println(customerName
                        + " could not book; not enough seats remain.");
            }
        }

        synchronized int getAvailableSeats() {
            return availableSeats;
        }
    }

    public static void main(String[] args) {
        // Two customers request more seats than can be sold in total.
        TicketCounter counter = new TicketCounter(5);
        Thread customerOne = new Thread(
                () -> counter.bookSeats("Customer-1", 3));
        Thread customerTwo = new Thread(
                () -> counter.bookSeats("Customer-2", 3));

        // Both requests use the same synchronized ticket counter.
        customerOne.start();
        customerTwo.start();

        try {
            customerOne.join();
            customerTwo.join();
        } catch (InterruptedException exception) {
            customerOne.interrupt();
            customerTwo.interrupt();
            Thread.currentThread().interrupt();
            System.out.println("Booking wait interrupted.");
        }

        System.out.println("Seats remaining: " + counter.getAvailableSeats());
    }
}
