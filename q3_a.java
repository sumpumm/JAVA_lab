/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;


public class q3_a {
    public static void main(String[] args) {
         int[] numbers = new int[15];

        // Storing first 15 natural numbers
        for (int i = 0; i < 15; i++) {
            numbers[i] = i + 1;
        }

        // Sum of 3rd and last element (indexing starts from 0)
        int sum = numbers[2] + numbers[14];
        System.out.println("Lab 3 by Samarpan Piya");
        System.out.println("Sum of 3rd and last element: " + sum);
    }
}
