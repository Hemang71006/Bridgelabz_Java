package javaCollections.javaCollectionApplications;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 6 (Collections - Browser History)
 * Navigate backward and forward using two deques.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class BrowserHistoryManager {

    static class BrowserHistory {
        private final Deque<String> backPages = new ArrayDeque<>();
        private final Deque<String> forwardPages = new ArrayDeque<>();
        private String currentPage;

        BrowserHistory(String startingPage) {
            currentPage = startingPage;
        }

        void visit(String page) {
            backPages.push(currentPage);
            currentPage = page;
            forwardPages.clear();
            System.out.println("Visited: " + currentPage);
        }

        void goBack() {
            if (!backPages.isEmpty()) {
                forwardPages.push(currentPage);
                currentPage = backPages.pop();
            }
            System.out.println("Current page: " + currentPage);
        }

        void goForward() {
            if (!forwardPages.isEmpty()) {
                backPages.push(currentPage);
                currentPage = forwardPages.pop();
            }
            System.out.println("Current page: " + currentPage);
        }
    }

    public static void main(String[] args) {
        // Create history and add pages as the user navigates.
        BrowserHistory history = new BrowserHistory("home");
        history.visit("collections");
        history.visit("lists");

        // Move in both directions through the recorded pages.
        history.goBack();
        history.goForward();
    }
}
