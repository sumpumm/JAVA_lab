package lab_3;

class AliveJoinDemo extends Thread {
    AliveJoinDemo(String name) {
        super(name);
    }

    @Override
    public void run() {
        for(int i = 1; i <= 5; i++) {
            System.out.println(getName() + " - count " + i);
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        }
    }
}
public class q13_c {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Lab 3 by Samarpan Piya");
        AliveJoinDemo t1 = new AliveJoinDemo("T1");
        AliveJoinDemo t2 = new AliveJoinDemo("T2");

        System.out.println("Before start: T1 alive? " + t1.isAlive());
        t1.start();
        t2.start();
        System.out.println("After start: T1 alive? " + t1.isAlive());

        t1.join();  // wait for t1 to finish
        System.out.println("After join: T1 alive? " + t1.isAlive());
        System.out.println("Main thread exiting.");
    }
    
}
