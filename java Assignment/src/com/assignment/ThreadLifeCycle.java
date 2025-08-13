package com.assignment;

public class ThreadLifeCycle {

    private static final Object lock = new Object();

    public static void main(String[] args) {
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    
                    System.out.println("Thread is in RUNNABLE state.");
                    
                   
                    System.out.println("Thread sleeps for 2 seconds.");
                    Thread.sleep(2000);

                 
                    synchronized (lock) {
                        System.out.println("Thread is in WAITING state.");
                        lock.wait();
                    }

                    
                    System.out.println("Thread is RUNNABLE again after notified.");

                    // Simulate BLOCKED state
                    System.out.println("Thread is trying to enter synchronized ");
                    synchronized (lock) {
                        System.out.println("Thread entered synchronized block.");
                    }

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                
                System.out.println("Thread is TERMINATED.");
            }
        });

       
        System.out.println("Thread is in NEW state.");

       
        thread.start();

        try {
           
            Thread.sleep(1000);

            
            synchronized (lock) {
                System.out.println("Main thread is notifying the waiting thread.");
                lock.notify();
            }

            
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
