package javaOptionalInterface;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Problem 1: Customer Account Recovery System
 * Problem Statement: Retrieve a bank account by mobile number and handle missing or inactive accounts safely.
 * Scenario: Customers can search accounts, while absent records receive a temporary guest response.
 * Author: Hemang
 */
public class CustomerAccountRecoverySystem {

    static class Account {
        private final String id;
        private final String customer;
        private final String mobile;
        private final String type;
        private final BigDecimal balance;
        private final String status;
        private final boolean guest;

        Account(String id, String customer, String mobile, String type,
                BigDecimal balance, String status, boolean guest) {
            this.id = id;
            this.customer = customer;
            this.mobile = mobile;
            this.type = type;
            this.balance = balance;
            this.status = status;
            this.guest = guest;
        }

        static Account guest() {
            return new Account("GUEST", "Guest", "", "TEMPORARY",
                    BigDecimal.ZERO, "GUEST", true);
        }

        boolean isActive() {
            // Only ACTIVE accounts may proceed to transaction-related actions.
            return "ACTIVE".equals(status);
        }

        void display() {
            System.out.println("Customer: " + customer);
            System.out.println("Account ID: " + id);
            System.out.println("Account Type: " + type);
            System.out.println("Balance: " + balance.toPlainString());
            System.out.println("Status: " + status);
        }
    }

    static class AccountRepository {
        private final Map<String, Account> accountsByMobile = new HashMap<>();

        void add(Account account) {
            // Validate before inserting so malformed mobiles never become search keys.
            if (!account.mobile.matches("\\d{10}")) {
                throw new IllegalArgumentException("Mobile number must contain 10 digits.");
            }
            if (accountsByMobile.putIfAbsent(account.mobile, account) != null) {
                throw new IllegalArgumentException("Duplicate mobile number: " + account.mobile);
            }
        }

        Optional<Account> findByMobileNumber(String mobileNumber) {
            // Return an Optional so callers never need a repository null check.
            return Optional.ofNullable(accountsByMobile.get(mobileNumber));
        }
    }

    public static void main(String[] args) {
        AccountRepository repository = new AccountRepository();
        repository.add(new Account("A101", "Rahul", "9876543210", "SAVINGS",
                new BigDecimal("50000"), "ACTIVE", false));
        repository.add(new Account("A102", "Priya", "9876543211", "CURRENT",
                new BigDecimal("75000"), "INACTIVE", false));
        repository.add(new Account("A103", "Arjun", "9876543212", "SAVINGS",
                new BigDecimal("25000"), "ACTIVE", false));

        System.out.println("========== ACCOUNT SEARCH ==========");
        for (String mobile : Arrays.asList("9876543210", "9876543211", "9876543215")) {
            // ofNullable represents a lookup that may not find an account.
            Optional<Account> result = repository.findByMobileNumber(mobile);
            // A guest response is created only when the repository has no match.
            Account response = result.orElseGet(Account::guest);
            System.out.println("\nMobile: " + mobile);
            System.out.println("Account Found: " + (response.guest ? "NO" : "YES"));

            if (response.guest) {
                // The fallback object signals a missing account without inventing account data.
                System.out.println("Message: Account not found.");
                System.out.println("Guest Response: Temporary guest session created");
            } else {
                // filter and ifPresent expose only active accounts for transactions.
                Optional<Account> activeAccount = result.filter(Account::isActive);
                // Show the stored account before reporting its transaction eligibility.
                response.display();
                if (!activeAccount.isPresent()) {
                    System.out.println("Message: Account is not available for transactions.");
                } else {
                    activeAccount.ifPresent(account ->
                            System.out.println("Transaction Access: AVAILABLE"));
                }
            }
        }
    }
}
