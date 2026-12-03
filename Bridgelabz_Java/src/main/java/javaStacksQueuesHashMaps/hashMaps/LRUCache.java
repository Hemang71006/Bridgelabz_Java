package javaStacksQueuesHashMaps.hashMaps;

import java.util.HashMap;
import java.util.Map;

/**
 * Problem 15 (Least Recently Used Cache)
 * Use a HashMap and a doubly linked list to store and update
 * the most recently used values in constant time.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class LRUCache {

    private static class Node {
        int key;
        int value;
        Node previous;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> entries = new HashMap<>();
    private final Node mostRecent = new Node(0, 0);
    private final Node leastRecent = new Node(0, 0);

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Cache capacity must be positive.");
        }

        this.capacity = capacity;
        mostRecent.next = leastRecent;
        leastRecent.previous = mostRecent;
    }

    public int get(int key) {
        Node node = entries.get(key);
        if (node == null) {
            return -1;
        }

        moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node existing = entries.get(key);

        if (existing != null) {
            existing.value = value;
            moveToFront(existing);
            return;
        }

        if (entries.size() == capacity) {
            Node removed = leastRecent.previous;
            unlink(removed);
            entries.remove(removed.key);
        }

        Node node = new Node(key, value);
        entries.put(key, node);
        addToFront(node);
    }

    private void moveToFront(Node node) {
        unlink(node);
        addToFront(node);
    }

    private void unlink(Node node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
    }

    private void addToFront(Node node) {
        node.next = mostRecent.next;
        node.previous = mostRecent;
        mostRecent.next.previous = node;
        mostRecent.next = node;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println("Key 1: " + cache.get(1));
        cache.put(3, 30);
        System.out.println("Evicted key 2: " + cache.get(2));
        System.out.println("Key 3: " + cache.get(3));
    }
}
