package javaAbstraction;

/**
 * Problem 9: Payment Processing System
 *
 * Demonstrates an abstract payment method with different fee
 * calculations and runtime polymorphism.
 *
 * Author : Hemang
 * Date : 03-10-2026
 */
public class PaymentProcessingSystem {

    // Keep payment details common while requiring each method to define its fee.
    static abstract class PaymentMethod {
        private final String customerName;
        private final double amount;

        PaymentMethod(String customerName, double amount) {
            this.customerName = customerName;
            this.amount = amount;
        }

        public String getCustomerName() {
            return customerName;
        }

        public double getAmount() {
            return amount;
        }

        public abstract double calculateFee();

        public abstract String getMethodName();

        // Use the subclass rules to complete a payment consistently.
        public void processPayment() {
            double fee = calculateFee();
            System.out.println("Customer: " + customerName);
            System.out.println("Payment Method: " + getMethodName());
            System.out.println("Amount: " + amount);
            System.out.println("Processing Fee: " + fee);
            System.out.println("Total Charged: " + (amount + fee));
        }
    }

    static class CardPayment extends PaymentMethod {
        CardPayment(String customerName, double amount) {
            super(customerName, amount);
        }

        @Override
        public double calculateFee() {
            return getAmount() * 0.02;
        }

        @Override
        public String getMethodName() {
            return "Card";
        }
    }

    static class WalletPayment extends PaymentMethod {
        WalletPayment(String customerName, double amount) {
            super(customerName, amount);
        }

        @Override
        public double calculateFee() {
            return getAmount() * 0.01;
        }

        @Override
        public String getMethodName() {
            return "Digital Wallet";
        }
    }

    static class BankTransferPayment extends PaymentMethod {
        BankTransferPayment(String customerName, double amount) {
            super(customerName, amount);
        }

        @Override
        public double calculateFee() {
            return 5.0;
        }

        @Override
        public String getMethodName() {
            return "Bank Transfer";
        }
    }

    public static void main(String[] args) {
        // Store different payment types behind one abstract reference.
        PaymentMethod[] payments = {
                new CardPayment("Hemang", 1000),
                new WalletPayment("Asha", 750),
                new BankTransferPayment("Rahul", 500)
        };

        // Each payment applies its own implementation at runtime.
        for (PaymentMethod payment : payments) {
            payment.processPayment();
            System.out.println();
        }
    }
}
