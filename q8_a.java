/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Derived class
class Dog extends Animal {
    // Method overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class q8_a {
     public static void main(String[] args) {
         System.out.println("Lab 3 by Samarpan Piya");
        Animal obj = new Dog();  // Parent reference, child object
        obj.sound();  // Calls Dog's overridden method
    }
}
