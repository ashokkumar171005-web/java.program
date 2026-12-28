import java.util.Scanner;

class Vehicle {
    String number, name;
    double price;

    Vehicle(String number, String name, double price) {
        this.number = number;
        this.name = name;
        this.price = price;
    }

    double calculateRent(int days) {
        return price * days;
    }
}

class Car extends Vehicle {
    Car(String number, String name, double price) {
        super(number, name, price);
    }

    @Override
    double calculateRent(int days) {
        return price * days * 1.10;
    }
}

class Bike extends Vehicle {
    Bike(String number, String name, double price) {
        super(number, name, price);
    }

    @Override
    double calculateRent(int days) {
        return price * days * 1.05;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        String number = sc.nextLine();
        String name = sc.nextLine();
        double price = sc.nextDouble();
        int days = sc.nextInt();

        Vehicle v;

        if (type.equalsIgnoreCase("Car")) {
            v = new Car(number, name, price);
        } else {
            v = new Bike(number, name, price);
        }

        System.out.println("Vehicle Type: " + type);
        System.out.println("Vehicle Name: " + name);
        System.out.println("Total Rent: " +
                           v.calculateRent(days));
    }
}