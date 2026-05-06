package day14;

import java.util.*;

// 1. ENUM: Defines a fixed set of constants (Product Categories)
enum Category {
    DRINK, SNACK, ELECTRONIC
}

// 2. GENERIC CLASS: 'Box' can hold any type of object (T)
class Box<T> {
    private T item;

    public void add(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }
}

public class GenericsDemo {

    // 3. GENERIC METHOD: Uses <E> to work with any array type
    public static <E> void displayItems(E[] items) {
        for (E item : items) {
            System.out.print("[" + item + "] ");
        }
        System.out.println();
    }

    // 4. WILDCARDS (?):
    // Upper Bounded (? extends Number) - Accepts List of Integer, Double, etc.
    public static void printPrices(List<? extends Number> prices) {
        System.out.print("Prices: ");
        for (Number p : prices) {
            System.out.print("$" + p + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // --- Testing Enum ---
        Category cat = Category.DRINK;
        System.out.println("Category selected: " + cat);

        // --- Testing Generic Class ---
        Box<String> stringBox = new Box<>();
        stringBox.add("Orange Juice");
        System.out.println("Vending Machine Item: " + stringBox.get());

        // --- Testing Generic Method ---
        String[] menu = {"Coke", "Water", "Pepsi"};
        System.out.print("Full Menu: ");
        displayItems(menu);

        // --- Testing Wildcards ---
        List<Double> priceList = Arrays.asList(1.50, 2.00, 1.25);
        printPrices(priceList);
    }
}
