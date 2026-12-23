
import java.util.Scanner;

public class ATMTransaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();

        int[] transactions = new int[n];

        System.out.println("Enter transaction amounts:");

        for (int i = 0; i < n; i++) {
            transactions[i] = sc.nextInt();
        }

        System.out.println("\nTransactions above Rs.1000:");

        for (int i = 0; i < n; i++) {
            if (transactions[i] > 1000) {
                System.out.println("Rs." + transactions[i]);
            }
        }

        sc.close();
    }
}
