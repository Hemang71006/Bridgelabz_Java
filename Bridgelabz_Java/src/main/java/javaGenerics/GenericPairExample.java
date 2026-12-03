package javaGenerics;

/**
 * Problem Statement:
 * Store related values of different types in a reusable generic pair.
 *
 * Author: Hemang
 * Date: 14-10-2026
 */
public class GenericPairExample {

    // Keep each key and value type-safe without separate pair classes.
    static class Pair<K, V> {
        private final K key;
        private final V value;

        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        void display() {
            System.out.println(key + " -> " + value);
        }
    }

    public static void main(String[] args) {
        // Pair can hold values of different types in the same object.
        Pair<String, Integer> stockCount =
                new Pair<>("Notebooks", 24);
        Pair<Integer, String> roomAssignment =
                new Pair<>(204, "Computer Lab");

        // Each pair preserves the declared key and value types.
        stockCount.display();
        roomAssignment.display();
    }
}
