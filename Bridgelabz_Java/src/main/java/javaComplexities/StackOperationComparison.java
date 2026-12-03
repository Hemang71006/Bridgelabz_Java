package javaComplexities;

/**
 * Problem 10 (Runtime Analysis - Stack Implementations)
 * Compare push and pop operations using an array-based stack
 * and a linked-list-based stack.
 *
 * Author : Hemang
 * Date : 12-10-2026
 */

public class StackOperationComparison {

    // Adding or removing the top item takes O(1) time.
    // The array has a fixed capacity and uses O(N) space.
    private static class ArrayStack {
        private final int[] values;
        private int top = -1;

        ArrayStack(int capacity) {
            values = new int[capacity];
        }

        void push(int value) {
            if (top == values.length - 1) {
                throw new IllegalStateException("Stack is full.");
            }

            values[++top] = value;
        }

        int pop() {
            if (top == -1) {
                throw new IllegalStateException("Stack is empty.");
            }

            return values[top--];
        }
    }

    // Push and pop take O(1) time; the nodes use O(N) space.
    private static class LinkedStack {
        private Node top;

        void push(int value) {
            Node newNode = new Node(value);
            newNode.next = top;
            top = newNode;
        }

        int pop() {
            if (top == null) {
                throw new IllegalStateException("Stack is empty.");
            }

            int value = top.value;
            top = top.next;
            return value;
        }
    }

    private static class Node {
        private final int value;
        private Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        int itemCount = 100000;
        ArrayStack arrayStack = new ArrayStack(itemCount);
        LinkedStack linkedStack = new LinkedStack();

        long start = System.nanoTime();
        for (int i = 0; i < itemCount; i++) {
            arrayStack.push(i);
        }
        long arrayPushTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < itemCount; i++) {
            linkedStack.push(i);
        }
        long linkedPushTime = System.nanoTime() - start;

        long arraySum = 0;
        start = System.nanoTime();
        for (int i = 0; i < itemCount; i++) {
            arraySum += arrayStack.pop();
        }
        long arrayPopTime = System.nanoTime() - start;

        long linkedSum = 0;
        start = System.nanoTime();
        for (int i = 0; i < itemCount; i++) {
            linkedSum += linkedStack.pop();
        }
        long linkedPopTime = System.nanoTime() - start;

        System.out.println("Array Stack Push Time: " + arrayPushTime + " ns");
        System.out.println("Linked Stack Push Time: " + linkedPushTime + " ns");
        System.out.println("Array Stack Pop Time: " + arrayPopTime + " ns");
        System.out.println("Linked Stack Pop Time: " + linkedPopTime + " ns");
        System.out.println("Same Values Popped: " + (arraySum == linkedSum));
    }
}
