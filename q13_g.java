/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class CountdownThread extends Thread {
    CountdownThread() { super("CountdownThread"); }

    @Override
    public void run() {
        for (int i = 100; i >= 1; i--) {
            System.out.println(i);
            try {
                Thread.sleep(3000);  // 3 seconds
            } catch (InterruptedException ignored) {}
        }
    }
}
public class q13_g {
     public static void main(String[] args) {
         System.out.println("Lab 3 by Samarpan Piya");
        new CountdownThread().start();
    }
}
