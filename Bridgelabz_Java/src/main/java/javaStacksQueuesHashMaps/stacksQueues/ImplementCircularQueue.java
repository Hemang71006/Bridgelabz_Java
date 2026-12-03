package javaStacksQueuesHashMaps.stacksQueues;

/**
 * Problem 9 (Implement a Circular Queue Using an Array)
 * Add and remove values from a fixed-size queue that reuses
 * empty array positions.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class ImplementCircularQueue {

    private final int[] values;
    private int front;
    private int size;

    public ImplementCircularQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Queue capacity must be positive.");
        }
        values = new int[capacity];
    }

    public boolean enqueue(int value) {
        if (size == values.length) {
            return false;
        }

        int rear = (front + size) % values.length;
        values[rear] = value;
        size++;
        return true;
    }

    public int dequeue() {
        if (size == 0) {
            return -1;
        }

        int value = values[front];
        front = (front + 1) % values.length;
        size--;
        return value;
    }

    public int peek() {
        return size == 0 ? -1 : values[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == values.length;
    }

    public static void main(String[] args) {
        ImplementCircularQueue queue = new ImplementCircularQueue(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("Removed: " + queue.dequeue());
        queue.enqueue(40);

        System.out.println("Front: " + queue.peek());
        System.out.println("Queue is full: " + queue.isFull());
    }
}
