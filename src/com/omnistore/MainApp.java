package com.omnistore;

// THE MAIN APPLICATION CLASS
public class MainApp {
    public static void main(String[] args) {
        System.out.println("--- 1. Inheritance & 2. Super Demo ---");
        SBI sbiObj = new SBI ("Mumbai");
        sbiObj.showDetails();

        System.out.println("\n--- 3. Polymorphism (Overloading) ---");
        sbiObj.calculateLoan(5000);
        sbiObj.calculateLoan(10000, 8.5);
        sbiObj.calculateLoan(10000, 8.5,50000);

        System.out.println("\n--- 3. Dynamic Method Dispatch (Overriding) ---");
        Bank myBank = new HDFC();// Upcasting
        myBank.getInterestRate(); // Dynamic Binding

        System.out.println("\n--- 4A. Instanceof Demo ---");
        if (myBank instanceof HDFC) {
            System.out.println("Verified: Object is an instance of HDFC.");
        }

        System.out.println("\n--- 4C. Static & Final Demo ---");
        sbiObj.displayPolicy();
        Bank.holidayList();
        SBI.holidayList();
    }
}
