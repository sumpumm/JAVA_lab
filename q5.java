package lab_3;

final class q5 {
     static int count = 0;

    // Final variable
    final int finalVariable;

    // Static block
    static {
        System.out.println("Static block executed.");
    }

    // Constructor initializing the final variable
    q5() {
        finalVariable = 100;
        count++;
        System.out.println("Constructor called. Final variable: " + finalVariable);
    }

    // Static method
    static void displayCount() {
        System.out.println("Total objects created: " + count);
    }

    // Final method
    final void showMessage() {
        System.out.println("This is a final method. It cannot be overridden.");
    }

    public static void main(String[] args) {
        // Static block runs first automatically
        System.out.println("Lab 3 by Samarpan Piya");
       q5 obj1 = new q5();
        q5 obj2 = new q5();

        // Call static method
        displayCount();

        // Call final method
        obj1.showMessage();
    } 
}
