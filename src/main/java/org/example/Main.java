package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SharedBuffer sharedBuffer = new SharedBuffer(5);

        // 3 producers × 5 events = 15 total events produced
        // 3 consumers × 5 events = 15 total events consumed
        ExecutorService executor = Executors.newFixedThreadPool(6);

        executor.submit(new Producer("P1", sharedBuffer));
        executor.submit(new Producer("P2", sharedBuffer));
        executor.submit(new Producer("P3", sharedBuffer));

        executor.submit(new Consumer("C1", sharedBuffer));
        executor.submit(new Consumer("C2", sharedBuffer));
        executor.submit(new Consumer("C3", sharedBuffer));

        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);
    }
}
