package javaSearchingAlgorithms.fileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Problem 10 (Display Basic File Properties)
 * Create a file and display its name, location, size, and access status.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class FileProperties {

    public static void main(String[] args) throws IOException {
        File file = File.createTempFile("file-properties-", ".txt");
        file.deleteOnExit();

        try (FileWriter writer = new FileWriter(file)) {
            writer.write("File property example.");
        }

        System.out.println("Name: " + file.getName());
        System.out.println("Path: " + file.getAbsolutePath());
        System.out.println("Exists: " + file.exists());
        System.out.println("Size: " + file.length() + " bytes");
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
    }
}
