/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class Student {
    protected int roll_no;

    void readRollNo(int roll) {
        roll_no = roll;
    }

    void displayRollNo() {
        System.out.println("Roll No: " + roll_no);
    }
}

// Child Class of Student: Test
class Test extends Student {
    protected int marks1;
    protected int marks2;

    void readMarks(int m1, int m2) {
        marks1 = m1;
        marks2 = m2;
    }

    void displayMarks() {
        System.out.println("Marks 1: " + marks1);
        System.out.println("Marks 2: " + marks2);
    }
}

// Child Class of Test: Result
class Result extends Test {
    private int total;

    void calculateTotal() {
        total = marks1 + marks2;
    }

    void displayTotal() {
        System.out.println("Total Marks: " + total);
    }
}
public class q6 {
    public static void main(String[] args) {
        // Creating an object of Result class
        System.out.println("Lab 3 by Samarpan Piya");
        Result student1 = new Result();
        
        // Reading roll no and marks
        student1.readRollNo(101);
        student1.readMarks(85, 90);
        
        // Calculating total
        student1.calculateTotal();
        
        // Displaying all information
        student1.displayRollNo();
        student1.displayMarks();
        student1.displayTotal();

        System.out.println();

        // Another object to show multiple instances
        Result student2 = new Result();
        student2.readRollNo(102);
        student2.readMarks(78, 88);
        student2.calculateTotal();
        student2.displayRollNo();
        student2.displayMarks();
        student2.displayTotal();
    }
}
