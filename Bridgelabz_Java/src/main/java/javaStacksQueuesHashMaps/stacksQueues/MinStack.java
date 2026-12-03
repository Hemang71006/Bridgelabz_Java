package javaStacksQueuesHashMaps.stacksQueues;

import java.util.Stack;

/**
 * Problem 7 (Stack with Constant-time Minimum Lookup)
 * Implement push, pop, and minimum lookup using two stacks.
 *
 * Author : Hemang
 * Date : 07-10-2026
 */

public class MinStack {

    private final Stack<Integer> values = new Stack<>();
    private final Stack<Integer> minimums = new Stack<>();

    public void push(int value) {
        values.push(value);

        // Keep the current minimum for each stack level.
        if (minimums.isEmpty() || value <= minimums.peek()) {
            minimums.push(value);
        }
    }

    public int pop() {
        if (values.isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }

        int value = values.pop();
        if (value == minimums.peek()) {
            minimums.pop();
        }
        return value;
    }

    public int top() {
        if (values.isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return values.peek();
    }

    public int getMinimum() {
        if (minimums.isEmpty()) {
            throw new IllegalStateException("Stack is empty.");
        }
        return minimums.peek();
    }

    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(2);
        stack.push(8);

        System.out.println("Minimum: " + stack.getMinimum());
        stack.pop();
        System.out.println("Top: " + stack.top());
        System.out.println("Minimum after pop: " + stack.getMinimum());
    }
}
