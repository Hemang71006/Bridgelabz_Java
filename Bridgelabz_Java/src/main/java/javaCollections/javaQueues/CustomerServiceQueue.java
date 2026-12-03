package javaCollections.javaQueues;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Problem 6 (Queues - Customer Service Line)
 * Serve customer requests in the order they arrive.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class CustomerServiceQueue {

    public static void main(String[] args) {
        // A queue models a first-come, first-served service line.
        Queue<String> customers = new ArrayDeque<>();
        customers.offer("Asha");
        customers.offer("Dev");
        customers.offer("Mira");

        // Poll retrieves and removes the customer at the front of the line.
        while (!customers.isEmpty()) {
            String nextCustomer = customers.poll();
            System.out.println("Now helping: " + nextCustomer);
        }
    }
}
