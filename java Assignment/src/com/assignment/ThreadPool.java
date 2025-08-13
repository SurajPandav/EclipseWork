package com.assignment;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class CalculationTask implements Runnable {
    private final int taskId;

    public CalculationTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println("Task " + taskId + " started by " + Thread.currentThread().getName());
        // Simulate complex calculation
        double result = 0;
        for (int i = 0; i < 1_000_000; i++) {
            result += Math.sqrt(i);
        }
        System.out.println("Task " + taskId + " completed by " + Thread.currentThread().getName() + " with result: " + result);
    }
}

class IOTask implements Runnable {
    private final int taskId;

    public IOTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println("Task " + taskId + " started by " + Thread.currentThread().getName());
        
        try {
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Task " + taskId + " completed by " + Thread.currentThread().getName());
    }
}

public class ThreadPool {
    public static void main(String[] args) {
        
        ExecutorService executorService = Executors.newFixedThreadPool(4);

        
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                executorService.submit(new CalculationTask(i));
            } else {
                executorService.submit(new IOTask(i));
            }
        }

       
        executorService.shutdown();
        try {
        
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }

        System.out.println("All tasks have been completed.");
    }
}
