package javaFunctionalInterface;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Problem 5: Real-Time Suspicious Login Detection
 * Detect time-window anomalies per user, even when login events arrive unsorted.
 * Report failed-login bursts, rapid location changes, and device spread without cross-user comparisons.
 *
 * Author : Hemang
 */
public class SuspiciousLoginDetector {

    enum Status {
        SUCCESS, FAILED
    }

    @FunctionalInterface
    interface LoginAnalyzer {
        List<String> analyze(List<LoginRecord> records);
    }

    static class LoginRecord {
        private final String loginId;
        private final String userId;
        private final String ipAddress;
        private final LocalDateTime timestamp;
        private final String location;
        private final Status status;
        private final String deviceId;

        LoginRecord(String loginId, String userId, String ipAddress, LocalDateTime timestamp,
                    String location, Status status, String deviceId) {
            this.loginId = loginId;
            this.userId = userId;
            this.ipAddress = ipAddress;
            this.timestamp = timestamp;
            this.location = location;
            this.status = status;
            this.deviceId = deviceId;
        }
    }

    private static Map<String, Set<String>> findReasons(List<LoginRecord> records) {
        // Grouping first guarantees that anomaly comparisons never cross user accounts.
        Map<String, List<LoginRecord>> byUser = records.stream()
                .collect(Collectors.groupingBy(record -> record.userId,
                        LinkedHashMap::new, Collectors.toList()));
        Predicate<LoginRecord> isFailed = record -> record.status == Status.FAILED;
        // The bi-predicate checks user, status, location, and the five-minute time window.
        BiPredicate<LoginRecord, LoginRecord> geographicMismatch = (first, second) ->
                first.userId.equals(second.userId)
                        && first.status == Status.SUCCESS
                        && second.status == Status.SUCCESS
                        && !first.location.equalsIgnoreCase(second.location)
                        && withinMinutes(first.timestamp, second.timestamp, 5);

        Map<String, Set<String>> reasons = new LinkedHashMap<>();
        byUser.forEach((userId, userRecords) -> {
            userRecords.sort(Comparator.comparing(record -> record.timestamp));
            Set<String> userReasons = new LinkedHashSet<>();

            // Every possible window start is checked, not just adjacent event pairs.
            for (int start = 0; start < userRecords.size(); start++) {
                LoginRecord first = userRecords.get(start);
                int failedCount = 0;
                Set<String> devices = new HashSet<>();
                for (int end = start; end < userRecords.size(); end++) {
                    LoginRecord current = userRecords.get(end);
                    Duration elapsed = Duration.between(first.timestamp, current.timestamp);
                    if (elapsed.compareTo(Duration.ofMinutes(15)) > 0) {
                        break;
                    }
                    devices.add(current.deviceId);
                    if (elapsed.compareTo(Duration.ofMinutes(10)) <= 0
                            && isFailed.test(current)) {
                        failedCount++;
                    }
                    if (failedCount > 3) {
                        // Exactly three failures stay below the alert threshold.
                        userReasons.add("Multiple Failed Login Attempts");
                    }
                    if (devices.size() > 2) {
                        userReasons.add("Multiple Device Usage");
                    }
                    if (elapsed.compareTo(Duration.ofMinutes(5)) <= 0
                            && geographicMismatch.test(first, current)) {
                        userReasons.add("Multiple Geographic Logins");
                    }
                }
            }
            if (!userReasons.isEmpty()) {
                reasons.put(userId, userReasons);
            }
        });
        return reasons;
    }

    private static boolean withinMinutes(LocalDateTime first, LocalDateTime second, long minutes) {
        Duration distance = Duration.between(first, second).abs();
        return distance.compareTo(Duration.ofMinutes(minutes)) <= 0;
    }

    public static void main(String[] args) {
        LocalDateTime base = LocalDateTime.of(2026, 11, 20, 9, 0);
        // The list intentionally mixes users and timestamp order to exercise grouping and sorting.
        List<LoginRecord> records = Arrays.asList(
                new LoginRecord("L01", "U101", "10.0.0.1", base.plusMinutes(3),
                        "Toronto", Status.FAILED, "D1"),
                new LoginRecord("L02", "U104", "10.0.0.4", base.plusMinutes(20),
                        "London", Status.SUCCESS, "D4"),
                new LoginRecord("L03", "U101", "10.0.0.1", base,
                        "Toronto", Status.FAILED, "D1"),
                new LoginRecord("L04", "U108", "10.0.0.8", base.plusMinutes(44),
                        "Sydney", Status.SUCCESS, "D3"),
                new LoginRecord("L05", "U103", "10.0.0.3", base.plusMinutes(62),
                        "Dublin", Status.FAILED, "D3"),
                new LoginRecord("L06", "U104", "10.0.0.4", base.plusMinutes(24),
                        "Paris", Status.SUCCESS, "D4"),
                new LoginRecord("L07", "U108", "10.0.0.8", base.plusMinutes(30),
                        "Sydney", Status.SUCCESS, "D1"),
                new LoginRecord("L08", "U101", "10.0.0.1", base.plusMinutes(1),
                        "Toronto", Status.FAILED, "D2"),
                new LoginRecord("L09", "U103", "10.0.0.3", base.plusMinutes(60),
                        "Dublin", Status.FAILED, "D3"),
                new LoginRecord("L10", "U108", "10.0.0.8", base.plusMinutes(35),
                        "Sydney", Status.SUCCESS, "D2"),
                new LoginRecord("L11", "U101", "10.0.0.1", base.plusMinutes(4),
                        "Toronto", Status.FAILED, "D3"),
                new LoginRecord("L12", "U103", "10.0.0.3", base.plusMinutes(61),
                        "Dublin", Status.FAILED, "D3")
        );

        LoginAnalyzer analyzer = input -> new ArrayList<>(findReasons(input).keySet());
        // Function provides a unique, insertion-ordered collection of alert IDs.
        Function<List<LoginRecord>, Set<String>> uniqueSuspiciousUsers =
                input -> new LinkedHashSet<>(analyzer.analyze(input));
        // The report map retains every reason while the ID set prevents duplicate user alerts.
        Set<String> suspiciousUsers = uniqueSuspiciousUsers.apply(records);
        Map<String, Set<String>> report = findReasons(records);

        System.out.println("========== SECURITY ALERTS ==========");
        suspiciousUsers.forEach(userId -> report.get(userId).forEach(reason -> {
            System.out.println("Security Alert: " + userId);
            System.out.println("Reason: " + reason);
        }));
    }
}
