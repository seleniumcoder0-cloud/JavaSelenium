public class Day4Classesbjects {

    String studentName;
    int studentId;

    // 2. STATIC VARIABLE (Common to all objects - Stored in Static Area)
    static String collegeName;

    // 3. STATIC BLOCK (Runs once when class is loaded, before main method)
    static {
        collegeName = "ABC Technical College";
        System.out.println("Static Block: College name initialized to " + collegeName);
    }

    // 4. DEFAULT CONSTRUCTOR
    // Used if no values are provided during object creation
    public Day4Classesbjects() {
        System.out.println("Default Constructor: A blank student record created.");
    }

    // 5. PARAMETERIZED CONSTRUCTOR (Constructor Overloading)
    // Uses 'this' keyword to distinguish between local parameter and instance variable
    public Day4Classesbjects(String studentName, int studentId) {
        this.studentName = studentName; // 'this' refers to the Instance Variable
        this.studentId = studentId;
        System.out.println("Parameterized Constructor: Record created for " + studentName);
    }

    public Day4Classesbjects(String studentName, int studentId, int gender) {
        this.studentName = studentName;// 'this' refers to the Instance Variable
        this.studentId = studentId;
        System.out.println("Parameterized Constructor: Record created for " +  this.studentName +gender);
    }

    // 6. STATIC METHOD
    // Can be called using ClassName.methodName() without an object
    public static void updateCollege(String newCollege) {
        collegeName = newCollege;
        // LIMITATION CHECK:
       // System.out.println(studentName); // ERROR: Cannot access non-static variable in static method
        // this.studentName = "Error";    // ERROR: 'this' cannot be used in static context
    }

    // 7. NON-STATIC METHOD (Instance Method)
    // Needs an object to run. Can access both static and non-static members.
    public void displayProfile() {
        System.out.println("ID: " + studentId + " | Name: " + studentName + " | College: " + collegeName);
    }

    public static void main(String[] args) {

        System.out.println("--- Starting Main Method ---");

        // 8. OBJECT CREATION
        // Car car1 = new Car(); logic applied here
        // Student = Class | s1 = Reference Variable | new = Memory Allocation | Student() = Constructor Call
        Day4Classesbjects s1 = new Day4Classesbjects(); // Calls Default
        s1.studentName = "Suresh";
        s1.studentId = 501;

        // 9. CONSTRUCTOR OVERLOADING
        Day4Classesbjects s2 = new Day4Classesbjects("Ramesh", 502);


        // Calls Parameterized
        Day4Classesbjects s3 = new Day4Classesbjects("Ramesh", 502, 18);

        // 10. CALLING METHODS
        System.out.println("\n--- Profiles Before College Update ---");
        s1.displayProfile();
        s2.displayProfile();

        // 11. STATIC USAGE
        // Calling static method using Class Name (Like a Notice Board update)
        Day4Classesbjects.updateCollege("XYZ Global University");

        System.out.println("\n--- Profiles After College Update ---");
        s1.displayProfile();
        s2.displayProfile(); // Both s1 and s2 changed because collegeName is Static

    }
}