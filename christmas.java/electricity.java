import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double amount = sc.nextDouble();
        boolean premium = sc.nextBoolean();

        int discount = 0;

        if (amount >= 10000) {
            discount = 30;
        } else if (amount >= 5000) {
            discount = 20;
        } else if (amount >= 1000) {
            discount = 10;
        }

        double total = amount - amount * discount / 100;
        double premiumDiscount = 0;

        if (premium) {
            premiumDiscount = total * 5 / 100;
            total -= premiumDiscount;
        }

        System.out.println("Purchase Amount: " + (int)amount);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Premium Discount: " + (premium ? 5 : 0) + "%");
        System.out.println("Final Amount: " + (int)total);
    }
}