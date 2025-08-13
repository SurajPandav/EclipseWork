package com.assignment;

class PrintNum implements Runnable {
    private String threadName;

    public PrintNum(String threadName) {
        this.threadName = threadName;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(threadName + ": " + i);
            try {
                Thread.sleep(1000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
       
        Thread thread1 = new Thread(new PrintNum("Thread 1"));
        Thread thread2 = new Thread(new PrintNum("Thread 2"));

       
        thread1.start();
        thread2.start();

       
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Both threads have finished execution.");
    }
}
