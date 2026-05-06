package com.omnistore;

// 1A. SINGLE INHERITANCE
public class SBI extends Bank {
    String bankName = "State Bank of India";
    Address branchLocation; // 4B. AGGREGATION

    public SBI(String city) {
        super(); // 2. SUPER Constructor
        this.branchLocation = new Address(city);
        System.out.println("[Constructor] SBI Branch created at " + city);
    }

    @Override
    public void getInterestRate() {
        System.out.println("SBI Interest Rate: 7.5%");
    }

    public void showDetails() {
        System.out.println("Current Name: " + this.bankName);
        System.out.println("Parent Name: " + super.bankName); // 2. SUPER Variable
        System.out.print("Parent Rate Call via Super: ");
        super.getInterestRate(); // 2. SUPER Method
    }

    public static void holidayList() {
        System.out.println("Bank Holidays:weekdays Holidays.");
    }
}
