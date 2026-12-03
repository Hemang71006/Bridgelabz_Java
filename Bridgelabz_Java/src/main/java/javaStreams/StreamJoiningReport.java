package javaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Problem: Build a readable delivery report with a stream collector.
 *
 * Author : Hemang
 * Date   : 15-10-2026
 */
public class StreamJoiningReport {

    static class Delivery {
        private final String trackingCode;
        private final boolean delivered;

        Delivery(String trackingCode, boolean delivered) {
            this.trackingCode = trackingCode;
            this.delivered = delivered;
        }

        boolean isDelivered() {
            return delivered;
        }

        String getTrackingCode() {
            return trackingCode;
        }
    }

    public static void main(String[] args) {
        // Include pending deliveries to demonstrate filtering.
        List<Delivery> deliveries = Arrays.asList(
                new Delivery("PKG-104", true),
                new Delivery("PKG-105", false),
                new Delivery("PKG-106", true)
        );

        // Filter delivered parcels, map to codes, and join into one report.
        String deliveredCodes = deliveries.stream()
                .filter(Delivery::isDelivered)
                .map(Delivery::getTrackingCode)
                .collect(Collectors.joining(", "));

        System.out.println("Delivered packages: " + deliveredCodes);
    }
}
