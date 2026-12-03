package javaSortingAlgorithms;

/**
 * Problem 8 (Shell Sort - Sort Inventory Quantities)
 * Sort inventory quantities by comparing items separated by decreasing gaps.
 *
 * Author : Hemang
 * Date : 08-10-2026
 */

public class ShellSortInventory {

    public static void shellSort(int[] quantities) {
        // Reduce the gap until the final pass compares adjacent items.
        for (int gap = quantities.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < quantities.length; i++) {
                int current = quantities[i];
                int j = i;

                while (j >= gap && quantities[j - gap] > current) {
                    quantities[j] = quantities[j - gap];
                    j -= gap;
                }

                quantities[j] = current;
            }
        }
    }

    public static void main(String[] args) {
        int[] quantities = {45, 12, 89, 33, 7, 56};

        shellSort(quantities);

        System.out.print("Sorted Inventory Quantities: ");
        for (int quantity : quantities) {
            System.out.print(quantity + " ");
        }
    }
}
