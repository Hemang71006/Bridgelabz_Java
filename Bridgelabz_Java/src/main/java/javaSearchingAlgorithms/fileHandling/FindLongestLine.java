package javaSearchingAlgorithms.fileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Problem 9 (Find the Longest Line in a File)
 * Read a text file and display the line containing the most characters.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class FindLongestLine {

    public static void main(String[] args) throws IOException {
        File file = File.createTempFile("longest-line-", ".txt");
        file.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("Short line");
            writer.newLine();
            writer.write("This is the longest line in this example.");
            writer.newLine();
            writer.write("Another line");
        }

        String longestLine = "";

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Keep the line only when it is longer than the current one.
                if (line.length() > longestLine.length()) {
                    longestLine = line;
                }
            }
        }

        System.out.println("Longest Line: " + longestLine);
        System.out.println("Character Count: " + longestLine.length());
    }
}
