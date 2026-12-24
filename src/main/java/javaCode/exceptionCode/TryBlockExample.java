package main.java.javaCode.exceptionCode;

public class TryBlockExample {
    public static void main(String[] args) {
        // This will cause a compilation error
        // try {
        //     int result = 10 / 0;
        // }

        // Correct usage with catch block
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.err.println("Error: Division by zero");
        }

        // Correct usage with finally block
        try {
            // Code that may throw an exception
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[3]);
        } finally {
            System.out.println("Finally block executed");
        }

        // Correct usage with both catch and finally blocks
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.err.println("Error: Division by zero");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
