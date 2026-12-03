package javaOptionalInterface;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Problem 6: Intelligent Hotel Booking Fallback Engine
 * Problem Statement: Recommend a hotel that meets city, room, budget, rating, and availability requirements.
 * Scenario: A travel service searches alternatives only when the preferred hotel cannot be booked.
 * Author: Hemang
 */
public class IntelligentHotelBookingFallbackEngine {

    static class Hotel {
        private final String id;
        private final String name;
        private final String city;
        private final String roomType;
        private final double price;
        private final int availableRooms;
        private final double rating;

        Hotel(String id, String name, String city, String roomType,
              double price, int availableRooms, double rating) {
            this.id = id;
            this.name = name;
            this.city = city;
            this.roomType = roomType;
            this.price = price;
            this.availableRooms = availableRooms;
            this.rating = rating;
        }
    }

    static class BookingRequest {
        private final String preferredHotelId;
        private final String city;
        private final double maximumBudget;
        private final double minimumRating;
        private final String roomType;

        BookingRequest(String preferredHotelId, String city, double maximumBudget,
                       double minimumRating, String roomType) {
            this.preferredHotelId = preferredHotelId;
            this.city = city;
            this.maximumBudget = maximumBudget;
            this.minimumRating = minimumRating;
            this.roomType = roomType;
        }
    }

    static class HotelRepository {
        private final List<Hotel> hotels;

        HotelRepository(List<Hotel> hotels) {
            this.hotels = hotels;
        }

        Optional<Hotel> findById(String id) {
            // Searching by ID returns empty when the preferred hotel is unknown.
            return hotels.stream().filter(hotel -> hotel.id.equals(id)).findFirst();
        }

        Optional<Hotel> findBestAlternative(BookingRequest request) {
            // Alternatives must satisfy every requirement before they are ranked.
            return hotels.stream()
                    .filter(hotel -> isSuitable(hotel, request))
                    // Highest rating wins; price breaks ties between equally rated hotels.
                    .sorted(Comparator.comparingDouble((Hotel hotel) -> hotel.rating).reversed()
                            .thenComparingDouble(hotel -> hotel.price))
                    .findFirst();
        }

        private boolean isSuitable(Hotel hotel, BookingRequest request) {
            // All booking requirements must pass before a hotel can be recommended.
            return hotel.city.equalsIgnoreCase(request.city)
                    && hotel.roomType.equalsIgnoreCase(request.roomType)
                    && hotel.price <= request.maximumBudget
                    && hotel.rating >= request.minimumRating
                    && hotel.availableRooms > 0;
        }
    }

    public static void main(String[] args) {
        HotelRepository repository = new HotelRepository(Arrays.asList(
                new Hotel("H101", "Grand Palace", "Chennai", "DELUXE", 6000, 0, 4.8),
                new Hotel("H102", "Royal Stay", "Chennai", "DELUXE", 4500, 5, 4.5),
                new Hotel("H103", "Comfort Inn", "Chennai", "DELUXE", 4000, 3, 4.5),
                new Hotel("H104", "Sea View", "Mumbai", "DELUXE", 3500, 8, 4.9)));
        BookingRequest request = new BookingRequest("H101", "Chennai", 5000, 4.0, "DELUXE");

        Optional<Hotel> preferred = repository.findById(request.preferredHotelId)
                .filter(hotel -> hotel.city.equalsIgnoreCase(request.city)
                        && hotel.roomType.equalsIgnoreCase(request.roomType)
                        && hotel.price <= request.maximumBudget
                        && hotel.rating >= request.minimumRating
                        && hotel.availableRooms > 0);

        // orElseGet runs the alternative search only when preferred booking is unsuitable.
        Optional<Hotel> recommendation = preferred.map(Optional::of)
                .orElseGet(() -> repository.findBestAlternative(request));

        System.out.println("========== HOTEL RECOMMENDATION ==========");
        // Report the requested hotel separately so a fallback does not hide its status.
        repository.findById(request.preferredHotelId).ifPresent(hotel -> {
            System.out.println("Preferred Hotel: " + hotel.name);
            if (!preferred.isPresent()) {
                System.out.println("Status: UNAVAILABLE");
                System.out.println("Reason: " + (hotel.availableRooms == 0
                        ? "No rooms available." : "Does not meet booking requirements."));
            }
        });

        // The recommendation is still optional when no hotel meets the request.
        if (recommendation.isPresent()) {
            // The chosen Optional is unwrapped only after checking that a hotel was found.
            Hotel hotel = recommendation.get();
            System.out.println("\nRecommended Hotel: " + hotel.name);
            System.out.println("City: " + hotel.city);
            System.out.println("Room Type: " + hotel.roomType);
            System.out.println("Price: " + hotel.price);
            System.out.println("Rating: " + hotel.rating);
            System.out.println("Available Rooms: " + hotel.availableRooms);
            System.out.println("Recommendation Status: "
                    + (hotel.id.equals(request.preferredHotelId)
                    ? "PREFERRED HOTEL" : "ALTERNATIVE FOUND"));
        } else {
            System.out.println("No suitable hotel was found.");
        }
    }
}
