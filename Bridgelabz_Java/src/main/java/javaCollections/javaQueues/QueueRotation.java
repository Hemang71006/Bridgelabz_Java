package javaCollections.javaQueues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/**
 * Problem 7 (Queues - Rotate a Queue)
 * Move the front elements to the back to rotate the queue.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class QueueRotation {

    public static void main(String[] args) {
        Queue<Integer> numbers = new ArrayDeque<>(Arrays.asList(10, 20, 30, 40, 50));
        int rotations = 2;

        if (!numbers.isEmpty()) {
            rotations %= numbers.size();
        }

        // Removing from the front and adding to the back performs one rotation.
        for (int count = 0; count < rotations; count++) {
            numbers.offer(numbers.remove());
        }

        System.out.println("Queue after rotation: " + numbers);
    }
}
