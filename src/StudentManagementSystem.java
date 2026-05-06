import java.util.*;

// Real-time Entity Class
class Student {
    int id;
    String name;
    double grade;

    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "[ID=" + id + ", Name=" + name + ", Grade=" + grade + "]";
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {

        // 1. Initialization (ArrayList with Object Type)
        List<Student> studentList = new ArrayList<>();

        // 2. CREATE (Add operations)
        studentList.add(new Student(101, "Aditya", 85.5));
        studentList.add(new Student(102, "Suresh", 92.0));
        studentList.add(new Student(103, "Ramesh", 78.0));

        // Adding at a specific index
        studentList.add(1, new Student(104, "Venkat", 88.0));

        System.out.println("Total Students: " + studentList.size());

        // 3. READ (Accessing and Iterating)
        System.out.println("\n--- Current Student List ---");
        for (Student s : studentList) {
            System.out.println(s);
        }

        // 4. SEARCH (Checking existence)
        // Checking by index
        Student secondStudent = studentList.get(1);
        System.out.println("\nSearching Index 1: Found " + secondStudent.name);

        // 5. UPDATE (Setting new value)
        studentList.set(2, new Student(102, "Suresh Kumar", 95.0));
        System.out.println("Updated Student 102 name to Suresh Kumar.");

        // 6. SORTING (Advanced - using Comparator)
        // Sorting students by Grade (Low to High)
        studentList.sort((s1, s2) -> Double.compare(s1.grade, s2.grade));
        System.out.println("\n--- Students Sorted by Grade ---");
        studentList.forEach(System.out::println);

        // 7. DELETE (Remove operations)
        studentList.remove(3); // Removing by index
        System.out.println("\nAfter removing one student, Size: " + studentList.size());

        // 8. UTILITY Operations
        boolean isEmpty = studentList.isEmpty();
        boolean hasStudent = studentList.contains(secondStudent);

        System.out.println("Is list empty? " + isEmpty);
        System.out.println("Does list contain Venkat? " + hasStudent);

        // 9. CLEAR (Remove all)
        studentList.clear();
        System.out.println("List cleared. Final size: " + studentList.size());
    }
}