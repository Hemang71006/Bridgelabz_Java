package javaSearchingAlgorithms.fileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Problem 8 (Count Lines in a File)
 * Read a text file and count the number of lines it contains.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class CountLinesInFile {

    public static void main(String[] args) throws IOException {
        File file = File.createTempFile("line-count-", ".txt");
        file.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("First line");
            writer.newLine();
            writer.write("Second line");
            writer.newLine();
            writer.write("Third line");
        }

        int lineCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            while (reader.readLine() != null) {
                lineCount++;
            }
        }

        System.out.println("Line Count: " + lineCount);
    }
}
