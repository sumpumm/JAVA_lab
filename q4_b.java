package lab_3;

public class q4_b {
    int length, breadth;

    // Default constructor
    q4_b() {
        length = 0;
        breadth = 0;
        System.out.println("Default constructor called");
    }

    // Constructor with one parameter
    q4_b(int side) {
        length = breadth = side;
        System.out.println("Square created with side: " + side);
    }

    // Constructor with two parameters
    q4_b(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
        System.out.println("Rectangle created with length: " + length + " and breadth: " + breadth);
    }

    void displayArea() {
        System.out.println("Area: " + (length * breadth));
    }

    public static void main(String[] args) {
        q4_b obj1 = new q4_b();  // Default constructor
        System.out.println("Lab 3 by Samarpan Piya");
        obj1.displayArea();

        q4_b obj2 = new q4_b(5); // Single parameter constructor
        obj2.displayArea();

       q4_b obj3 = new q4_b(4, 7); // Two parameter constructor
        obj3.displayArea();
    }
}

