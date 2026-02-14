package org.vishal.practice.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class RunnableTask implements Runnable {

    private String name;

    public RunnableTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println("Task started : " + name);
        try {
            Thread.sleep(10000);
        }
        catch(InterruptedException e) {

        }
        System.out.println("Task finished : " + name);
    }
}

public class ExecutorServiceRunnableDemo {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.execute(new RunnableTask("Task 1"));
        executorService.execute(new RunnableTask("Task 2"));
        executorService.execute(new RunnableTask("Task 3"));

        executorService.shutdown();
    }
}
