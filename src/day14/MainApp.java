package day14;

import com.company.models.*; // Importing our user-defined package
import java.util.*;
import java.util.stream.Collectors;
import java.util.function.Predicate;

public class MainApp {
    public static void main(String[] args) {

        // 1. Data Source (List of Employees)
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "IT", 75000),
                new Employee("Bob", "HR", 45000),
                new Employee("Charlie", "IT", 30000),
                new Employee("David", "Sales", 60000)
        );

        // 2. Using a Predicate (Lambda Expression)
        // Check if salary is greater than 50,000
        Predicate<Employee> isHighPaid = emp -> emp.getSalary() > 50000;

        // 3. Stream API Pipeline
        List<String> result = employees.stream()
                .filter(isHighPaid)                 // Filter based on our Lambda
                .filter(e -> e.getDepartment().equals("IT")) // Filter by Department
                .map(e -> e.getName().toUpperCase()) // Transform name to Uppercase
                .collect(Collectors.toList());      // Collect into a new List

        // 4. Using Consumer (forEach with Method Reference)
        System.out.println("High paid IT Employees:");
        result.forEach(System.out::println);
    }
}
