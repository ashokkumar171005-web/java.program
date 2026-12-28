import java.util.Scanner;

class Employee {
    int id;
    String name;
    int basic, bonus;

    void accept(Scanner sc) {
        id = sc.nextInt();
        sc.nextLine();
        name = sc.nextLine();
        basic = sc.nextInt();
        bonus = sc.nextInt();
    }

    int calculateSalary() {
        return basic + bonus;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basic);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " +
                           calculateSalary());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e = new Employee();
        e.accept(sc);
        e.display();
    }
}