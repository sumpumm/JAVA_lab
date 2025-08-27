package lab_3;


class Box {
    // Instance variables
    double length;
    double breadth;
    double height;

    // Method to display the dimensions
    void displayDimensions() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Height: " + height);
    }

    // Method to calculate and display the volume
    void displayVolume() {
        double volume = length * breadth * height;
        System.out.println("Volume: " + volume);
    }
}

public class LAB_3 {
    public static void main(String[] args) {
        Box box1 = new Box();
        box1.length = 5;
        box1.breadth = 3;
        box1.height = 2;
        System.out.println("Lab 3 by Samarpan Piya");
        System.out.println("Box 1:");
        box1.displayDimensions();
        box1.displayVolume();

        System.out.println();

        // Create second Box object
        Box box2 = new Box();
        box2.length = 10;
        box2.breadth = 4;
        box2.height = 6;

        System.out.println("Box 2:");
        box2.displayDimensions();
        box2.displayVolume();
    }
    
}
