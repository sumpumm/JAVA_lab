/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;
// File: SyncBlockDemo.java
class BlockCounter {
    private int count = 0;
    private final Object lock = new Object();

    public void increment() {
        synchronized(lock) {               // synchronized block
            count++;
            System.out.println(Thread.currentThread().getName() + " -> " + count);
        }
    }
}

class SyncBlockDemo extends Thread {
    static BlockCounter counter = new BlockCounter();
    SyncBlockDemo(String name) { super(name); }
    @Override
    public void run() {
        for(int i = 0; i < 5; i++) {
            counter.increment();
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
        }
    }
}
public class q13_f {
     public static void main(String[] args) {
         System.out.println("Lab 3 by Samarpan Piya");
        new SyncBlockDemo("T1").start();
        new SyncBlockDemo("T2").start();
    }
}
