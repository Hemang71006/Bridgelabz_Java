package javaCollections.javaCollectionApplications;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Problem 8 (Collections - Transit Route Manager)
 * Keep the full route and list unique stops in first-visit order.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class TransitRouteManager {

    public static void main(String[] args) {
        // The list preserves every stop, including repeated stops.
        List<String> route = new ArrayList<>(Arrays.asList(
                "Central", "Museum", "Market", "Central", "Station"));

        // LinkedHashSet keeps only unique stops in route order.
        Set<String> uniqueStops = new LinkedHashSet<>(route);

        System.out.println("Complete route: " + route);
        System.out.println("Unique stops: " + uniqueStops);
        System.out.println("Unique stop count: " + uniqueStops.size());
    }
}
