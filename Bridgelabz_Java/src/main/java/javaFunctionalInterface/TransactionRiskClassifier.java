package javaFunctionalInterface;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Problem 1: Smart Banking - Transaction Risk Classification
 * Identify suspicious transactions separately from their risk classification.
 * Validate transaction data, then report unusual amounts and debit overdrafts.
 *
 * Author : Hemang
 */
public class TransactionRiskClassifier {

    enum TransactionType {
        CREDIT, DEBIT
    }

    static class Transaction {
        private final String id;
        private final String accountHolder;
        private final BigDecimal amount;
        private final TransactionType type;
        private final BigDecimal accountBalance;

        Transaction(String id, String accountHolder, String amount,
                    TransactionType type, String accountBalance) {
            if (id == null || id.trim().isEmpty()
                    || accountHolder == null || accountHolder.trim().isEmpty()
                    || type == null) {
                throw new IllegalArgumentException("Transaction details are required.");
            }
            this.amount = new BigDecimal(amount);
            this.accountBalance = new BigDecimal(accountBalance);
            if (this.amount.signum() <= 0 || this.accountBalance.signum() < 0) {
                throw new IllegalArgumentException("Amount must be positive and balance non-negative.");
            }
            this.id = id;
            this.accountHolder = accountHolder;
            this.type = type;
        }
    }

    public static void main(String[] args) {
        // Each record contains the fields used for validation, risk, and risk level.
        List<Transaction> transactions = Arrays.asList(
                new Transaction("T101", "Asha", "8500", TransactionType.DEBIT, "40000"),
                new Transaction("T102", "Rahul", "65000", TransactionType.DEBIT, "100000"),
                new Transaction("T103", "Meera", "12000", TransactionType.CREDIT, "20000"),
                new Transaction("T104", "Dev", "45000", TransactionType.DEBIT, "50000"),
                new Transaction("T105", "Priya", "12000", TransactionType.DEBIT, "100000"),
                new Transaction("T106", "Karan", "52000", TransactionType.CREDIT, "30000"),
                new Transaction("T107", "Nisha", "4000", TransactionType.DEBIT, "3000"),
                new Transaction("T108", "Ishaan", "25000", TransactionType.CREDIT, "25000"),
                new Transaction("T109", "Ritu", "10000", TransactionType.DEBIT, "20000"),
                new Transaction("T110", "Vikram", "49000", TransactionType.DEBIT, "70000")
        );

        // A set prevents the same transaction ID from being processed twice.
        Set<String> transactionIds = new HashSet<>();
        // Reject malformed input before the reusable transaction policies run.
        transactions.forEach(transaction -> {
            if (!transactionIds.add(transaction.id)) {
                throw new IllegalArgumentException("Duplicate transaction ID: " + transaction.id);
            }
        });

        // Predicate composes the independent suspicious-transaction rules.
        Predicate<Transaction> isSuspicious = transaction ->
                transaction.amount.compareTo(new BigDecimal("50000")) > 0
                        || transaction.amount.compareTo(
                        transaction.accountBalance.multiply(new BigDecimal("0.80"))) > 0
                        || (transaction.type == TransactionType.DEBIT
                        && transaction.accountBalance.compareTo(transaction.amount) < 0);

        // Function maps each amount to a reusable risk category.
        // The classification cutoffs are independent from the suspicious flag.
        Function<Transaction, String> classifyRisk = transaction -> {
            if (transaction.amount.compareTo(new BigDecimal("10000")) < 0) {
                return "LOW";
            }
            return transaction.amount.compareTo(new BigDecimal("50000")) <= 0
                    ? "MEDIUM" : "HIGH";
        };

        // Consumer owns the output format for flagged transaction records.
        Consumer<Transaction> printSuspicious = transaction -> {
            System.out.println("Transaction ID: " + transaction.id);
            System.out.println("Holder: " + transaction.accountHolder);
            System.out.println("Amount: " + transaction.amount.toPlainString());
            System.out.println("Risk Level: " + classifyRisk.apply(transaction));
            System.out.println("Status: SUSPICIOUS");
            System.out.println();
        };

        System.out.println("========== TRANSACTION MONITORING ==========");
        transactions.forEach(transaction -> {
            if (isSuspicious.test(transaction)) {
                printSuspicious.accept(transaction);
            } else {
                System.out.println("Transaction ID: " + transaction.id
                        + " | Risk Level: " + classifyRisk.apply(transaction)
                        + " | Status: NORMAL");
            }
        });
    }
}
