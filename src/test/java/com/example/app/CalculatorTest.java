package com.example.app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Calculator class.
 */
@DisplayName("Calculator Tests")
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Nested
    @DisplayName("Addition Tests")
    class AdditionTests {
        @Test
        @DisplayName("Should add two positive numbers correctly")
        void testAddPositiveNumbers() {
            assertEquals(15, calculator.add(10, 5));
        }

        @Test
        @DisplayName("Should add positive and negative numbers")
        void testAddPositiveAndNegative() {
            assertEquals(5, calculator.add(10, -5));
        }

        @Test
        @DisplayName("Should add zero")
        void testAddZero() {
            assertEquals(10, calculator.add(10, 0));
        }

        @Test
        @DisplayName("Should add two negative numbers")
        void testAddNegativeNumbers() {
            assertEquals(-15, calculator.add(-10, -5));
        }
    }

    @Nested
    @DisplayName("Subtraction Tests")
    class SubtractionTests {
        @Test
        @DisplayName("Should subtract two positive numbers correctly")
        void testSubtractPositiveNumbers() {
            assertEquals(5, calculator.subtract(10, 5));
        }

        @Test
        @DisplayName("Should handle negative result in subtraction")
        void testSubtractNegativeResult() {
            assertEquals(-5, calculator.subtract(5, 10));
        }

        @Test
        @DisplayName("Should subtract zero")
        void testSubtractZero() {
            assertEquals(10, calculator.subtract(10, 0));
        }
    }

    @Nested
    @DisplayName("Multiplication Tests")
    class MultiplicationTests {
        @Test
        @DisplayName("Should multiply two positive numbers")
        void testMultiplyPositiveNumbers() {
            assertEquals(50, calculator.multiply(10, 5));
        }

        @Test
        @DisplayName("Should multiply by zero")
        void testMultiplyByZero() {
            assertEquals(0, calculator.multiply(10, 0));
        }

        @Test
        @DisplayName("Should multiply positive and negative numbers")
        void testMultiplyPositiveAndNegative() {
            assertEquals(-50, calculator.multiply(10, -5));
        }

        @Test
        @DisplayName("Should multiply two negative numbers")
        void testMultiplyNegativeNumbers() {
            assertEquals(50, calculator.multiply(-10, -5));
        }
    }

    @Nested
    @DisplayName("Division Tests")
    class DivisionTests {
        @Test
        @DisplayName("Should divide two positive numbers")
        void testDividePositiveNumbers() {
            assertEquals(2, calculator.divide(10, 5));
        }

        @Test
        @DisplayName("Should throw exception when dividing by zero")
        void testDivideByZeroThrowsException() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10, 0),
                "Division by zero should throw IllegalArgumentException"
            );
            assertEquals("Divisor cannot be zero", exception.getMessage());
        }

        @Test
        @DisplayName("Should divide negative by positive")
        void testDivideNegativeByPositive() {
            assertEquals(-2, calculator.divide(-10, 5));
        }
    }

    @Nested
    @DisplayName("Square Tests")
    class SquareTests {
        @Test
        @DisplayName("Should square a positive number")
        void testSquarePositive() {
            assertEquals(25, calculator.square(5));
        }

        @Test
        @DisplayName("Should square a negative number")
        void testSquareNegative() {
            assertEquals(25, calculator.square(-5));
        }

        @Test
        @DisplayName("Should square zero")
        void testSquareZero() {
            assertEquals(0, calculator.square(0));
        }
    }

    @Nested
    @DisplayName("Positive Check Tests")
    class PositiveCheckTests {
        @Test
        @DisplayName("Should return true for positive number")
        void testIsPositive() {
            assertTrue(calculator.isPositive(5));
        }

        @Test
        @DisplayName("Should return false for zero")
        void testIsPositiveZero() {
            assertFalse(calculator.isPositive(0));
        }

        @Test
        @DisplayName("Should return false for negative number")
        void testIsPositiveNegative() {
            assertFalse(calculator.isPositive(-5));
        }
    }
}
