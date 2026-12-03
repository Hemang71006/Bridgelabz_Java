package javaFunctionalInterface;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BinaryOperator;
import java.util.function.Function;

/**
 * Problem 6: Automated Claim Fraud Assessment
 * Score independent claim-risk factors and report high-risk claims through a composed pipeline.
 * Check claim value, policy age, prior claims, documents, and insured-value mismatch independently.
 *
 * Author : Hemang
 */
public class ClaimFraudAssessment {

    @FunctionalInterface
    interface ClaimEvaluator {
        int riskScore(Claim claim);
    }

    static class Claim {
        private final String claimId;
        private final String policyId;
        private final double claimAmount;
        private final int policyAgeMonths;
        private final int previousClaims;
        private final boolean documentsVerified;
        private final String category;
        private final double insuredValue;

        Claim(String claimId, String policyId, double claimAmount, int policyAgeMonths,
              int previousClaims, boolean documentsVerified, String category, double insuredValue) {
            // Invalid amounts or negative policy history cannot produce a meaningful risk score.
            if (claimAmount <= 0 || insuredValue <= 0 || policyAgeMonths < 0 || previousClaims < 0
                    || !Double.isFinite(claimAmount) || !Double.isFinite(insuredValue)) {
                throw new IllegalArgumentException("Claim amounts and policy history are invalid.");
            }
            this.claimId = claimId;
            this.policyId = policyId;
            this.claimAmount = claimAmount;
            this.policyAgeMonths = policyAgeMonths;
            this.previousClaims = previousClaims;
            this.documentsVerified = documentsVerified;
            this.category = category;
            this.insuredValue = insuredValue;
        }
    }

    private static String classify(int score) {
        if (score <= 30) {
            return "LOW RISK";
        }
        return score <= 60 ? "MEDIUM RISK" : "HIGH RISK";
    }

    public static void main(String[] args) {
        List<Claim> claims = Arrays.asList(
                new Claim("C101", "POL501", 600000, 2, 4, false, "PROPERTY", 700000),
                new Claim("C102", "POL502", 90000, 24, 1, true, "AUTO", 200000),
                new Claim("C103", "POL503", 120000, 1, 0, true, "HEALTH", 300000),
                new Claim("C104", "POL504", 300000, 18, 5, true, "PROPERTY", 500000),
                new Claim("C105", "POL505", 750000, 36, 0, false, "PROPERTY", 900000),
                new Claim("C106", "POL506", 45000, 10, 0, true, "AUTO", 120000)
        );

        // Claim IDs must be unique before any risk evaluation is attempted.
        Set<String> claimIds = new HashSet<>();
        claims.forEach(claim -> {
            if (!claimIds.add(claim.claimId)) {
                throw new IllegalArgumentException("Duplicate claim ID: " + claim.claimId);
            }
        });

        // Each Function represents one replaceable indicator in the assessment policy.
        List<Function<Claim, Integer>> riskFactors = Arrays.asList(
                claim -> claim.claimAmount > 500000 ? 30 : 0,
                claim -> claim.policyAgeMonths < 3 ? 25 : 0,
                claim -> claim.previousClaims > 3 ? 20 : 0,
                claim -> !claim.documentsVerified ? 35 : 0,
                claim -> claim.claimAmount > claim.insuredValue * 0.80 ? 25 : 0
        );
        BinaryOperator<Integer> addRiskPoints = Integer::sum;
        // The required upper bound prevents combined indicators from exceeding 100 points.
        ClaimEvaluator evaluator = claim -> Math.min(100, riskFactors.stream()
                .map(factor -> factor.apply(claim))
                .reduce(0, addRiskPoints));
        // andThen reuses the scoring result to produce a human-readable classification.
        Function<Claim, String> classificationPipeline =
                ((Function<Claim, Integer>) evaluator::riskScore).andThen(ClaimFraudAssessment::classify);

        System.out.println("========== CLAIM ASSESSMENT ==========");
        claims.forEach(claim -> {
            int score = evaluator.riskScore(claim);
            System.out.println("Claim ID: " + claim.claimId);
            System.out.println("Risk Score: " + score);
            System.out.println("Classification: " + classificationPipeline.apply(claim));
            System.out.println();
        });

        // Filtering the immutable input list produces one report row per high-risk claim.
        System.out.println("========== HIGH RISK CLAIMS ==========");
        claims.stream().filter(claim -> evaluator.riskScore(claim) > 60)
                .forEach(claim -> System.out.println("High-risk claim: " + claim.claimId));
    }
}
