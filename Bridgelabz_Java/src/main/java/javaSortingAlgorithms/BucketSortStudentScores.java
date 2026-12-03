package javaSortingAlgorithms;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem 10 (Bucket Sort - Sort Student Scores)
 * Sort decimal student scores ranging from 0 to 100 using buckets.
 *
 * Author : Hemang
 * Date : 08-10-2026
 */

public class BucketSortStudentScores {

    public static void bucketSort(double[] scores) {
        List<List<Double>> buckets = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            buckets.add(new ArrayList<>());
        }

        for (double score : scores) {
            if (score < 0 || score > 100) {
                throw new IllegalArgumentException(
                        "Scores must be between 0 and 100.");
            }

            int bucketIndex = Math.min((int) (score / 10), 9);
            buckets.get(bucketIndex).add(score);
        }

        int index = 0;

        for (List<Double> bucket : buckets) {
            // Insertion-sort values within each small bucket.
            for (int i = 1; i < bucket.size(); i++) {
                double current = bucket.get(i);
                int j = i - 1;

                while (j >= 0 && bucket.get(j) > current) {
                    bucket.set(j + 1, bucket.get(j));
                    j--;
                }

                bucket.set(j + 1, current);
            }

            for (double score : bucket) {
                scores[index++] = score;
            }
        }
    }

    public static void main(String[] args) {
        double[] scores = {78.5, 92.0, 65.5, 88.25, 71.75, 100.0};

        bucketSort(scores);

        System.out.print("Sorted Student Scores: ");
        for (double score : scores) {
            System.out.print(score + " ");
        }
    }
}
