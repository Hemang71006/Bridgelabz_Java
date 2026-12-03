package javaCollections.javaCollectionApplications;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/**
 * Problem 10 (Collections - Package Dispatch Manager)
 * Queue parcels for dispatch and store each parcel's delivery status.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class PackageDispatchManager {

    public static void main(String[] args) {
        // Queue parcel IDs in the order they arrive at the dispatch desk.
        Queue<String> dispatchQueue = new ArrayDeque<>();
        dispatchQueue.add("PKG-201");
        dispatchQueue.add("PKG-202");
        dispatchQueue.add("PKG-203");

        // A map keeps the latest status for quick tracking lookups.
        Map<String, String> statusByPackage = new HashMap<>();

        while (!dispatchQueue.isEmpty()) {
            String packageId = dispatchQueue.remove();
            statusByPackage.put(packageId, "Dispatched");
            System.out.println("Dispatched: " + packageId);
        }

        System.out.println("Tracking statuses: " + statusByPackage);
    }
}
