
package lab_3;

/**
 *
 * @author samar
 */
public class q13_a implements Runnable {
    @Override
    public void run() {
        System.out.println("Runnable thread running: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        System.out.println("Lab 3 by Samarpan Piya");
        Thread t = new Thread(new q13_a(), "MyRunnableThread");
        t.start();
    }
}
