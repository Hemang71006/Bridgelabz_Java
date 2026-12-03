package javaThisStaticFinal;

/**
 * Problem 9 (this, static, and final keywords)
 * Share ticket totals across counter objects and protect
 * the ticket price and charge calculation from reassignment.
 *
 * Author : Hemang
 * Date : 30-09-2026
 */
public class TicketCounter {

    static int totalTicketsSold = 0;
    static double totalRevenue = 0;
    final double ticketPrice;

    TicketCounter(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    void sellTickets(int quantity) {
        if (quantity > 0) {
            totalTicketsSold += quantity;
            totalRevenue += calculateCharge(quantity);
            System.out.println(quantity + " ticket(s) sold at this counter.");
        }
    }

    // Keep the charge calculation consistent for every counter.
    final double calculateCharge(int quantity) {
        return ticketPrice * quantity;
    }

    static void displaySalesSummary() {
        System.out.println("Total tickets sold: " + totalTicketsSold);
        System.out.println("Total revenue: " + totalRevenue);
    }

    public static void main(String[] args) {
        // Each counter has its own final price but contributes to shared totals.
        TicketCounter regularCounter = new TicketCounter(250.0);
        TicketCounter balconyCounter = new TicketCounter(400.0);

        regularCounter.sellTickets(2);
        balconyCounter.sellTickets(1);

        // Display class-wide sales data once both counters have operated.
        TicketCounter.displaySalesSummary();
    }
}
