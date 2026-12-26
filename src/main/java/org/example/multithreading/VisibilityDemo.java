package org.example.multithreading;

public class VisibilityDemo {
    // Without 'volatile', changes to this variable might not be visible across threads
    private static boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            while (running) {
                // Worker thread may cache 'running = true' and loop forever
            }
            System.out.println("Worker stopped.");
        });

        worker.start();
        Thread.sleep(1000);

        System.out.println("Main thread stopping worker...");
        running = false; // Updated in main thread, but worker might not see it
    }
}

