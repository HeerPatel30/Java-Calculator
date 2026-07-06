package com.example.app;

/**
 * Simple calculator utility for basic arithmetic operations.
 */
public class Calculator {

    /**
     * Adds two numbers.
     *
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts second number from first number.
     *
     * @param a first number
     * @param b second number
     * @return difference of a and b
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two numbers.
     *
     * @param a first number
     * @param b second number
     * @return product of a and b
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides first number by second number.
     *
     * @param a dividend
     * @param b divisor
     * @return quotient of a divided by b
     * @throws IllegalArgumentException if b is 0
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        return a / b;
    }

    /**
     * Calculates the square of a number.
     *
     * @param a number to square
     * @return square of a
     */
    public int square(int a) {
        return a * a;
    }

    /**
     * Checks if a number is positive.
     *
     * @param a number to check
     * @return true if a is positive, false otherwise
     */
    public boolean isPositive(int a) {
        return a > 0;
    }
}
