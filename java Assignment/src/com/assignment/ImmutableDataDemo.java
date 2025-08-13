package com.assignment;

public class ImmutableDataDemo {
    public static void main(String[] args) {
        ImmutableData data = new ImmutableData(42);

        Runnable printTask = () -> {
            System.out.println(Thread.currentThread().getName() + ": " + data.getValue());
        };

        Thread thread1 = new Thread(printTask);
        Thread thread2 = new Thread(printTask);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
