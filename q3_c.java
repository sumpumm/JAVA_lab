/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

/**
 *
 * @author samar
 */
public class q3_c {
    public static void main(String[] args) {
        int[][] jagged = new int[3][];
        jagged[0] = new int[2]; // 1st row has 2 columns
        jagged[1] = new int[3]; // 2nd row has 3 columns
        jagged[2] = new int[4]; // 3rd row has 4 columns

        // Initializing values
        int count = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = count++;
            }
        }

        // Displaying the jagged array
        System.out.println("Lab 3 by Samarpan Piya");
        System.out.println("Jagged Array:");
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }
    }

