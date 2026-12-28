import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int deposits = 0, withdrawals = 0;

        for (int i = 1; i <= n; i++) {
            int amount = sc.nextInt();

            if (amount > 0) {
                deposits += amount;
            } else {
                withdrawals += Math.abs(amount);
            }
        }

        int net = deposits - withdrawals;

        System.out.println("Total Deposits: " + deposits);
        System.out.println("Total Withdrawals: " + withdrawals);
        System.out.println("Net Amount: " + net);
    }
}