
import java.util.Scanner;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    public BankAccount(String name, String accountNumber, double balance) {
        if (accountNumber.isEmpty() || balance < 0) {
            throw new IllegalArgumentException("Invalid account details");
        }

        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }
}

abstract class PaymentMethod {
    public abstract boolean pay(BankAccount account, double amount);
}

class UPIPayment extends PaymentMethod {
    private String upiPin;

    public UPIPayment(String upiPin) {
        if (!upiPin.matches("\\d{4}")) {
            throw new IllegalArgumentException("UPI PIN must contain 4 digits");
        }
        this.upiPin = upiPin;
    }

    public boolean verifyPin(String pin) {
        return upiPin.equals(pin);
    }

    @Override
    public boolean pay(BankAccount account, double amount) {
        if (amount <= 0 || account.getBalance() < amount) {
            return false;
        }

        account.setBalance(account.getBalance() - amount);
        return true;
    }

    public boolean transfer(BankAccount sender, BankAccount receiver,
                           String pin, double amount) {

        if (!verifyPin(pin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            System.out.println();
            System.out.println("Sender Balance: " + sender.getBalance());
            System.out.println("Receiver Balance: " + receiver.getBalance());
            return false;
        }

        if (amount <= 0) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid Amount");
            return false;
        }

        if (sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");
            System.out.println();
            System.out.println("Sender Balance: " + sender.getBalance());
            System.out.println("Receiver Balance: " + receiver.getBalance());
            return false;
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        System.out.println("UPI Transaction Successful");
        System.out.println();
        System.out.println("Sender: " + sender.getName());
        System.out.println("Receiver: " + receiver.getName());
        System.out.println("Transferred Amount: " + amount);
        System.out.println("Sender Balance: " + sender.getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());

        return true;
    }
}

class DebitCardPayment extends PaymentMethod {
    private String cardNumber;
    private String cvv;

    public DebitCardPayment(String cardNumber, String cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean pay(BankAccount account, double amount) {
        if (amount > 0 && account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Debit Card Payment Successful");
            System.out.println("Remaining Balance: " + account.getBalance());
            return true;
        }

        System.out.println("Debit Card Payment Failed");
        return false;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        double balance1 = sc.nextDouble();
        String pin1 = sc.next();

        sc.nextLine();

        String name2 = sc.nextLine();
        String acc2 = sc.nextLine();
        double balance2 = sc.nextDouble();
        String pin2 = sc.next();

        String enteredPin = sc.next();
        double amount = sc.nextDouble();

        BankAccount sender = new BankAccount(name1, acc1, balance1);
        BankAccount receiver = new BankAccount(name2, acc2, balance2);

        UPIPayment upi = new UPIPayment(pin1);

        upi.transfer(sender, receiver, enteredPin, amount);

        sc.close();
    }
}