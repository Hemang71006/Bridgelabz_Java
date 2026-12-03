package javaCollections.javaSets;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Problem 8 (Sets - Unique Products by ID)
 * Use object equality to keep one product per product ID.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class UniqueProductCatalog {

    static class Product {
        private final String productId;
        private final String name;

        Product(String productId, String name) {
            this.productId = productId;
            this.name = name;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return productId.equals(product.productId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(productId);
        }

        @Override
        public String toString() {
            return productId + " - " + name;
        }
    }

    public static void main(String[] args) {
        // HashSet uses equals and hashCode to identify duplicate product IDs.
        Set<Product> catalog = new HashSet<>();
        catalog.add(new Product("P-101", "Notebook"));
        catalog.add(new Product("P-102", "Pen"));
        catalog.add(new Product("P-101", "Notebook - duplicate record"));

        System.out.println("Unique products: " + catalog);
    }
}
