package javaOptionalInterface;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Problem 8: Multi-Level Supplier Contact Resolution
 * Problem Statement: Resolve a reachable contact through a primary-first Optional fallback chain.
 * Scenario: Procurement selects a contact from an active, highly rated supplier for urgent orders.
 * Author: Hemang
 */
public class MultiLevelSupplierContactResolution {

    static class Contact {
        private final String name;
        private final String phone;
        private final boolean available;

        Contact(String name, String phone, boolean available) {
            // Validate contact data when it enters the supplier directory.
            if (phone == null || !phone.matches("\\d{10}")) {
                throw new IllegalArgumentException("Contact phone must contain 10 digits.");
            }
            this.name = name;
            this.phone = phone;
            this.available = available;
        }
    }

    static class Supplier {
        private final String id;
        private final String name;
        private final String category;
        private final String status;
        private final Contact primary;
        private final Contact secondary;
        private final double rating;

        Supplier(String id, String name, String category, String status,
                 Contact primary, Contact secondary, double rating) {
            if (rating < 0 || rating > 5) {
                throw new IllegalArgumentException("Supplier rating must be between 0 and 5.");
            }
            this.id = id;
            this.name = name;
            this.category = category;
            this.status = status;
            this.primary = primary;
            this.secondary = secondary;
            this.rating = rating;
        }

        Optional<Contact> primaryContact() {
            // ofNullable turns an unregistered primary contact into an empty result.
            return Optional.ofNullable(primary);
        }

        Optional<Contact> secondaryContact() {
            // The secondary entry may be absent and is checked only after the primary.
            return Optional.ofNullable(secondary);
        }

        Optional<Contact> bestContact() {
            // Prefer a usable primary; evaluate the secondary only if it cannot be used.
            return primaryContact().filter(contact -> contact.available)
                    .map(Optional::of)
                    .orElseGet(() -> secondaryContact().filter(contact -> contact.available));
        }
    }

    public static void main(String[] args) {
        List<Supplier> suppliers = Arrays.asList(
                new Supplier("S101", "ABC Metals", "STEEL", "ACTIVE",
                        new Contact("Rahul", "9876543210", true),
                        new Contact("Priya", "9876543212", true), 4.5),
                new Supplier("S102", "Global Steel", "STEEL", "ACTIVE",
                        new Contact("Arjun", "9876543213", false),
                        new Contact("Sneha", "9876543211", true), 4.8),
                new Supplier("S103", "Metro Metals", "STEEL", "INACTIVE",
                        new Contact("Kiran", "9876543214", true), null, 4.9),
                new Supplier("S104", "Prime Materials", "STEEL", "ACTIVE",
                        null, null, 4.2));

        System.out.println("========== SUPPLIER CONTACT RESOLUTION ==========");
        for (Supplier supplier : suppliers) {
            System.out.println("\nSupplier: " + supplier.name);
            // Inactive suppliers are excluded before their contacts are considered.
            if (!"ACTIVE".equals(supplier.status)) {
                System.out.println("Status: SUPPLIER INACTIVE");
                continue;
            }

            // flatMap keeps an unavailable contact distinct from a missing supplier.
            Optional<Contact> selected = Optional.of(supplier).flatMap(Supplier::bestContact);
            if (selected.isPresent()) {
                String contactType = supplier.primaryContact()
                        .filter(contact -> contact.available).isPresent()
                        ? "PRIMARY" : "SECONDARY";
                selected.ifPresent(contact -> {
                    System.out.println("Selected Contact: " + contact.name);
                    System.out.println("Contact Type: " + contactType);
                    System.out.println("Phone: " + contact.phone);
                });
            } else {
                System.out.println("Status: NO AVAILABLE CONTACT");
            }
        }

        // Filter active suppliers with a contact, then choose the highest-rated one.
        Optional<Supplier> best = suppliers.stream()
                .filter(supplier -> "ACTIVE".equals(supplier.status))
                .filter(supplier -> supplier.category.equals("STEEL"))
                .filter(supplier -> supplier.bestContact().isPresent())
                .max(Comparator.comparingDouble(supplier -> supplier.rating));
        // map reads the chosen contact name without requiring a nullable fallback.
        best.ifPresent(supplier -> {
            System.out.println("\n========== BEST SUPPLIER ==========");
            System.out.println("Supplier: " + supplier.name);
            System.out.println("Rating: " + supplier.rating);
            supplier.bestContact().map(contact -> contact.name)
                    .ifPresent(name -> System.out.println("Selected Contact: " + name));
        });
    }
}
