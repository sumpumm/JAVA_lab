/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_3;

class Counter {
    private int count = 0;

    // synchronized method
    public synchronized void increment() {
        count++;
        System.out.println(Thread.currentThread().getName() + " -> " + count);
    }
}

class SyncMethodDemo extends Thread {
    static Counter counter = new Counter();
    SyncMethodDemo(String name) { super(name); }
    @Override
    public void run() {
        for(int i = 0; i < 5; i++) {
            counter.increment();
            try { Thread.sleep(50); } catch (InterruptedException ignored) {}
        }
    }
}
class q13_e {
    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        new SyncMethodDemo("T1").start();
        new SyncMethodDemo("T2").start();
    }
}
