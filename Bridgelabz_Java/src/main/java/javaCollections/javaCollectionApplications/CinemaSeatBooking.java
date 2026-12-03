package javaCollections.javaCollectionApplications;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Problem 7 (Collections - Cinema Seat Booking)
 * Track booked seat numbers separately for each movie show.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class CinemaSeatBooking {

    public static void main(String[] args) {
        // Each show has its own set, so a seat can be booked in another show.
        Map<String, Set<Integer>> bookedSeatsByShow = new HashMap<>();

        // Create a booking set only when a show receives its first booking.
        bookSeat(bookedSeatsByShow, "18:00", 12);
        bookSeat(bookedSeatsByShow, "18:00", 12);
        bookSeat(bookedSeatsByShow, "21:00", 12);

        System.out.println("Bookings by show: " + bookedSeatsByShow);
    }

    private static void bookSeat(Map<String, Set<Integer>> bookings,
                                 String showTime, int seatNumber) {
        Set<Integer> seats = bookings.computeIfAbsent(
                showTime, time -> new HashSet<>());

        // Set.add returns false when this seat is already booked for the show.
        if (seats.add(seatNumber)) {
            System.out.println("Seat " + seatNumber + " booked for " + showTime);
        } else {
            System.out.println("Seat " + seatNumber + " is already taken at "
                    + showTime);
        }
    }
}
