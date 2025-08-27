/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;
class MyException extends Exception {
    public MyException(String message) {
        super(message);
    }
}
public class q12 {
    // (a) Demonstrate try, catch, and finally
    static void demoTryCatchFinally() {
        System.out.println("=== (a) try-catch-finally ===");
        try {
            int[] arr = new int[3];
            System.out.println("Accessing arr[5]: " + arr[5]);  // will throw
        } catch (ArrayIndexOutOfBoundsException ex) {
            System.out.println("Caught exception: " + ex);
        } finally {
            System.out.println("Finally block always executes");
        }
        System.out.println();
    }

    // (b) Multiple catch blocks
    static void demoMultipleCatch() {
        System.out.println("=== (b) multiple catch ===");
        try {
            String s = null;
            System.out.println(s.length());           // NullPointerException
            int num = Integer.parseInt("not a num"); // NumberFormatException
        } catch (NullPointerException ex) {
            System.out.println("Caught NullPointerException: " + ex);
        } catch (NumberFormatException ex) {
            System.out.println("Caught NumberFormatException: " + ex);
        } catch (Exception ex) {
            System.out.println("Caught general Exception: " + ex);
        }
        System.out.println();
    }

    // (c) Nested try statements
    static void demoNestedTry() {
        System.out.println("=== (c) nested try ===");
        try {
            int a = 10 / 0;  // ArithmeticException
        } catch (ArithmeticException ex) {
            System.out.println("Outer catch caught: " + ex);
            try {
                int[] arr = new int[2];
                System.out.println(arr[3]);  // ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException ex2) {
                System.out.println("Inner catch caught: " + ex2);
            }
        }
        System.out.println();
    }

    // (d) Demonstrate throw keyword
    static void demoThrow() {
        System.out.println("=== (d) throw keyword ===");
        String input = "abc";
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("Input is not numeric: " + input);
        }
    }

    // (e) Demonstrate throws keyword
    static void demoThrows() throws Exception {
        System.out.println("=== (e) throws keyword ===");
        // Simulate an error condition
        throw new Exception("Demo exception thrown by method");
    }

    // (f) Custom (user‑defined) exception
    static void demoCustomException(int value) throws MyException {
        System.out.println("=== (f) custom exception ===");
        if (value < 0) {
            throw new MyException("Negative value not allowed: " + value);
        }
        System.out.println("Value is valid: " + value);
    }

    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        // (a)
        demoTryCatchFinally();

        // (b)
        demoMultipleCatch();

        // (c)
        demoNestedTry();

        // (d)
        System.out.println("=== (d) calling demoThrow ===");
        try {
            demoThrow();
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught in main: " + ex);
        }
        System.out.println();

        // (e)
        System.out.println("=== (e) calling demoThrows ===");
        try {
            demoThrows();
        } catch (Exception ex) {
            System.out.println("Caught in main: " + ex);
        }
        System.out.println();

        // (f)
        System.out.println("=== (f) calling demoCustomException ===");
        try {
            demoCustomException(-5);
        } catch (MyException ex) {
            System.out.println("Caught custom exception: " + ex);
        }
        try {
            demoCustomException(10);
        } catch (MyException ex) {
            System.out.println("This will not execute");
        }
    }
}
