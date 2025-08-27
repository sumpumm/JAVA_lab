/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

interface Printable {
    void print();
}

// Second interface
interface Showable {
    void show();
}

// Class implementing both interfaces
class Demo implements Printable, Showable {
    public void print() {
        System.out.println("Printing...");
    }

    public void show() {
        System.out.println("Showing...");
    }
}
public class q8_d {
     public static void main(String[] args) {
         System.out.println("Lab 3 by Samarpan Piya");
        Demo obj = new Demo();
        obj.print();
        obj.show();
    }
}
