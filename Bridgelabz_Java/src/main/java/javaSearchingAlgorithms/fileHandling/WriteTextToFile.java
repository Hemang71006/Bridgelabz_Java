package javaSearchingAlgorithms.fileHandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Problem 5 (Write Text to a File)
 * Create a text file and write several lines using BufferedWriter.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class WriteTextToFile {

    public static void main(String[] args) throws IOException {
        File file = File.createTempFile("write-example-", ".txt");
        file.deleteOnExit();

        // Write each line to the file.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("Learning Java file handling.");
            writer.newLine();
            writer.write("This text was written to a file.");
        }

        System.out.println("File created: " + file.getAbsolutePath());
        System.out.println("File size: " + file.length() + " bytes");
    }
}
