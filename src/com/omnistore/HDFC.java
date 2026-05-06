package com.omnistore;

// 1C. HIERARCHICAL INHERITANCE
public class HDFC extends Bank {
    @Override
    public void getInterestRate() {
        System.out.println("HDFC Interest Rate: 8.5%");
    }
}