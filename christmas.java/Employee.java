import java.util.Scanner;

class Employee {
    int id;
    String name;
    double basic;

    Employee(int id, String name, double basic) {
        this.id = id;
        this.name = name;
        this.basic = basic;
    }

    double calculateSalary() {
        return basic;
    }
}

class Developer extends Employee {
    Developer(int id, String name, double basic) {
        super(id, name, basic);
    }

    @Override
    double calculateSalary() {
        return basic * 1.20;
    }
}

class Manager extends Employee {
    Manager(int id, String name, double basic) {
        super(id, name, basic);
    }

    @Override
    double calculateSalary() {
        return basic * 1.40;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double basic = sc.nextDouble();

        Employee e;

        if (type.equalsIgnoreCase("Developer")) {
            e = new Developer(id, name, basic);
        } else {
            e = new Manager(id, name, basic);
        }

        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " +
                           e.calculateSalary());
    }
}