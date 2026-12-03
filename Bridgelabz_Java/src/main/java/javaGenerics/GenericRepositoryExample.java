package javaGenerics;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Problem Statement:
 * Store and retrieve typed records through a generic repository interface.
 *
 * Author: Hemang
 * Date: 14-10-2026
 */
public class GenericRepositoryExample {

    // Define common storage operations for any record and key type.
    interface Repository<T, ID> {
        void save(ID id, T record);

        Optional<T> findById(ID id);
    }

    // Keep identifiers and records in a type-safe in-memory map.
    static class InMemoryRepository<T, ID> implements Repository<T, ID> {
        private final Map<ID, T> records = new HashMap<>();

        @Override
        public void save(ID id, T record) {
            records.put(id, record);
        }

        @Override
        public Optional<T> findById(ID id) {
            return Optional.ofNullable(records.get(id));
        }
    }

    static class LibraryBook {
        private final String title;

        LibraryBook(String title) {
            this.title = title;
        }

        @Override
        public String toString() {
            return title;
        }
    }

    public static void main(String[] args) {
        // This repository stores LibraryBook records using integer IDs.
        Repository<LibraryBook, Integer> books = new InMemoryRepository<>();
        books.save(101, new LibraryBook("The Secret Garden"));
        books.save(102, new LibraryBook("Treasure Island"));

        // Optional makes a missing record explicit instead of returning null.
        books.findById(101).ifPresent(book ->
                System.out.println("Found book: " + book));
        System.out.println("Missing book found: "
                + books.findById(999).isPresent());
    }
}
