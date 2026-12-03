package javaMultithreading;

/**
 * Problem 3: Concurrent Download Manager
 * Run several simulated downloads at the same time using threads.
 *
 * Author : Hemang
 * Date   : 23-10-2026
 */
public class ConcurrentDownloadManager {

    // Represent one independent download operation.
    static class DownloadTask implements Runnable {
        private final String fileName;
        private final int downloadSteps;

        DownloadTask(String fileName, int downloadSteps) {
            this.fileName = fileName;
            this.downloadSteps = downloadSteps;
        }

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName()
                    + " started downloading " + fileName);

            try {
                // Pause briefly to simulate receiving data in small pieces.
                for (int step = 1; step <= downloadSteps; step++) {
                    Thread.sleep(80);
                    System.out.println(fileName + ": " + step
                            + "/" + downloadSteps + " parts received");
                }

                System.out.println(fileName + " download complete.");
            } catch (InterruptedException exception) {
                // Preserve the interrupt signal if this download is cancelled.
                Thread.currentThread().interrupt();
                System.out.println(fileName + " download interrupted.");
            }
        }
    }

    public static void main(String[] args) {
        // Create separate tasks so the downloads can progress concurrently.
        Thread[] downloadThreads = {
                new Thread(new DownloadTask("guide.pdf", 3), "Download-1"),
                new Thread(new DownloadTask("photo.jpg", 2), "Download-2"),
                new Thread(new DownloadTask("video.mp4", 4), "Download-3")
        };

        // Start each download without waiting for the others to finish.
        for (Thread downloadThread : downloadThreads) {
            downloadThread.start();
        }

        try {
            // Wait for every download to finish before ending the program.
            for (Thread downloadThread : downloadThreads) {
                downloadThread.join();
            }
        } catch (InterruptedException exception) {
            // Stop the downloads if the coordinating main thread is interrupted.
            for (Thread downloadThread : downloadThreads) {
                downloadThread.interrupt();
            }

            Thread.currentThread().interrupt();
            System.out.println("Download manager interrupted.");
        }
    }
}
