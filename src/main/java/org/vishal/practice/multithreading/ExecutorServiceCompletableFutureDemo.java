package org.vishal.practice.multithreading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceCompletableFutureDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Worker1");
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Done with thread 1";
        }, executorService).orTimeout(3, TimeUnit.SECONDS).exceptionally(f -> "TimeoutException occured");

        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(3000);
                System.out.println("Worker2");
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Done with thread 2";
        }, executorService);

        CompletableFuture<Void> future = CompletableFuture.allOf(future1, future2);
        future.join();
        if(future.isDone()) {
            System.out.println(future1.get());
            System.out.println(future2.get());
            System.out.println("Both threads complete");
        }
        executorService.shutdown();
    }
}
