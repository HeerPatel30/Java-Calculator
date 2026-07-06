package com.example.app;

/**
 * Main entry point for the Java application.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Java Calculator Application ===");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println();

        Calculator calculator = new Calculator();

        // Demonstrate calculator operations
        System.out.println("Calculator Demo:");
        System.out.println("Add 10 + 5 = " + calculator.add(10, 5));
        System.out.println("Subtract 10 - 5 = " + calculator.subtract(10, 5));
        System.out.println("Multiply 10 * 5 = " + calculator.multiply(10, 5));
        System.out.println("Divide 10 / 5 = " + calculator.divide(10, 5));
        System.out.println("Square of 5 = " + calculator.square(5));
        System.out.println("Is 5 positive? " + calculator.isPositive(5));

        System.out.println("\nApplication completed successfully!");
    }
}
