package com.thread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// 1. Creating a Thread using Runnable Interface (Best Practice)
class BankAccount {
    private int balance = 1000;

    // 6. Method Synchronization: Prevents concurrent access to withdraw
    public synchronized void withdraw(int amount) {
        String name = Thread.currentThread().getName();
        if (balance >= amount) {
            System.out.println(name + " is withdrawing...");
            try { Thread.sleep(1000); } catch (InterruptedException e) {} // 14. Thread Control (Sleep)
            balance -= amount;
            System.out.println(name + " completed. Remaining Balance: " + balance);
        } else {
            System.out.println(name + " found insufficient funds.");
        }
    }

    // 12. Inter-thread Communication (wait/notify)
    public synchronized void deposit(int amount) {
        System.out.println("Depositing " + amount + "...");
        balance += amount;
        notify(); // Wakes up the waiting thread
    }

    public synchronized void waitForBalance() throws InterruptedException {
        while (balance < 2000) {
            System.out.println(Thread.currentThread().getName() + " waiting for more funds...");
            wait(); // Thread goes to Waiting state
        }
        System.out.println(Thread.currentThread().getName() + " resumed! Balance is sufficient.");
    }
}

public class MultithreadingMasterClass {

    public static void main(String[] args) throws InterruptedException {
        // 7. Main Thread starts here
        System.out.println("Main Thread Name: " + Thread.currentThread().getName());

        BankAccount account = new BankAccount();

        // 4. Naming Threads
        Thread user1 = new Thread(() -> account.withdraw(700), "User-Arjun");
        Thread user2 = new Thread(() -> account.withdraw(700), "User-Sneha");

        // 8. Thread Priority
        user1.setPriority(Thread.MAX_PRIORITY);
        user2.setPriority(Thread.MIN_PRIORITY);

        // 9. Daemon Thread (Background task like logging)
        Thread logger = new Thread(() -> {
            while(true) {
                System.out.println("[Log] System is active...");
                try { Thread.sleep(3000); } catch (InterruptedException e) {}
            }
        });
        logger.setDaemon(true); 
        logger.start();

        // 2. Starting Threads (New -> Runnable -> Running)
        user1.start();
        user2.start();

        // 3. Joining Threads (Main waits for users to finish)
        user1.join();
        user2.join();

        // 5. Thread Pools (Executor Service)
        System.out.println("\n--- Starting Thread Pool ---");
        ExecutorService pool = Executors.newFixedThreadPool(2);
        pool.execute(() -> System.out.println("Pool Thread 1 processing transaction..."));
        pool.execute(() -> System.out.println("Pool Thread 2 processing transaction..."));
        pool.shutdown();

        // 10. Shutdown Hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("JVM is shutting down. Saving logs...");
        }));

        // Demonstration of wait/notify
        Thread waiter = new Thread(() -> {
            try { account.waitForBalance(); } catch (InterruptedException e) {}
        }, "WaitingUser");
        waiter.start();

        Thread.sleep(2000);
        account.deposit(1500);
    }
}