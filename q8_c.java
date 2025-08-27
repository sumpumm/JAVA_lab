/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

abstract class Shape {
    abstract void draw();  // Abstract method

    void message() {       // Concrete method
        System.out.println("Drawing shapes...");
    }
}

// Concrete class
class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}
public class q8_c {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        Shape obj = new Circle();
        obj.message();
    }
}
