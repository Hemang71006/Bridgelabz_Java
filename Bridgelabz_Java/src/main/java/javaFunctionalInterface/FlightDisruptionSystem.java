package javaFunctionalInterface;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Problem 10: Intelligent Flight Disruption and Passenger Reallocation System
 * Prioritize disrupted passengers, match alternate flights, and allocate seats safely.
 * Respect travel windows and baggage limits while preventing duplicate assignments and overbooking.
 *
 * Author : Hemang
 */
public class FlightDisruptionSystem {

    enum TicketCategory {
        ECONOMY, BUSINESS, FIRST
    }

    enum FlightStatus {
        ACTIVE, DELAYED, CANCELLED
    }

    @FunctionalInterface
    interface PassengerPriorityPolicy {
        int score(Passenger passenger);
    }

    @FunctionalInterface
    interface FlightMatcher {
        boolean matches(Passenger passenger, Flight flight);
    }

    static class Passenger {
        private final String id;
        private final String originalFlightId;
        private final String sourceAirport;
        private final String destinationAirport;
        private final LocalDateTime originalDeparture;
        private final LocalDateTime originalArrival;
        private final TicketCategory category;
        private final boolean connectingFlight;
        private final int checkedBags;
        private final int maximumDelayMinutes;
        private final LocalDateTime cancellationTime;

        Passenger(String id, String originalFlightId, String sourceAirport,
                  String destinationAirport, LocalDateTime originalDeparture,
                  LocalDateTime originalArrival, TicketCategory category,
                  boolean connectingFlight, int checkedBags, int maximumDelayMinutes,
                  LocalDateTime cancellationTime) {
            if (checkedBags < 0 || maximumDelayMinutes < 0
                    || !originalArrival.isAfter(originalDeparture)) {
                throw new IllegalArgumentException("Passenger travel limits are invalid.");
            }
            this.id = id;
            this.originalFlightId = originalFlightId;
            this.sourceAirport = sourceAirport;
            this.destinationAirport = destinationAirport;
            this.originalDeparture = originalDeparture;
            this.originalArrival = originalArrival;
            this.category = category;
            this.connectingFlight = connectingFlight;
            this.checkedBags = checkedBags;
            this.maximumDelayMinutes = maximumDelayMinutes;
            this.cancellationTime = cancellationTime;
        }
    }

    static class Flight {
        private final String id;
        private final String sourceAirport;
        private final String destinationAirport;
        private final LocalDateTime departure;
        private final LocalDateTime arrival;
        private final int initialSeats;
        private final int maximumBaggageCapacity;
        private final FlightStatus status;

        Flight(String id, String sourceAirport, String destinationAirport,
               LocalDateTime departure, LocalDateTime arrival, int availableSeats,
               int maximumBaggageCapacity, FlightStatus status) {
            if (availableSeats < 0 || maximumBaggageCapacity < 0
                    || !arrival.isAfter(departure)) {
                throw new IllegalArgumentException("Flight capacity or schedule is invalid.");
            }
            this.id = id;
            this.sourceAirport = sourceAirport;
            this.destinationAirport = destinationAirport;
            this.departure = departure;
            this.arrival = arrival;
            this.initialSeats = availableSeats;
            this.maximumBaggageCapacity = maximumBaggageCapacity;
            this.status = status;
        }
    }

    static class FlightCapacity {
        private final int initialSeats;
        private final AtomicInteger remainingSeats;

        FlightCapacity(int initialSeats) {
            this.initialSeats = initialSeats;
            this.remainingSeats = new AtomicInteger(initialSeats);
        }

        int remaining() {
            return remainingSeats.get();
        }

        boolean reserveSeat() {
            int current;
            do {
                current = remainingSeats.get();
                if (current <= 0) {
                    return false;
                }
            } while (!remainingSeats.compareAndSet(current, current - 1));
            return true;
        }
    }

    static class Reallocation {
        private final Passenger passenger;
        private final Flight flight;
        private final String reference;

        Reallocation(Passenger passenger, Flight flight, String reference) {
            this.passenger = passenger;
            this.flight = flight;
            this.reference = reference;
        }
    }

    static class ReallocationEngine {
        private final List<Flight> flights;
        private final Map<String, FlightCapacity> capacities = new ConcurrentHashMap<>();
        private final Set<String> processedPassengers = ConcurrentHashMap.newKeySet();
        private final Set<String> assignedPassengers = ConcurrentHashMap.newKeySet();
        private final Object allocationLock = new Object();
        private final LocalDateTime currentTime;
        private final FlightMatcher flightMatcher;
        private final BiPredicate<Passenger, Flight> seatAndBaggageCheck;
        private final Function<Passenger, List<Flight>> suitableFlights;
        private final Comparator<Flight> flightPreference;
        private final BinaryOperator<Flight> chooseBetterFlight;
        private final BiFunction<Passenger, Flight, Optional<Reallocation>> allocateSeat;
        private final Supplier<String> reallocationReference;

        ReallocationEngine(List<Flight> flights, LocalDateTime currentTime) {
            this.flights = flights;
            this.currentTime = currentTime;
            flights.forEach(flight ->
                    capacities.put(flight.id, new FlightCapacity(flight.initialSeats)));

            // FlightMatcher combines route, operating status, and both time-window rules.
            this.flightMatcher = (passenger, flight) -> {
                long departureDelay = Duration.between(
                        passenger.originalDeparture, flight.departure).toMinutes();
                LocalDateTime latestArrival = passenger.originalArrival
                        .plusMinutes(passenger.maximumDelayMinutes);
                return !flight.id.equals(passenger.originalFlightId)
                        && flight.sourceAirport.equals(passenger.sourceAirport)
                        && flight.destinationAirport.equals(passenger.destinationAirport)
                        && flight.status == FlightStatus.ACTIVE
                        && flight.departure.isAfter(currentTime)
                        && departureDelay >= 0
                        && departureDelay <= passenger.maximumDelayMinutes
                        && !flight.arrival.isAfter(latestArrival);
            };
            // Seat and baggage suitability is checked before a flight enters the candidate list.
            this.seatAndBaggageCheck = (passenger, flight) ->
                    capacities.get(flight.id).remaining() > 0
                            && passenger.checkedBags <= flight.maximumBaggageCapacity;
            this.suitableFlights = passenger -> flights.stream()
                    .filter(flight -> flightMatcher.matches(passenger, flight))
                    .filter(flight -> seatAndBaggageCheck.test(passenger, flight))
                    .collect(Collectors.toList());
            // The final tie-break favors the flight with more seats still available.
            this.flightPreference = Comparator.comparing((Flight flight) -> flight.arrival)
                    .thenComparing(flight -> flight.departure)
                    .thenComparing(Comparator.comparingInt(
                            (Flight flight) -> capacities.get(flight.id).remaining()).reversed());
            this.chooseBetterFlight = (first, second) ->
                    flightPreference.compare(first, second) <= 0 ? first : second;
            this.reallocationReference =
                    () -> "RCL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            this.allocateSeat = (passenger, flight) -> {
                // The lock keeps duplicate assignment checks and seat reservation atomic together.
                synchronized (allocationLock) {
                    if (assignedPassengers.contains(passenger.id)
                            || !flightMatcher.matches(passenger, flight)
                            || passenger.checkedBags > flight.maximumBaggageCapacity
                            || !capacities.get(flight.id).reserveSeat()) {
                        return Optional.empty();
                    }
                    assignedPassengers.add(passenger.id);
                    return Optional.of(new Reallocation(
                            passenger, flight, reallocationReference.get()));
                }
            };
        }

        Optional<Reallocation> reallocate(Passenger passenger) {
            // A repeated event cannot cause a second allocation or consume another seat.
            if (!processedPassengers.add(passenger.id)) {
                return Optional.empty();
            }
            List<Flight> candidates = suitableFlights.apply(passenger);
            while (!candidates.isEmpty()) {
                Optional<Flight> best = candidates.stream().reduce(chooseBetterFlight);
                if (!best.isPresent()) {
                    return Optional.empty();
                }
                Optional<Reallocation> allocation = allocateSeat.apply(passenger, best.get());
                if (allocation.isPresent()) {
                    return allocation;
                }
                // A concurrent booking may take the selected seat; retry the next suitable option.
                candidates.remove(best.get());
            }
            return Optional.empty();
        }

        int remainingSeats(Flight flight) {
            return capacities.get(flight.id).remaining();
        }

        int initialSeats(Flight flight) {
            return capacities.get(flight.id).initialSeats;
        }
    }

    private static int priorityScore(Passenger passenger) {
        int score;
        switch (passenger.category) {
            case FIRST:
                score = 100;
                break;
            case BUSINESS:
                score = 70;
                break;
            default:
                score = 40;
        }
        if (passenger.connectingFlight) {
            score += 30;
        }
        long cancellationNotice = Duration.between(
                passenger.cancellationTime, passenger.originalDeparture).toMinutes();
        if (cancellationNotice >= 0 && cancellationNotice <= 120) {
            score += 20;
        }
        return score;
    }

    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now().withSecond(0).withNano(0);
        LocalDateTime originalDeparture = now.plusHours(2);
        LocalDateTime originalArrival = originalDeparture.plusHours(4);
        // Flight records stay immutable; their separate capacity counters track reservations.
        List<Flight> flights = Arrays.asList(
                new Flight("AI201", "JFK", "LAX", originalDeparture, originalArrival,
                        0, 10, FlightStatus.CANCELLED),
                new Flight("AI305", "JFK", "LAX", originalDeparture.plusMinutes(30),
                        originalArrival.plusMinutes(35), 5, 10, FlightStatus.ACTIVE),
                new Flight("AI310", "JFK", "LAX", originalDeparture.plusMinutes(60),
                        originalArrival.plusMinutes(70), 8, 10, FlightStatus.ACTIVE),
                new Flight("AI311", "JFK", "LAX", originalDeparture.plusMinutes(90),
                        originalArrival.plusMinutes(100), 2, 10, FlightStatus.ACTIVE),
                new Flight("AI399", "JFK", "LAX", originalDeparture.plusMinutes(20),
                        originalArrival.plusMinutes(25), 6, 10, FlightStatus.DELAYED)
        );
        List<Passenger> passengers = new ArrayList<>();
        for (int index = 1; index <= 20; index++) {
            TicketCategory category = index % 5 == 0 ? TicketCategory.FIRST
                    : index % 3 == 0 ? TicketCategory.BUSINESS : TicketCategory.ECONOMY;
            passengers.add(new Passenger("P" + (100 + index), "AI201", "JFK", "LAX",
                    originalDeparture, originalArrival, category, index % 3 == 0,
                    index % 4, 120, originalDeparture.minusMinutes(45)));
        }

        // Duplicate passenger IDs are rejected before the priority queue is built.
        Set<String> passengerIds = new HashSet<>();
        passengers.forEach(passenger -> {
            if (!passengerIds.add(passenger.id)) {
                throw new IllegalArgumentException("Duplicate passenger ID: " + passenger.id);
            }
        });

        PassengerPriorityPolicy priorityPolicy = FlightDisruptionSystem::priorityScore;
        Comparator<Passenger> priorityOrder = Comparator
                .comparingInt(priorityPolicy::score).reversed()
                .thenComparing(passenger -> passenger.id);
        List<Passenger> prioritizedPassengers = passengers.stream()
                .sorted(priorityOrder)
                .collect(Collectors.toList());
        ReallocationEngine engine = new ReallocationEngine(flights, now);
        List<Reallocation> successful = new ArrayList<>();
        List<Passenger> awaitingAssistance = new ArrayList<>();

        // Priority order ensures scarce seats are offered to the most affected travelers first.
        for (Passenger passenger : prioritizedPassengers) {
            Optional<Reallocation> allocation = engine.reallocate(passenger);
            if (allocation.isPresent()) {
                successful.add(allocation.get());
            } else {
                awaitingAssistance.add(passenger);
            }
        }

        System.out.println("========== FLIGHT DISRUPTION REPORT ==========");
        successful.forEach(reallocation -> {
            System.out.println("Passenger: " + reallocation.passenger.id);
            System.out.println("Original Flight: " + reallocation.passenger.originalFlightId);
            System.out.println("Priority Score: " + priorityPolicy.score(reallocation.passenger));
            System.out.println("Alternative Flight: " + reallocation.flight.id);
            System.out.println("Reference: " + reallocation.reference);
            System.out.println("Status: REALLOCATED");
        });
        awaitingAssistance.forEach(passenger -> {
            System.out.println("Passenger: " + passenger.id);
            System.out.println("Original Flight: " + passenger.originalFlightId);
            System.out.println("Priority Score: " + priorityPolicy.score(passenger));
            System.out.println("Alternative Flight: NOT AVAILABLE");
            System.out.println("Status: MANUAL ASSISTANCE REQUIRED");
        });

        Map<String, Long> allocationsByFlight = successful.stream()
                .collect(Collectors.groupingBy(reallocation -> reallocation.flight.id,
                        LinkedHashMap::new, Collectors.counting()));
        System.out.println("========== FLIGHT CAPACITY SUMMARY ==========");
        flights.stream().filter(flight -> flight.initialSeats > 0).forEach(flight -> {
            long assignedCount = allocationsByFlight.getOrDefault(flight.id, 0L);
            System.out.println("Flight " + flight.id);
            System.out.println("Initially Available Seats: " + engine.initialSeats(flight));
            System.out.println("Allocated Passengers: " + assignedCount);
            System.out.println("Remaining Seats: " + engine.remainingSeats(flight));
        });
        System.out.println("Total Passengers: " + passengers.size());
        System.out.println("Successfully Reallocated: " + successful.size());
        System.out.println("Manual Assistance Required: " + awaitingAssistance.size());
        System.out.println("Total Unallocated Passengers: " + awaitingAssistance.size());
    }
}
