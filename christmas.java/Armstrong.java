import java.util.Scanner;

public class Main {
    static boolean isArmstrong(int number) {
        int temp = number;
        int count = 0;
        int sum = 0;

        do {
            count++;
            temp /= 10;
        } while (temp > 0);

        temp = number;

        do {
            int digit = temp % 10;
            sum += (int)Math.pow(digit, count);
            temp /= 10;
        } while (temp > 0);

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number +
                    " is an Armstrong Number");
        } else {
            System.out.println(number +
                    " is Not an Armstrong Number");
        }
    }
}