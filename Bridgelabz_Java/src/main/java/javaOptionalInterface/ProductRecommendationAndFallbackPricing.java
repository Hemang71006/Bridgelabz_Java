package javaOptionalInterface;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Problem 3: Product Recommendation and Fallback Pricing
 * Problem Statement: Retrieve available products and choose a valid promotional or original price.
 * Scenario: An online store must handle missing products and invalid offers without null checks.
 * Author: Hemang
 */
public class ProductRecommendationAndFallbackPricing {

    static class Product {
        private final String id;
        private final String name;
        private final double originalPrice;
        private final Double promotionalPrice;
        private final boolean available;

        Product(String id, String name, double originalPrice,
                Double promotionalPrice, boolean available) {
            if (originalPrice <= 0 || (promotionalPrice != null && promotionalPrice < 0)) {
                throw new IllegalArgumentException("Product prices are invalid.");
            }
            this.id = id;
            this.name = name;
            this.originalPrice = originalPrice;
            this.promotionalPrice = promotionalPrice;
            this.available = available;
        }

        Optional<Double> promotionalPrice() {
            // An absent promotion stays distinct from a promotion with an invalid amount.
            return Optional.ofNullable(promotionalPrice);
        }
    }

    static class ProductRepository {
        private final Map<String, Product> products = new LinkedHashMap<>();

        void add(Product product) {
            products.put(product.id, product);
        }

        Optional<Product> findById(String productId) {
            // The repository communicates an unknown product as Optional.empty().
            return Optional.ofNullable(products.get(productId));
        }
    }

    public static void main(String[] args) {
        ProductRepository repository = new ProductRepository();
        repository.add(new Product("PR101", "Laptop", 80000, 70000.0, true));
        repository.add(new Product("PR102", "Mobile", 30000, null, true));
        repository.add(new Product("PR103", "Headphones", 5000, 6000.0, true));
        repository.add(new Product("PR104", "Monitor", 15000, 12000.0, false));

        System.out.println("========== PRODUCT SEARCH ==========");
        for (String id : Arrays.asList("PR101", "PR102", "PR103", "PR104", "PR105")) {
            Optional<Product> found = repository.findById(id);
            // map extracts a display name while preserving a useful missing-product label.
            String name = found.map(product -> product.name)
                    .orElseGet(() -> id);
            if (!found.isPresent()) {
                System.out.println("\nProduct: " + name);
                System.out.println("Status: PRODUCT NOT FOUND");
                System.out.println("Fallback: No product information available.");
                continue;
            }

            Optional<Product> available = found.filter(product -> product.available);
            if (!available.isPresent()) {
                System.out.println("\nProduct: " + name);
                System.out.println("Status: NOT AVAILABLE");
                continue;
            }

            // This get is guarded by the isPresent check immediately above.
            Product product = available.get();
            // flatMap avoids nesting while reading the Optional promotion from Product.
            Optional<Double> validPromotion = available
                    .flatMap(Product::promotionalPrice)
                    .filter(price -> price < product.originalPrice);
            // Preserve a distinct label for absent promotions and invalid offers.
            String promotionLabel = product.promotionalPrice()
                    .map(price -> validPromotion.isPresent()
                            ? String.valueOf(price) : "Invalid Offer")
                    .orElse("Not Available");
            // orElseGet supplies the original price only when no valid offer exists.
            double finalPrice = validPromotion.orElseGet(() -> product.originalPrice);

            // Print the original and selected prices together for an auditable recommendation.
            System.out.println("\nProduct: " + name);
            System.out.println("Original Price: " + product.originalPrice);
            System.out.println("Promotional Price: " + promotionLabel);
            System.out.println("Final Price: " + finalPrice);
        }
    }
}
