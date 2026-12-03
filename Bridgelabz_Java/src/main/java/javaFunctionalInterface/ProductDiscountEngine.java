package javaFunctionalInterface;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/**
 * Problem 3: Dynamic Product Discount Engine
 * Combine membership and category policies into a reusable product-pricing pipeline.
 * Apply a capped percentage discount followed by a one-time flat reduction for higher-priced items.
 *
 * Author : Hemang
 */
public class ProductDiscountEngine {

    enum Membership {
        REGULAR, SILVER, GOLD, PLATINUM
    }

    enum Category {
        ELECTRONICS, FASHION, GROCERY
    }

    @FunctionalInterface
    interface DiscountPolicy {
        double discountPercentage(Product product);
    }

    static class Product {
        private final String id;
        private final String name;
        private final Category category;
        private final BigDecimal originalPrice;
        private final Membership membership;

        Product(String id, String name, Category category, String originalPrice,
                Membership membership) {
            this.originalPrice = new BigDecimal(originalPrice);
            if (this.originalPrice.signum() <= 0) {
                throw new IllegalArgumentException("Product price must be positive.");
            }
            this.id = id;
            this.name = name;
            this.category = category;
            this.membership = membership;
        }
    }

    private static String formatMoney(double amount) {
        return BigDecimal.valueOf(amount).setScale(2, RoundingMode.HALF_UP)
                .stripTrailingZeros().toPlainString();
    }

    public static void main(String[] args) {
        // Invoices cover membership tiers and category-specific discount combinations.
        List<Product> products = Arrays.asList(
                new Product("PR101", "Laptop", Category.ELECTRONICS,
                        "80000", Membership.PLATINUM),
                new Product("PR102", "Shirt", Category.FASHION,
                        "2000", Membership.GOLD),
                new Product("PR103", "Rice Pack", Category.GROCERY,
                        "1200", Membership.SILVER),
                new Product("PR104", "Headphones", Category.ELECTRONICS,
                        "6000", Membership.REGULAR)
        );

        // Membership policy is independent from category discount rules.
        DiscountPolicy membershipPolicy = product -> {
            switch (product.membership) {
                case SILVER:
                    return 5;
                case GOLD:
                    return 10;
                case PLATINUM:
                    return 15;
                default:
                    return 0;
            }
        };
        // Category pricing can change without rewriting the membership policy.
        Function<Product, Double> categoryDiscount = product -> {
            switch (product.category) {
                case ELECTRONICS:
                    return 5.0;
                case FASHION:
                    return 10.0;
                case GROCERY:
                    return 2.0;
                default:
                    return 0.0;
            }
        };

        // BinaryOperator combines the two percentages and enforces the 25% ceiling.
        BinaryOperator<Double> combineDiscounts =
                (membershipRate, categoryRate) -> Math.min(25.0, membershipRate + categoryRate);
        Function<Product, Double> totalDiscount = product ->
                combineDiscounts.apply(membershipPolicy.discountPercentage(product),
                        categoryDiscount.apply(product));
        // BiFunction applies a percentage to the original price as a distinct stage.
        BiFunction<Double, Double, Double> applyPercentage =
                (price, percentage) -> price * (1.0 - percentage / 100.0);
        // The extra $100 reduction is applied once, and only above the stated threshold.
        UnaryOperator<Double> largeOrderDiscount =
                price -> price > 5000.0 ? price - 100.0 : price;
        Function<Product, Double> finalPrice = product ->
                applyPercentage.apply(product.originalPrice.doubleValue(),
                        totalDiscount.apply(product));
        Function<Product, Double> pricingPipeline =
                finalPrice.andThen(largeOrderDiscount).andThen(price -> Math.max(0.0, price));

        // Rounding is applied only when formatting invoice values for display.
        System.out.println("========== FESTIVE PRODUCT INVOICES ==========");
        products.forEach(product -> {
            double membershipRate = membershipPolicy.discountPercentage(product);
            double categoryRate = categoryDiscount.apply(product);
            double finalAmount = pricingPipeline.apply(product);
            System.out.println("\nProduct: " + product.name);
            System.out.println("Original Price: " + formatMoney(product.originalPrice.doubleValue()));
            System.out.println("Membership Discount: " + formatMoney(membershipRate) + "%");
            System.out.println("Category Discount: " + formatMoney(categoryRate) + "%");
            System.out.println("Total Discount: " + formatMoney(totalDiscount.apply(product)) + "%");
            System.out.println("Final Price: " + formatMoney(finalAmount));
        });
    }
}
