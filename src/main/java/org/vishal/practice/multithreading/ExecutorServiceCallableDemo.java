package org.vishal.practice.multithreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class CallableTask implements Callable<String> {

    private String name;

    public CallableTask(String name) {
        this.name = name;
    }

    @Override
    public String call() throws Exception {
        System.out.println("Task started : " + name);
        try {
            Thread.sleep(10000);
        }
        catch(InterruptedException e) {

        }
        System.out.println("Task finished : " + name);

        return name + " completed!";
    }
}

public class ExecutorServiceCallableDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<String> future1 = executorService.submit(new CallableTask("Task 1"));
        System.out.println("Is Task 1 done? " + future1.isDone());
        Future<String> future2 = executorService.submit(new CallableTask("Task 2"));
        System.out.println("Is Task 2 done? " + future2.isDone());
        Future<String> future3 = executorService.submit(new CallableTask("Task 3"));
        System.out.println("Is Task 3 done?n" + future3.isDone());
        System.out.println(future1.get());
        System.out.println(future2.get());
        System.out.println(future3.get());
        executorService.shutdown();
    }
}
