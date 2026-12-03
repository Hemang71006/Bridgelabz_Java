package javaGenerics;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem Statement:
 * Implement a reusable stack that stores values of one chosen type.
 *
 * Author: Hemang
 * Date: 14-10-2026
 */
public class GenericStackExample {

    // The type parameter prevents values of unrelated types being mixed.
    static class Stack<T> {
        private final List<T> items = new ArrayList<>();

        void push(T item) {
            items.add(item);
        }

        T pop() {
            if (items.isEmpty()) {
                throw new IllegalStateException("Cannot pop an empty stack.");
            }

            // The newest item is at the end of the list.
            return items.remove(items.size() - 1);
        }

        boolean isEmpty() {
            return items.isEmpty();
        }
    }

    public static void main(String[] args) {
        // Use the same stack implementation for strings and numbers.
        Stack<String> browserHistory = new Stack<>();
        browserHistory.push("Home");
        browserHistory.push("Products");

        Stack<Integer> pageNumbers = new Stack<>();
        pageNumbers.push(1);
        pageNumbers.push(2);

        // Each pop returns the type declared for its stack.
        System.out.println("Previous page: " + browserHistory.pop());
        System.out.println("Previous page number: " + pageNumbers.pop());
        System.out.println("History empty: " + browserHistory.isEmpty());
    }
}
