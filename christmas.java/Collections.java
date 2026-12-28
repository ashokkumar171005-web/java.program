import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> prices = new ArrayList<>();

        int total = 0;

        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            prices.add(price);
            total += price;
        }

        int highest = Collections.max(prices);
        int lowest = Collections.min(prices);

        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + highest);
        System.out.println("Lowest Price: " + lowest);
    }
}