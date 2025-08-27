/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

// Parent class
class Figure {
    double area() {
        System.out.println("Area not defined");
        return 0;
    }
}

// Rectangle class
class Rectangle extends Figure {
    double length = 5, breadth = 3;
    @Override
    double area() {
        return length * breadth;
    }
}

// Triangle class
class Triangle extends Figure {
    double base = 4, height = 6;
    @Override
    double area() {
        return 0.5 * base * height;
    }
}
public class q8_b {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        Figure fig;

        fig = new Rectangle();
        System.out.println("Rectangle area: " + fig.area());

        fig = new Triangle();
        System.out.println("Triangle area: " + fig.area());
    }
}
