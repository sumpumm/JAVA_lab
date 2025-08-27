/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

import java.util.Scanner;

/**
 *
 * @author samar
 */
public class q3_b {
    public static void main(String[] args) {
         int[][] matrix = new int[3][3];
        Scanner sc = new Scanner(System.in);
        System.out.println("Lab 3 by Samarpan Piya");
        System.out.println("Enter elements of 3x3 matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("The Matrix is:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Diagonal Elements:");
        for (int i = 0; i < 3; i++) {
            System.out.println(matrix[i][i]); // Main diagonal elements
        }

        sc.close();
    }
}
