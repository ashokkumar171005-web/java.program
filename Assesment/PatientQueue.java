
import java.util.Scanner;

class Node {
    int id;
    Node next;

    Node(int id) {
        this.id = id;
        next = null;
    }
}

public class HospitalQueue {
    static Node head = null;
    static Scanner sc = new Scanner(System.in);

    static void emergency(int id) {
        Node n = new Node(id);
        n.next = head;
        head = n;
        System.out.println("Emergency Patient Registered Successfully");
    }

    static void normal(int id) {
        Node n = new Node(id);

        if (head == null) {
            head = n;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
        }

        System.out.println("Patient Registered Successfully");
    }

    static void discharge(int id) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Patient Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    static void search(int id) {
        Node temp = head;
        int pos = 1;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + pos);
                return;
            }

            temp = temp.next;
            pos++;
        }

        System.out.println("Patient Not Found");
    }

    static void display() {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        System.out.println("Current Patient Queue:");
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.id + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        int ch, id;

        do {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    emergency(id);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    normal(id);
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    discharge(id);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    search(id);
                    break;

                case 5:
                    display();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        } while (ch != 6);
    }
}
