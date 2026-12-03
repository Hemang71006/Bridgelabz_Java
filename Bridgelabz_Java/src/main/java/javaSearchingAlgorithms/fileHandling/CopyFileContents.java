package javaSearchingAlgorithms.fileHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Problem 7 (Copy the Contents of a File)
 * Copy bytes from a source file to a destination file using a buffer.
 *
 * Author : Hemang
 * Date : 09-10-2026
 */

public class CopyFileContents {

    public static void main(String[] args) throws IOException {
        File source = File.createTempFile("copy-source-", ".txt");
        File destination = File.createTempFile("copy-destination-", ".txt");
        source.deleteOnExit();
        destination.deleteOnExit();

        try (FileOutputStream writer = new FileOutputStream(source)) {
            writer.write("Copy this text.".getBytes());
        }

        long bytesCopied = 0;
        byte[] buffer = new byte[1024];

        // Read a chunk and write it before reading the next chunk.
        try (FileInputStream reader = new FileInputStream(source);
             FileOutputStream writer = new FileOutputStream(destination)) {
            int bytesRead;
            while ((bytesRead = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, bytesRead);
                bytesCopied += bytesRead;
            }
        }

        System.out.println("Bytes copied: " + bytesCopied);
        System.out.println("Destination size: " + destination.length());
    }
}
