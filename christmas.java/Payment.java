import java.util.Scanner;

class Payment {
    void processPayment(double amount) {
    }
}

class UPIPayment extends Payment {
    @Override
    void processPayment(double amount) {
        double charge = amount * 0.01;

        System.out.println("Payment Method: UPI");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " +
                           (amount + charge));
    }
}

class CardPayment extends Payment {
    @Override
    void processPayment(double amount) {
        double charge = amount * 0.02;

        System.out.println("Payment Method: CARD");
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " +
                           (amount + charge));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        double amount = sc.nextDouble();

        Payment p;

        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
        } else {
            p = new CardPayment();
        }

        p.processPayment(amount);
    }
}