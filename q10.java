/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;
import java.util.Date;
import java.util.*;

public class q10 {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        // 1) Using fully qualified name (no import needed)
        java.util.Random random = new java.util.Random();
        int randNum = random.nextInt(100);
        System.out.println("Random number using fully qualified name: " + randNum);

        // 2) Using imported Date class (import java.util.Date;)
        Date today = new Date();
        System.out.println("Date using imported class: " + today);

        // 3) Using Scanner from wildcard import (import java.util.*;)
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello, " + name);
        scanner.close();
    }
}
