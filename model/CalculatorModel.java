package model;

/**
 * The Model component of the Calculator application.
 * This class handles all the business logic and data manipulation.
 * It performs basic arithmetic operations.
 */
public class CalculatorModel {

    /**
     * Adds two numbers.
     * 
     * @param a The first number.
     * @param b The second number.
     * @return The sum of a and b.
     */
    public double add(double a, double b) {
        return (a + b);
    }

    /**
     * Subtracts the second number from the first number.
     * 
     * @param a The first number.
     * @param b The second number.
     * @return The difference between a and b.
     */
    public double sub(double a, double b) {
        return (a - b);
    }

    /**
     * Multiplies two numbers.
     * 
     * @param a The first number.
     * @param b The second number.
     * @return The product of a and b.
     */
    public double mul(double a, double b) {
        return (a * b);
    }

    /**
     * Divides the first number by the second number.
     * 
     * @param a The dividend.
     * @param b The divisor.
     * @return The quotient of a divided by b.
     * @throws ArithmeticException if b is 0.
     */
    public double div(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return (a / b);
    }
}