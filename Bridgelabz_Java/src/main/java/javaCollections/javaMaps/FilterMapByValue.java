package javaCollections.javaMaps;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Problem 9 (Maps - Filter Entries by Value)
 * Remove inventory items whose stock is below a chosen minimum.
 *
 * Author : Hemang
 * Date   : 13-10-2026
 */
public class FilterMapByValue {

    public static void main(String[] args) {
        Map<String, Integer> stockByItem = new HashMap<>();
        stockByItem.put("Notebooks", 18);
        stockByItem.put("Pens", 4);
        stockByItem.put("Folders", 7);
        stockByItem.put("Markers", 2);

        int minimumStock = 5;
        Iterator<Map.Entry<String, Integer>> entries =
                stockByItem.entrySet().iterator();

        // Use the entry-set iterator to safely remove entries during traversal.
        while (entries.hasNext()) {
            Map.Entry<String, Integer> entry = entries.next();
            if (entry.getValue() < minimumStock) {
                entries.remove();
            }
        }

        System.out.println("Items meeting the stock minimum: " + stockByItem);
    }
}
