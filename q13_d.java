/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class PriorityDemo extends Thread {
    PriorityDemo(String name) { super(name); }
    @Override
    public void run() {
        System.out.println(getName() + " priority: " + getPriority());
    }
}
public class q13_d {
        public static void main(String[] args) {
            System.out.println("Lab 3 by Samarpan Piya");
        PriorityDemo low = new PriorityDemo("LowPriority");
        PriorityDemo high = new PriorityDemo("HighPriority");

        low.setPriority(Thread.MIN_PRIORITY);   // 1
        high.setPriority(Thread.MAX_PRIORITY);  // 10

        low.start();
        high.start();
    }
    
}
