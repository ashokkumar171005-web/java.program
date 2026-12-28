import java.util.Scanner;

public class Main {
    static int calculateDeliveryCharge(int distance) {
        if (distance <= 3) {
            return distance * 20;
        } else if (distance <= 7) {
            return 60 + (distance - 3) * 15;
        } else {
            return 60 + 60 + (distance - 7) * 10;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int distance = sc.nextInt();

        System.out.println("Delivery Charge: " +
                           calculateDeliveryCharge(distance));
    }
}