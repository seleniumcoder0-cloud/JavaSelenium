package com.omnistore;

// 1. JAVA INHERITANCE - Parent Class
public class Bank {
    String bankName = "Central Reserve Bank";

    // 4D. INSTANCE INITIALIZER BLOCK (IIB)
    {
        System.out.println("[IIB] Performing security check before constructor...");
    }

    public Bank() {
        System.out.println("[Constructor] Bank System Initialized.");
    }

    // 3. POLYMORPHISM - METHOD OVERLOADING (Static Binding)
    public void calculateLoan(int amount) {
        System.out.println("Processing Personal Loan: $" + amount);
    }

    public void calculateLoan(int amount, double rate) {
        System.out.println("Processing Home Loan: $" + amount + " at " + rate + "%");
    }

    public void calculateLoan(int amount, double rate, int sum) {
        System.out.println("Processing Home Loan: $" + amount + " at " + rate + "%");
    }

    // 3. POLYMORPHISM - METHOD OVERRIDING (Dynamic Binding)
    public void getInterestRate() {
        System.out.println("Default Bank Rate: 2%");
    }

    // 4C. FINAL METHOD
    public final void displayPolicy() {
        System.out.println("Strict Privacy Policy: Access Restricted.");
    }

    // 4C. STATIC METHOD
    public static void holidayList() {
        System.out.println("Bank Holidays: Sundays and National Holidays.");
    }
}
