package javaCollections.javaCollectionApplications;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Problem 4 (Collections - Library Reservation System)
 * Combine a catalog map, borrowed-book set, and reservation queue.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class LibraryReservationSystem {

    static class Reservation {
        private final String readerName;
        private final String isbn;

        Reservation(String readerName, String isbn) {
            this.readerName = readerName;
            this.isbn = isbn;
        }
    }

    public static void main(String[] args) {
        // Map each ISBN to its book title for fast catalog lookups.
        Map<String, String> catalog = new HashMap<>();
        catalog.put("ISBN-101", "Java Basics");
        catalog.put("ISBN-102", "Data Structures");

        // Set membership tracks books that are currently borrowed.
        Set<String> borrowedBooks = new HashSet<>();
        borrowedBooks.add("ISBN-101");

        // Requests and waiting reservations each keep their own FIFO order.
        Queue<Reservation> requests = new ArrayDeque<>();
        Queue<Reservation> waitingList = new ArrayDeque<>();
        requests.add(new Reservation("Maya", "ISBN-101"));
        requests.add(new Reservation("Dev", "ISBN-101"));
        requests.add(new Reservation("Noor", "ISBN-102"));

        while (!requests.isEmpty()) {
            Reservation request = requests.remove();
            if (borrowedBooks.contains(request.isbn)) {
                waitingList.offer(request);
                System.out.println(request.readerName + " added to the waitlist for "
                        + catalog.get(request.isbn));
            } else {
                borrowedBooks.add(request.isbn);
                System.out.println(request.readerName + " borrowed "
                        + catalog.get(request.isbn));
            }
        }

        // When the book is returned, the first reader in line gets it.
        borrowedBooks.remove("ISBN-101");
        Reservation nextReader = waitingList.poll();
        if (nextReader != null) {
            borrowedBooks.add(nextReader.isbn);
            System.out.println(nextReader.readerName + " borrowed the returned "
                    + catalog.get(nextReader.isbn));
        }
    }
}
