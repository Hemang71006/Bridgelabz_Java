package javaCollections.javaSets;

import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/**
 * Problem 7 (Sets - Unique Email Subscriptions)
 * Normalize email addresses so casing does not create duplicates.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class UniqueEmailSubscriptions {

    public static void main(String[] args) {
        // A set stores each normalized subscription address only once.
        Set<String> subscribers = new TreeSet<>();
        String[] signUps = {
                "Asha@Example.com", "dev@example.com",
                "asha@example.com", "Mira@Example.com"
        };

        // Lowercase addresses before insertion to make matching case-insensitive.
        for (String email : signUps) {
            String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
            if (subscribers.add(normalizedEmail)) {
                System.out.println("Subscribed: " + normalizedEmail);
            } else {
                System.out.println("Already subscribed: " + normalizedEmail);
            }
        }

        System.out.println("Unique subscribers: " + subscribers);
    }
}
