/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class Animal {
    String name;

    // Parameterized constructor
    Animal(String name) {
        this.name = name;
        System.out.println("Animal constructor called. Name set to: " + name);
    }

    void displayName() {
        System.out.println("Animal name: " + name);
    }
}

// Intermediate class
class Mammal extends Animal {
    String name; // This hides Animal's 'name'

    // Constructor calling the Animal's constructor using super
    Mammal(String animalName, String mammalName) {
        super(animalName);  // calls Animal's constructor
        this.name = mammalName;
        System.out.println("Mammal constructor called. Name set to: " + mammalName);
    }

    void displayNames() {
        System.out.println("Mammal name: " + name);       // refers to Mammal's name
        System.out.println("Animal name using super: " + super.name); // refers to Animal's name
    }
}

// Derived class
class Dog extends Mammal {

    // Dog's constructor calls Mammal's constructor
    Dog(String animalName, String mammalName) {
        super(animalName, mammalName);  // Calls Mammal constructor
        System.out.println("Dog constructor called.");
    }

    void displayAll() {
        displayNames();   // Calls Mammal's method
    }
}
public class q7 {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        // Creating Dog object triggers constructor chaining
        Dog dog = new Dog("Animal", "Mammal");

        // Display names
        dog.displayAll();
    }
}
