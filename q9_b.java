/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

 class InnerClassExample {

    // Outer class
    class Inner {
        void display() {
            System.out.println("Inside Non-Static Inner Class");
        }
    }
}
public class q9_b {
     public static void main(String[] args) {
         System.out.println("Lab 3 by Samarpan Piya");
        InnerClassExample outer = new InnerClassExample();
        InnerClassExample.Inner inner = outer.new Inner(); // Requires outer object
        inner.display();
    }
}
