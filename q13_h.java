/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class CountupRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
            try {
                Thread.sleep(2000);  // 2 seconds
            } catch (InterruptedException ignored) {}
        }
    }
}
public class q13_h {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        Thread t = new Thread(new CountupRunnable(), "CountupRunnable");
        t.start();
    }
}
