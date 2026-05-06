class BankAccount {
    // 1. Encapsulation: Restricting direct access to sensitive data using private fields
    private String accountHolder;
    private double balance;

    // 2. Constructor: Initializes the object state while validating input data
    public BankAccount(String name, double initialBalance) {
        this.accountHolder = name;

        // Logical check to ensure account doesn't start with a negative balance
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        }
    }

    // 3. Accessor Methods (Getters): Providing read-only access to private data
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double newBalance) {
       this.balance=newBalance;
    }

    // 4. Mutator Methods (Setters/Logic): Controlled modification of data with business rules
    public void deposit(double amount) {
        // Validation: Only allow positive deposits to maintain data integrity
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        // Validation: Check for sufficient funds and valid input before deducting
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

public class Day7Encapsulation {
    public static void main(String[] args) {
        // Create a new instance of BankAccount using the constructor
        BankAccount myAcc = new BankAccount("Telugu Coder", 1000.0);

        // Security Check: Attempting direct access (myAcc.balance = -500)
        // would cause a Compile-Time Error, protecting the data.

        // Use public methods to interact with the object safely
        myAcc.deposit(500);
        myAcc.withdraw(200);
        myAcc.setBalance(100);
        // Access private data using public Getter methods
        System.out.println("Account Holder: " + myAcc.getAccountHolder());
        System.out.println("Final Balance: " + myAcc.getBalance());
    }
}