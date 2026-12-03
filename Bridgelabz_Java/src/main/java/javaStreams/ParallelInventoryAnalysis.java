package javaStreams;

import java.util.Arrays;
import java.util.List;

/**
 * Problem: Compare inventory totals from sequential and parallel streams.
 *
 * Author : Hemang
 * Date   : 15-10-2026
 */
public class ParallelInventoryAnalysis {

    static class InventoryItem {
        private final String name;
        private final int quantity;

        InventoryItem(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }

        int getQuantity() {
            return quantity;
        }
    }

    public static void main(String[] args) {
        // Use immutable item data so parallel reads do not share mutable state.
        List<InventoryItem> inventory = Arrays.asList(
                new InventoryItem("Pens", 120),
                new InventoryItem("Folders", 45),
                new InventoryItem("Markers", 36)
        );

        // Both pipelines calculate a sum without modifying shared variables.
        int sequentialTotal = inventory.stream()
                .mapToInt(InventoryItem::getQuantity)
                .sum();
        int parallelTotal = inventory.parallelStream()
                .mapToInt(InventoryItem::getQuantity)
                .sum();

        System.out.println("Sequential quantity: " + sequentialTotal);
        System.out.println("Parallel quantity: " + parallelTotal);
        System.out.println("Totals match: " + (sequentialTotal == parallelTotal));
    }
}
