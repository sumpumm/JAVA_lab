/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

interface Shape {
    double area(double x, double y);
    double perimeter(double x, double y);
}

// Rectangle implements Shape
class Rectangle implements Shape {
    // Instance variables for rectangle dimensions
    private double length;
    private double breadth;

    // Constructor to initialize dimensions
    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    // Implement area method (using parameters, but we'll pass instance vars)
    @Override
    public double area(double x, double y) {
        return x * y;
    }

    // Implement perimeter method
    @Override
    public double perimeter(double x, double y) {
        return 2 * (x + y);
    }

    // Convenience methods to compute using this object's dimensions
    public double area() {
        return area(length, breadth);
    }

    public double perimeter() {
        return perimeter(length, breadth);
    }

    // Display the results
    public void display() {
        System.out.println("Rectangle [length = " + length + ", breadth = " + breadth + "]");
        System.out.println("Area      = " + area());
        System.out.println("Perimeter = " + perimeter());
    }
}
public class q11 {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        // Create a Rectangle instance
        Rectangle rect = new Rectangle(5.0, 3.0);

        // Demonstrate interface implementation
        rect.display();
    }
    
}
