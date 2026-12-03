package javaStreams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Problem: Display the three highest-rated books from a catalog.
 *
 * Author : Hemang
 * Date   : 15-10-2026
 */
public class TopRatedBooks {

    static class Book {
        private final String title;
        private final double rating;

        Book(String title, double rating) {
            this.title = title;
            this.rating = rating;
        }

        double getRating() {
            return rating;
        }

        String getTitle() {
            return title;
        }
    }

    public static void main(String[] args) {
        // Create a catalog with more entries than the report will display.
        List<Book> catalog = Arrays.asList(
                new Book("Clean Code", 4.7),
                new Book("Java Basics", 4.1),
                new Book("Data Structures", 4.8),
                new Book("Web Development", 4.5),
                new Book("Algorithms", 4.9)
        );

        // Sort by rating in descending order and keep only the first three.
        catalog.stream()
                .sorted(Comparator.comparingDouble(Book::getRating).reversed())
                .limit(3)
                .forEach(book -> System.out.println(
                        book.getTitle() + " (" + book.getRating() + ")"));
    }
}
