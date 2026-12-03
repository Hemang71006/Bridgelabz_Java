package javaSearchingAlgorithms.fileHandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Problem 6 (Append Text to a File)
 * Add a new line to an existing text file without replacing its contents.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class AppendToFile {

    public static void main(String[] args) throws IOException {
        File file = File.createTempFile("append-example-", ".txt");
        file.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("Original line");
            writer.newLine();
        }

        // The true flag opens FileWriter in append mode.
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(file, true))) {
            writer.write("Appended line");
            writer.newLine();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
