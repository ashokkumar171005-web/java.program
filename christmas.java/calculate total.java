import java.util.Scanner;

public class Main {
    static int calculateTotal(int payment, int months) {
        if (months == 0) {
            return 0;
        }

        return payment + calculateTotal(payment, months - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int payment = sc.nextInt();
        int months = sc.nextInt();

        System.out.println("Total Payment: " +
                calculateTotal(payment, months));
    }
}