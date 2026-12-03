package javaOptionalInterface;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Problem 9: Intelligent Payment Routing and Recovery Engine
 * Problem Statement: Resolve a valid payment instrument, route to compatible providers, and report recoveries.
 * Scenario: A payment gateway must handle expired cards, insufficient balances, and provider failures safely.
 * Author: Hemang
 */
public class IntelligentPaymentRoutingAndRecoveryEngine {

    static class PaymentInstrument {
        private final String id;
        private final String type;
        private final BigDecimal balance;
        private final BigDecimal transactionLimit;
        private final LocalDate expiryDate;
        private final boolean verified;

        PaymentInstrument(String id, String type, String balance, String limit,
                          LocalDate expiryDate, boolean verified) {
            this.id = id;
            this.type = type;
            this.balance = new BigDecimal(balance);
            this.transactionLimit = new BigDecimal(limit);
            this.expiryDate = expiryDate;
            this.verified = verified;
        }

        boolean canPay(BigDecimal amount, LocalDate today) {
            // A payment instrument must be verified, unexpired, funded, and within its own limit.
            return verified && !expiryDate.isBefore(today)
                    && balance.compareTo(amount) >= 0
                    && transactionLimit.compareTo(amount) >= 0;
        }
    }

    static class Customer {
        private final String id;
        private final String name;
        private final PaymentInstrument primary;
        private final PaymentInstrument secondary;
        private final PaymentInstrument wallet;

        Customer(String id, String name, PaymentInstrument primary,
                 PaymentInstrument secondary, PaymentInstrument wallet) {
            this.id = id;
            this.name = name;
            this.primary = primary;
            this.secondary = secondary;
            this.wallet = wallet;
        }

        Optional<PaymentInstrument> primary() {
            return Optional.ofNullable(primary);
        }

        Optional<PaymentInstrument> secondary() {
            return Optional.ofNullable(secondary);
        }

        Optional<PaymentInstrument> wallet() {
            // The wallet is exposed as an Optional because some customers have none.
            return Optional.ofNullable(wallet);
        }
    }

    static class PaymentProvider {
        private final String id;
        private final String name;
        private final Set<String> supportedTypes;
        private final BigDecimal transactionLimit;
        private final boolean active;
        private final double successRate;
        private final boolean simulatedSuccess;

        PaymentProvider(String id, String name, Set<String> supportedTypes,
                        String limit, boolean active, double successRate,
                        boolean simulatedSuccess) {
            this.id = id;
            this.name = name;
            this.supportedTypes = supportedTypes;
            this.transactionLimit = new BigDecimal(limit);
            this.active = active;
            this.successRate = successRate;
            this.simulatedSuccess = simulatedSuccess;
        }
    }

    static class PaymentRequest {
        private final String transactionId;
        private final String customerId;
        private final BigDecimal amount;

        PaymentRequest(String transactionId, String customerId, String amount) {
            this.transactionId = transactionId;
            this.customerId = customerId;
            this.amount = new BigDecimal(amount);
        }
    }

    static class PaymentResult {
        private final PaymentRequest request;
        private final Customer customer;
        private final boolean successful;
        private final String reason;
        private final Optional<PaymentInstrument> instrument;
        private final Optional<PaymentProvider> provider;
        private final boolean fallbackInstrument;
        private final List<PaymentProvider> attemptedProviders;

        PaymentResult(PaymentRequest request, Customer customer, boolean successful,
                      String reason, Optional<PaymentInstrument> instrument,
                      Optional<PaymentProvider> provider, boolean fallbackInstrument,
                      List<PaymentProvider> attemptedProviders) {
            this.request = request;
            this.customer = customer;
            this.successful = successful;
            this.reason = reason;
            this.instrument = instrument;
            this.provider = provider;
            this.fallbackInstrument = fallbackInstrument;
            this.attemptedProviders = attemptedProviders;
        }
    }

    static class PaymentInstrumentResolver {
        Optional<PaymentInstrument> resolve(Customer customer, BigDecimal amount,
                                            LocalDate today) {
            // Each fallback is lazy, so lower-priority instruments are checked only as needed.
            return customer.primary().filter(instrument -> instrument.canPay(amount, today))
                    .map(Optional::of)
                    .orElseGet(() -> customer.secondary()
                            .filter(instrument -> instrument.canPay(amount, today))
                            .map(Optional::of)
                            .orElseGet(() -> customer.wallet()
                                    .filter(instrument -> instrument.canPay(amount, today))));
        }
    }

    static class PaymentProcessor {
        private final List<PaymentProvider> providers;
        private final Set<String> processedTransactionIds = new HashSet<>();

        PaymentProcessor(List<PaymentProvider> providers) {
            this.providers = providers;
        }

        PaymentResult process(PaymentRequest request, Customer customer,
                              PaymentInstrumentResolver resolver, LocalDate today) {
            // Record the ID before processing so duplicate requests cannot be charged twice.
            if (!processedTransactionIds.add(request.transactionId)) {
                return new PaymentResult(request, customer, false,
                        "Duplicate transaction ID", Optional.empty(),
                        Optional.empty(), false, Collections.emptyList());
            }
            if (request.amount.signum() <= 0) {
                return new PaymentResult(request, customer, false,
                        "Payment amount must be positive", Optional.empty(),
                        Optional.empty(), false, Collections.emptyList());
            }

            // Resolve an eligible instrument before selecting any payment provider.
            Optional<PaymentInstrument> selected = resolver.resolve(customer, request.amount, today);
            if (!selected.isPresent()) {
                return new PaymentResult(request, customer, false,
                        "No valid payment instrument found", Optional.empty(),
                        Optional.empty(), false, Collections.emptyList());
            }

            PaymentInstrument instrument = selected.get();
            List<PaymentProvider> eligibleProviders = providers.stream()
                    .filter(provider -> provider.active)
                    .filter(provider -> provider.supportedTypes.contains(instrument.type))
                    .filter(provider -> provider.transactionLimit.compareTo(request.amount) >= 0)
                    .sorted(Comparator.comparingDouble(
                            (PaymentProvider provider) -> provider.successRate).reversed())
                    .collect(Collectors.toList());

            // An empty provider list is a different failure from an invalid instrument.
            // Try compatible providers by success rate and stop immediately after success.
            List<PaymentProvider> attemptedProviders = new ArrayList<>();
            for (PaymentProvider provider : eligibleProviders) {
                // Record each provider attempt so recovery analytics can calculate its rate.
                attemptedProviders.add(provider);
                if (provider.simulatedSuccess) {
                    return new PaymentResult(request, customer, true, "SUCCESS",
                            selected, Optional.of(provider), !instrument.id.equals(customer.primary()
                            .map(primary -> primary.id).orElse("")), attemptedProviders);
                }
            }
            return new PaymentResult(request, customer, false, "All eligible providers failed",
                    selected, Optional.empty(), !instrument.id.equals(customer.primary()
                    .map(primary -> primary.id).orElse("")), attemptedProviders);
        }
    }

    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, 12, 2);
        Map<String, Customer> customers = new LinkedHashMap<>();
        customers.put("C101", new Customer("C101", "Rahul",
                new PaymentInstrument("Card101", "CARD", "50000", "20000",
                        LocalDate.of(2025, 1, 1), true),
                new PaymentInstrument("Card102", "CARD", "50000", "20000",
                        LocalDate.of(2027, 5, 1), true),
                new PaymentInstrument("Wallet101", "WALLET", "10000", "10000",
                        LocalDate.of(2030, 1, 1), true)));
        customers.put("C102", new Customer("C102", "Priya",
                new PaymentInstrument("Card201", "CARD", "2000", "10000",
                        LocalDate.of(2027, 4, 1), true), null,
                new PaymentInstrument("Wallet201", "WALLET", "10000", "10000",
                        LocalDate.of(2030, 1, 1), true)));
        customers.put("C103", new Customer("C103", "Arjun", null, null, null));

        List<PaymentProvider> providers = Arrays.asList(
                new PaymentProvider("PG101", "PayFast",
                        new HashSet<>(Arrays.asList("CARD", "WALLET")),
                        "20000", true, 95, true),
                new PaymentProvider("PG102", "SecurePay",
                        new HashSet<>(Arrays.asList("CARD", "WALLET")),
                        "10000", true, 98, true),
                new PaymentProvider("PG103", "QuickMoney",
                        new HashSet<>(Collections.singletonList("CARD")),
                        "50000", false, 99, true));

        List<PaymentRequest> requests = Arrays.asList(
                new PaymentRequest("T101", "C101", "15000"),
                new PaymentRequest("T102", "C102", "5000"),
                new PaymentRequest("T103", "C103", "2000"));
        PaymentInstrumentResolver resolver = new PaymentInstrumentResolver();
        PaymentProcessor processor = new PaymentProcessor(providers);
        List<PaymentResult> results = new ArrayList<>();

        for (PaymentRequest request : requests) {
            Customer customer = customers.get(request.customerId);
            PaymentResult result = processor.process(request, customer, resolver, today);
            results.add(result);
            System.out.println("\nTransaction: " + request.transactionId);
            System.out.println("Customer: " + customer.name);
            result.instrument.ifPresent(instrument ->
                    System.out.println("Instrument: " + instrument.id));
            result.provider.ifPresent(provider ->
                    System.out.println("Selected Provider: " + provider.name));
            System.out.println("Payment Status: " + (result.successful ? "SUCCESS" : "FAILED"));
            if (!result.successful) {
                System.out.println("Reason: " + result.reason);
            }
            System.out.println("Amount: " + request.amount.toPlainString());
            if (result.fallbackInstrument) {
                System.out.println("Recovery: FALLBACK INSTRUMENT USED");
            }
        }

        // Count successes from the immutable result records for the recovery report.
        // Stream summaries aggregate results without altering customer or instrument records.
        long successes = results.stream().filter(result -> result.successful).count();
        BigDecimal successfulValue = results.stream()
                .filter(result -> result.successful)
                .map(result -> result.request.amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, Long> providerAttempts = results.stream()
                .flatMap(result -> result.attemptedProviders.stream())
                .collect(Collectors.groupingBy(provider -> provider.name, Collectors.counting()));
        Map<String, Long> providerSuccesses = results.stream()
                .filter(result -> result.successful)
                .collect(Collectors.groupingBy(
                        result -> result.provider.map(provider -> provider.name).orElse("NONE"),
                        Collectors.counting()));
        // Divide successes by recorded attempts to report a per-provider success percentage.
        Map<String, Double> providerSuccessRates = providerAttempts.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry ->
                        100.0 * providerSuccesses.getOrDefault(entry.getKey(), 0L)
                                / entry.getValue()));
        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Total Transactions: " + results.size());
        System.out.println("Successful: " + successes);
        System.out.println("Failed: " + (results.size() - successes));
        System.out.println("Fallback Instrument Usage: "
                + results.stream().filter(result -> result.fallbackInstrument).count());
        System.out.println("Fallback Provider Usage: "
                + results.stream().filter(result -> result.attemptedProviders.size() > 1).count());
        System.out.println("Successful Transaction Value: " + successfulValue.toPlainString());
        System.out.println("Provider Success Rates: " + providerSuccessRates);
    }
}
