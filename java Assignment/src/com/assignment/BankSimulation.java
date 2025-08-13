package com.assignment;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

  
    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " deposited " + amount + ", New balance: " + balance);
    }

   
    public synchronized void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " withdrew " + amount + ", New balance: " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " tried to withdraw " + amount + ", but insufficient balance: " + balance);
        }
    }

    public double getBalance() {
        return balance;
    }
}

class BankTransaction implements Runnable {
    private final BankAccount account;
    private final boolean deposit;
    private final double amount;

    public BankTransaction(BankAccount account, boolean deposit, double amount) {
        this.account = account;
        this.deposit = deposit;
        this.amount = amount;
    }

    @Override
    public void run() {
        if (deposit) {
            account.deposit(amount);
        } else {
            account.withdraw(amount);
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.00);

       
        Thread t1 = new Thread(new BankTransaction(account, true, 500.00), "Thread-1");
        Thread t2 = new Thread(new BankTransaction(account, false, 200.00), "Thread-2");
        Thread t3 = new Thread(new BankTransaction(account, true, 300.00), "Thread-3");
        Thread t4 = new Thread(new BankTransaction(account, false, 700.00), "Thread-4");

      
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final balance: " + account.getBalance());
    }
}
