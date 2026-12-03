package javaStreams;

import java.util.Arrays;
import java.util.List;

/**
 * Problem: Calculate revenue from completed orders only.
 *
 * Author : Hemang
 * Date   : 15-10-2026
 */
public class OrderRevenueReport {

    static class Order {
        private final int orderNumber;
        private final double total;
        private final boolean completed;

        Order(int orderNumber, double total, boolean completed) {
            this.orderNumber = orderNumber;
            this.total = total;
            this.completed = completed;
        }

        boolean isCompleted() {
            return completed;
        }

        double getTotal() {
            return total;
        }

        int getOrderNumber() {
            return orderNumber;
        }
    }

    public static void main(String[] args) {
        // Include pending orders so the filter has work to do.
        List<Order> orders = Arrays.asList(
                new Order(1001, 125.50, true),
                new Order(1002, 80.00, false),
                new Order(1003, 210.00, true)
        );

        // Filter completed orders before adding their totals.
        double completedRevenue = orders.stream()
                .filter(Order::isCompleted)
                .mapToDouble(Order::getTotal)
                .sum();

        long completedOrderCount = orders.stream()
                .filter(Order::isCompleted)
                .count();

        // List the included orders to make the report easy to verify.
        orders.stream()
                .filter(Order::isCompleted)
                .map(Order::getOrderNumber)
                .forEach(number -> System.out.println("Completed order: " + number));

        System.out.println("Completed orders: " + completedOrderCount);
        System.out.println("Completed revenue: $" + completedRevenue);
    }
}
