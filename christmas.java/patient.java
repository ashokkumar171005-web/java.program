import java.util.Scanner;
import java.util.ArrayList;

class Patient {
    int id;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Patient> patients = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();

            patients.add(new Patient(id, name, age));
        }

        int search = sc.nextInt();
        int update = sc.nextInt();
        int newAge = sc.nextInt();
        int delete = sc.nextInt();

        boolean found = false;

        for (Patient p : patients) {
            if (p.id == search) {
                System.out.println("Patient Found: " +
                        p.id + " " + p.name + " " + p.age);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Patient Not Found: " + search);
        }

        for (Patient p : patients) {
            if (p.id == update) {
                p.age = newAge;
                System.out.println("Patient Age Updated Successfully");
                break;
            }
        }

        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).id == delete) {
                patients.remove(i);
                System.out.println("Patient Removed Successfully");
                break;
            }
        }

        System.out.println("Final Patient List:");

        for (Patient p : patients) {
            p.display();
        }
    }
}