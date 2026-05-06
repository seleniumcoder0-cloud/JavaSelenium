
    // --- 4B. AGGREGATION (Has-A Relationship) ---
    class Address {
        String city;
        Address(String city) { this.city = city; }
    }

    // --- 1. JAVA INHERITANCE (Parent Class) ---
    class Bank {
        String bankName = "Central Reserve Bank";

        // 4D. INSTANCE INITIALIZER BLOCK (IIB)
        {
            System.out.println("[IIB] Performing security check before constructor...");
        }

        // Constructor
        Bank() {
            System.out.println("[Constructor] Bank System Initialized.");
        }

        // 3. POLYMORPHISM - METHOD OVERLOADING (Static Binding)
        void calculateLoan(int amount) {
            System.out.println("Processing Personal Loan: $" + amount);
        }

        void calculateLoan(int amount, double rate) {
            System.out.println("Processing Home Loan: $" + amount + " at " + rate + "%");
        }

        // 3. POLYMORPHISM - METHOD OVERRIDING (Target for Dynamic Binding)
        void getInterestRate() {
            System.out.println("Default Bank Rate: 2%");
        }

        // 4C. FINAL METHOD (Cannot be overridden)
        final void displayPolicy() {
            System.out.println("Strict Privacy Policy: Access Restricted.");
        }

        // 4C. STATIC METHOD (Uses Static Binding)
        static void holidayList() {
            System.out.println("Bank Holidays: Sundays and National Holidays.");
        }
    }

    // --- 1A. SINGLE INHERITANCE (SBI IS-A Bank) ---
    class SBI extends Bank {
        String bankName = "State Bank of India"; // Variable Shadowing

        // 4B. AGGREGATION
        Address branchLocation;

        SBI(String city) {
            // 2. SUPER KEYWORD (Invoke Parent Constructor)
            super();
            this.branchLocation = new Address(city);
            System.out.println("[Constructor] SBI Branch at " + city + " created.");
        }

        // 3. METHOD OVERRIDING (Dynamic Binding)
        @Override
        void getInterestRate() {
            System.out.println("SBI Interest Rate: 7.5%");
        }

        void showDetails() {
            // 2. SUPER KEYWORD (Access Parent Variable and Method)
            System.out.println("Current Name: " + this.bankName);
            System.out.println("Parent Name: " + super.bankName);

            System.out.print("Parent Rate Call: ");
            super.getInterestRate();
        }
    }

    // --- 1B. MULTILEVEL INHERITANCE (SBI_Premium IS-A SBI IS-A Bank) ---
    class SBI_Premium extends SBI {
        SBI_Premium(String city) {
            super(city);
        }
    }

    // --- 1C. HIERARCHICAL INHERITANCE (HDFC IS-A Bank) ---
    class HDFC extends Bank {
        @Override
        void getInterestRate() {
            System.out.println("HDFC Interest Rate: 8.5%");
        }
    }

    public class Day5InheritanceAndPolymorphism  {
        public static void main(String[] args) {
            System.out.println("--- 1. Inheritance & 2. Super Demo ---");
            SBI sbiObj = new SBI("Mumbai");
            sbiObj.showDetails();

            System.out.println("\n--- 3. Polymorphism (Overloading) ---");
            sbiObj.calculateLoan(5000); // Calls version 1
            sbiObj.calculateLoan(10000, 8.5); // Calls version 2

            System.out.println("\n--- 3. Dynamic Method Dispatch (Overriding) ---");
            // Parent reference pointing to Child object
            Bank myBank = new HDFC();
            myBank.getInterestRate(); // Decision made at RUN-TIME (HDFC's method runs)

            System.out.println("\n--- 4A. Instanceof Demo ---");
            if (myBank instanceof HDFC) {
                System.out.println("myBank is indeed an instance of HDFC.");
            }

            System.out.println("\n--- 4C. Static & Final Demo ---");
            sbiObj.displayPolicy(); // Final method inherited
            Bank.holidayList();     // Static method called via Class name
        }
    }