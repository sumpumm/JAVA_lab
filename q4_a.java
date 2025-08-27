/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

/**
 *
 * @author samar
 */
public class q4_a {
    void add(int a, int b) {
        System.out.println("Sum of two integers: " + (a + b));
    }

    // Method to add three integers
    void add(int a, int b, int c) {
        System.out.println("Sum of three integers: " + (a + b + c));
    }

    // Method to add two double values
    void add(double a, double b) {
        System.out.println("Sum of two doubles: " + (a + b));
    }

    public static void main(String[] args) {
        q4_a obj = new q4_a();
        System.out.println("Lab 3 by Samarpan Piya");
        obj.add(5, 10);         // Calls the first method
        obj.add(3, 4, 5);       // Calls the second method
        obj.add(2.5, 3.7);      // Calls the third method
    }
}
