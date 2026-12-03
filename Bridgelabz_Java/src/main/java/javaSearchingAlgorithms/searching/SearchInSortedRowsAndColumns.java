package javaSearchingAlgorithms.searching;

/**
 * Problem 8 (Search a Matrix Sorted by Rows and Columns)
 * Find a target in a matrix where each row and column
 * is sorted in ascending order.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class SearchInSortedRowsAndColumns {

    // Start at the top-right and eliminate one row or column each step.
    public static int[] search(int[][] matrix, int target) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return new int[]{-1, -1};
        }

        int row = 0;
        int column = matrix[0].length - 1;

        while (row < matrix.length && column >= 0) {
            if (matrix[row][column] == target) {
                return new int[]{row, column};
            } else if (matrix[row][column] > target) {
                column--;
            } else {
                row++;
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 4, 7, 11},
                {2, 5, 8, 12},
                {3, 6, 9, 16},
                {10, 13, 14, 17}
        };
        int target = 9;
        int[] position = search(matrix, target);

        System.out.println("Target Position: "
                + position[0] + ", " + position[1]);
    }
}
