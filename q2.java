package lab_3;

class Money {
    private int rupee;
    private int paisa;

    // Method to set the money values
    public void setMoney(int rupee, int paisa) {
        this.rupee = rupee;
        this.paisa = paisa;
    }

    // Method to display the money values
    public void displayMoney() {
        System.out.println(rupee + " Rupee, " + paisa + " Paisa");
    }

    // Method to add two Money objects
    public void addMoney(Money m1, Money m2) {
        int totalPaisa = m1.paisa + m2.paisa;
        int totalRupee = m1.rupee + m2.rupee + (totalPaisa / 100);
        totalPaisa = totalPaisa % 100;
        this.rupee = totalRupee;
        this.paisa = totalPaisa;
    }
}

public class q2 {
    public static void main(String[] args) {
        Money money1 = new Money();
        Money money2 = new Money();
        Money sum = new Money();

        // Initialize the first two objects
        money1.setMoney(5, 75);
        money2.setMoney(7, 30);

        System.out.println("Lab 3 by Samarpan Piya");
        // Display the initial values
        System.out.println("Money 1:");
        money1.displayMoney();

        System.out.println("Money 2:");
        money2.displayMoney();

        // Add money1 and money2, store result in sum
        sum.addMoney(money1, money2);

        // Display the result
        System.out.println("Sum:");
        sum.displayMoney();
    }
}
