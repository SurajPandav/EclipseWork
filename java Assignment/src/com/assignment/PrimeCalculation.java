package com.assignment;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class PrimeCalculator implements Runnable {
    private final int number;
    private final List<Integer> primes;

    public PrimeCalculator(int number, List<Integer> primes) {
        this.number = number;
        this.primes = primes;
    }

    @Override
    public void run() {
        if (isPrime(number)) {
            synchronized (primes) {
                primes.add(number);
            }
        }
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}

public class PrimeCalculation {
    public static void main(String[] args) {
        int maxNumber = 100;
        List<Integer> primes = new ArrayList<>();
        ExecutorService executorService = Executors.newFixedThreadPool(4);

        List<Future<?>> futures = new ArrayList<>();
        for (int i = 2; i <= maxNumber; i++) {
            futures.add(executorService.submit(new PrimeCalculator(i, primes)));
        }

        
        for (Future<?> future : futures) {
            try {
                future.get();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        executorService.shutdown();

       
        CompletableFuture<Void> futureWrite = CompletableFuture.runAsync(() -> {
            try {
                Files.write(Paths.get("C:\\Users\\Suraj\\eclipse-workspace\\java Assignment\\src\\primes.txt"), primes.toString().getBytes(), StandardOpenOption.CREATE);
                System.out.println("Prime numbers written to primes.txt");
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        
        futureWrite.join();
    }
}
