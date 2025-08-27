/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class StaticNestedClassExample {

    // Outer class
    static class Nested {
        void display() {
            System.out.println("Inside Static Nested Class");
        }
    }
}
public class q9_a {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        StaticNestedClassExample.Nested obj = new StaticNestedClassExample.Nested();
        obj.display();
    }
}
