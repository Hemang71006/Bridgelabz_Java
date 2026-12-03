package javaFunctionalInterface;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.UnaryOperator;
import java.util.stream.Collector;

/**
 * Problem 9: Multi-Stage Loan Underwriting and Approval Engine
 * Evaluate applications through independent eligibility, risk, sanction, and portfolio stages.
 * Keep the six underwriting stages replaceable and summarize a 100-application portfolio in one pass.
 *
 * Author : Hemang
 */
public class LoanUnderwritingEngine {

    enum DecisionStatus {
        APPROVED, MANUAL_REVIEW, REJECTED
    }

    @FunctionalInterface
    interface LoanEligibility {
        boolean isEligible(LoanApplication application);
    }

    static class LoanApplication {
        private final String applicationId;
        private final String customerId;
        private final BigDecimal monthlyIncome;
        private final BigDecimal existingMonthlyEmi;
        private final BigDecimal requestedAmount;
        private final int creditScore;
        private final String employmentType;
        private final int employmentMonths;
        private final int previousDefaults;
        private final int requestedTenureMonths;

        LoanApplication(String applicationId, String customerId, BigDecimal monthlyIncome,
                        BigDecimal existingMonthlyEmi, BigDecimal requestedAmount,
                        int creditScore, String employmentType, int employmentMonths,
                        int previousDefaults, int requestedTenureMonths) {
            if (monthlyIncome.signum() <= 0 || existingMonthlyEmi.signum() < 0
                    || requestedAmount.signum() <= 0 || creditScore < 300 || creditScore > 850
                    || employmentMonths < 0 || previousDefaults < 0 || requestedTenureMonths <= 0) {
                throw new IllegalArgumentException("Loan application contains invalid values.");
            }
            this.applicationId = applicationId;
            this.customerId = customerId;
            this.monthlyIncome = monthlyIncome;
            this.existingMonthlyEmi = existingMonthlyEmi;
            this.requestedAmount = requestedAmount;
            this.creditScore = creditScore;
            this.employmentType = employmentType;
            this.employmentMonths = employmentMonths;
            this.previousDefaults = previousDefaults;
            this.requestedTenureMonths = requestedTenureMonths;
        }
    }

    static class LoanDecision {
        private final LoanApplication application;
        private final double debtToIncomeRatio;
        private final BigDecimal sanctionedAmount;
        private final double interestRate;
        private final DecisionStatus status;

        LoanDecision(LoanApplication application, double debtToIncomeRatio,
                     BigDecimal sanctionedAmount, double interestRate, DecisionStatus status) {
            this.application = application;
            this.debtToIncomeRatio = debtToIncomeRatio;
            this.sanctionedAmount = sanctionedAmount;
            this.interestRate = interestRate;
            this.status = status;
        }
    }

    static class PortfolioSummary {
        private long total;
        private long approved;
        private long rejected;
        private long manualReview;
        private BigDecimal sanctionedTotal = BigDecimal.ZERO;
        private long sanctionedCount;
        private LoanDecision highestRisk;

        void add(LoanDecision decision) {
            total++;
            if (decision.status == DecisionStatus.APPROVED) {
                approved++;
            } else if (decision.status == DecisionStatus.REJECTED) {
                rejected++;
            } else {
                manualReview++;
            }
            if (decision.sanctionedAmount.signum() > 0) {
                sanctionedTotal = sanctionedTotal.add(decision.sanctionedAmount);
                sanctionedCount++;
            }
            if (highestRisk == null || riskValue(decision) > riskValue(highestRisk)) {
                highestRisk = decision;
            }
        }

        private static double riskValue(LoanDecision decision) {
            return decision.debtToIncomeRatio + (850 - decision.application.creditScore) * 0.1;
        }

        PortfolioSummary combine(PortfolioSummary other) {
            total += other.total;
            approved += other.approved;
            rejected += other.rejected;
            manualReview += other.manualReview;
            sanctionedTotal = sanctionedTotal.add(other.sanctionedTotal);
            sanctionedCount += other.sanctionedCount;
            if (other.highestRisk != null
                    && (highestRisk == null || riskValue(other.highestRisk) > riskValue(highestRisk))) {
                highestRisk = other.highestRisk;
            }
            return this;
        }

        BigDecimal averageSanctionedAmount() {
            return sanctionedCount == 0 ? BigDecimal.ZERO
                    : sanctionedTotal.divide(BigDecimal.valueOf(sanctionedCount), 2, RoundingMode.HALF_UP);
        }
    }

    private static BigDecimal money(String amount) {
        return new BigDecimal(amount).setScale(2, RoundingMode.HALF_UP);
    }

    private static double interestRate(LoanApplication application) {
        // Higher credit bands receive the lower base rates defined by the underwriting policy.
        if (application.creditScore >= 800) {
            return 8;
        }
        if (application.creditScore >= 750) {
            return 9;
        }
        if (application.creditScore >= 700) {
            return 11;
        }
        return 13;
    }

    public static void main(String[] args) {
        List<LoanApplication> applications = new ArrayList<>();
        // Generate a 100-record portfolio with deterministic, unique application IDs.
        for (int index = 1; index <= 100; index++) {
            int score = index == 3 ? 590 : 650 + (index % 201);
            BigDecimal income = money(index == 3 ? "22000" : String.valueOf(30000 + index * 100));
            BigDecimal emi = money(String.valueOf(5000 + (index % 6) * 2500));
            applications.add(new LoanApplication(
                    "L" + String.format("%03d", index),
                    "C" + String.format("%03d", 500 + index),
                    income, emi, money(String.valueOf(300000 + index * 5000)),
                    score, index % 2 == 0 ? "SALARIED" : "SELF_EMPLOYED",
                    index == 2 ? 6 : 12 + index % 48,
                    index % 7 == 0 ? 2 : index % 4 == 0 ? 1 : 0,
                    36 + (index % 5) * 12));
        }
        applications.set(0, new LoanApplication("L101", "C501",
                money("100000"), money("25000"), money("800000"),
                780, "SALARIED", 60, 0, 36));
        applications.set(1, new LoanApplication("L102", "C502",
                money("50000"), money("26000"), money("450000"),
                720, "SALARIED", 24, 1, 36));
        applications.set(2, new LoanApplication("L103", "C503",
                money("22000"), money("3000"), money("250000"),
                590, "SELF_EMPLOYED", 18, 0, 36));

        // Reject duplicate applications before any processing stage begins.
        Set<String> applicationIds = new HashSet<>();
        applications.forEach(application -> {
            if (!applicationIds.add(application.applicationId)) {
                throw new IllegalArgumentException("Duplicate application ID: "
                        + application.applicationId);
            }
        });

        LoanEligibility eligibility = application ->
                application.monthlyIncome.compareTo(money("25000")) >= 0
                        && application.creditScore >= 650
                        && application.employmentMonths >= 12
                        && application.previousDefaults <= 1;
        ToDoubleFunction<LoanApplication> debtToIncome =
                application -> application.existingMonthlyEmi
                        .divide(application.monthlyIncome, 6, RoundingMode.HALF_UP)
                        .multiply(BigDecimal.valueOf(100)).doubleValue();
        Predicate<LoanApplication> highDebt = application ->
                debtToIncome.applyAsDouble(application) > 40;
        // BigDecimal is used for sanctioning to preserve monetary precision.
        BiFunction<LoanApplication, BigDecimal, BigDecimal> maximumLoan = (application, requested) -> {
            int multiplier = application.creditScore >= 750 ? 5
                    : application.creditScore >= 700 ? 4 : 3;
            BigDecimal incomeMultiple = application.monthlyIncome
                    .multiply(BigDecimal.valueOf(multiplier));
            BigDecimal existingEmis = application.existingMonthlyEmi
                    .multiply(BigDecimal.valueOf(application.requestedTenureMonths));
            BigDecimal policyMaximum = incomeMultiple.subtract(existingEmis).max(BigDecimal.ZERO);
            return requested.min(policyMaximum).setScale(2, RoundingMode.HALF_UP);
        };
        UnaryOperator<LoanDecision> finalApprovalPolicy = decision -> {
            DecisionStatus status;
            if (!eligibility.isEligible(decision.application)) {
                status = DecisionStatus.REJECTED;
            } else if (highDebt.test(decision.application)) {
                status = DecisionStatus.MANUAL_REVIEW;
            } else if (decision.sanctionedAmount.signum() > 0) {
                status = DecisionStatus.APPROVED;
            } else {
                status = DecisionStatus.REJECTED;
            }
            return new LoanDecision(decision.application, decision.debtToIncomeRatio,
                    decision.sanctionedAmount, decision.interestRate, status);
        };
        // Function exposes the interest-tier policy as a replaceable transformation.
        Function<LoanApplication, Double> interestRatePolicy =
                application -> interestRate(application);

        // Each application is transformed into an immutable decision record.
        List<LoanDecision> decisions = new ArrayList<>();
        for (LoanApplication application : applications) {
            double dti = debtToIncome.applyAsDouble(application);
            BigDecimal sanctioned = BigDecimal.ZERO;
            double rate = interestRatePolicy.apply(application);
            // Rejected applications skip the sanctioning stage entirely.
            if (eligibility.isEligible(application)) {
                sanctioned = maximumLoan.apply(application, application.requestedAmount);
                if (highDebt.test(application)) {
                    rate += 2;
                }
            }
            LoanDecision initial = new LoanDecision(application, dti, sanctioned, rate,
                    DecisionStatus.REJECTED);
            decisions.add(finalApprovalPolicy.apply(initial));
        }

        // One collector pass calculates the portfolio totals and average.
        Collector<LoanDecision, PortfolioSummary, PortfolioSummary> summaryCollector =
                Collector.of(PortfolioSummary::new, PortfolioSummary::add,
                        PortfolioSummary::combine);
        PortfolioSummary summary = decisions.stream().collect(summaryCollector);

        System.out.println("========== LOAN UNDERWRITING REPORT ==========");
        decisions.stream().limit(3).forEach(decision -> {
            System.out.println("Application ID: " + decision.application.applicationId);
            System.out.println("Customer ID: " + decision.application.customerId);
            if (decision.status != DecisionStatus.REJECTED) {
                System.out.println("DTI: " + Math.round(decision.debtToIncomeRatio) + "%");
                System.out.println("Credit Score: " + decision.application.creditScore);
                System.out.println("Sanctioned Amount: " + decision.sanctionedAmount.toPlainString());
                System.out.println("Interest Rate: " + decision.interestRate + "%");
            } else {
                System.out.println("Credit Score: " + decision.application.creditScore);
            }
            System.out.println("Decision: " + decision.status);
            System.out.println();
        });
        System.out.println("========== PORTFOLIO SUMMARY ==========");
        System.out.println("Total Applications: " + summary.total);
        System.out.println("Approved: " + summary.approved);
        System.out.println("Rejected: " + summary.rejected);
        System.out.println("Manual Review: " + summary.manualReview);
        System.out.println("Average Sanctioned Amount: "
                + summary.averageSanctionedAmount().toPlainString());
        if (summary.highestRisk != null) {
            System.out.println("Highest-Risk Applicant: "
                    + summary.highestRisk.application.applicationId);
        }
    }
}
