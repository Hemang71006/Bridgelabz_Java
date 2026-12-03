package javaCollections.javaQueues;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 10 (Queues - Implement a Queue Using Two Stacks)
 * Preserve first-in, first-out behavior with two stacks.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class QueueUsingTwoStacks {

    static class StackQueue {
        private final Deque<Integer> incoming = new ArrayDeque<>();
        private final Deque<Integer> outgoing = new ArrayDeque<>();

        void offer(int value) {
            incoming.push(value);
        }

        Integer poll() {
            moveValuesWhenNeeded();
            return outgoing.isEmpty() ? null : outgoing.pop();
        }

        private void moveValuesWhenNeeded() {
            // Reverse the incoming stack only when no older values are waiting.
            if (outgoing.isEmpty()) {
                while (!incoming.isEmpty()) {
                    outgoing.push(incoming.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        // Enqueue items and remove them in their original arrival order.
        StackQueue queue = new StackQueue();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Removed: " + queue.poll());
        queue.offer(40);
        System.out.println("Removed: " + queue.poll());
        System.out.println("Removed: " + queue.poll());
        System.out.println("Removed: " + queue.poll());
    }
}
