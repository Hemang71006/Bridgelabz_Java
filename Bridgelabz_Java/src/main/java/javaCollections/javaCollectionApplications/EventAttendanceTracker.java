package javaCollections.javaCollectionApplications;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Problem 5 (Collections - Event Attendance Tracker)
 * Record unique attendees while preserving check-in order.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class EventAttendanceTracker {

    public static void main(String[] args) {
        // LinkedHashSet ignores duplicate entries but keeps arrival order.
        Set<String> attendees = new LinkedHashSet<>();
        String[] checkIns = {
                "asha@example.com", "dev@example.com",
                "asha@example.com", "mira@example.com"
        };

        // Report whether each check-in was newly recorded.
        for (String email : checkIns) {
            if (attendees.add(email.toLowerCase(Locale.ROOT))) {
                System.out.println("Checked in: " + email);
            } else {
                System.out.println("Duplicate check-in ignored: " + email);
            }
        }

        System.out.println("Unique attendance order: " + attendees);
    }
}
