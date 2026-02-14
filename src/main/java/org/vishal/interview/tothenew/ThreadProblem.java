package org.vishal.interview.tothenew;

public class ThreadProblem {
    public static void main(String[] args) {
        java.lang.Thread t1 = new java.lang.Thread(new Task());
        java.lang.Thread t2 = new java.lang.Thread(new Task());
        t1.setName("Thread1");
        t2.setName("Thread2");
        t1.start();
        t2.start();
    }
}

class Task implements Runnable{
    public void run(){
        synchronized (this)
        {
            String threadName = java.lang.Thread.currentThread().getName();
            System.out.println( threadName + " have entered the synchronized block");
            try {
                System.out.println(threadName + " started, going to sleep");
                java.lang.Thread.sleep(5000);
                System.out.println(threadName + " completed sleep");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}


