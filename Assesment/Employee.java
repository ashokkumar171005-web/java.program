import java.util.Scanner;

class Employee {
    private String name, id;
    private double salary;

    Employee(String n, String i, double s) {
        name = n;
        id = i;
        salary = s;
    }

    double getSalary() {
        return salary;
    }

    void display(String role, double total, String allowance) {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Role: " + role);
        System.out.println("Basic Salary: " + salary);
        System.out.println(allowance);
        System.out.println("Total Salary: " + total);
    }
}

class Developer extends Employee {
    double ta, bonus;
    String skill, lang;

    Developer(String n, String i, double s, double t,
              String sk, double b, String l) {
        super(n, i, s);
        ta = t;
        skill = sk;
        bonus = b;
        lang = l;
    }

    void show() {
        display(lang + " Developer", getSalary() + ta + bonus,
                "Technical Allowance: " + ta +
                "\nSkill Level: " + skill +
                "\n" + lang + " Bonus: " + bonus);
    }
}

class Manager extends Employee {
    double allowance;

    Manager(String n, String i, double s, double a) {
        super(n, i, s);
        allowance = a;
    }

    void show() {
        display("Manager", getSalary() + allowance,
                "Management Allowance: " + allowance);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String role = sc.nextLine();
        String name = sc.nextLine();
        String id = sc.nextLine();
        double salary = sc.nextDouble();

        if (role.equalsIgnoreCase("Manager")) {
            double a = sc.nextDouble();
            Manager m = new Manager(name, id, salary, a);
            m.show();
        } else {
            double a = sc.nextDouble();
            sc.nextLine();
            String skill = sc.nextLine();
            double b = sc.nextDouble();

            String lang = role.equalsIgnoreCase("JavaDeveloper")
                    ? "Java" : "Python";

            Developer d = new Developer(name, id, salary, a,
                    skill, b, lang);
            d.show();
        }
        sc.close();
    }
}