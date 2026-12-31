
import java.util.Scanner;

class Node {
    int id;
    Node next;

    Node(int id) {
        this.id = id;
        next = null;
    }
}

public class CollegeEvent {
    static Node head = null;
    static Scanner sc = new Scanner(System.in);

    static void insertBegin(int id) {
        Node n = new Node(id);
        n.next = head;
        head = n;
        System.out.println("Student Registered Successfully");
    }

    static void insertEnd(int id) {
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

        System.out.println("Student Registered Successfully");
    }

    static void delete(int id) {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Registration Cancelled Successfully");
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Registration ID Not Found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Registration Cancelled Successfully");
        }
    }

    static void search(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Registration ID " + id + " Found");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Registration ID Not Found");
    }

    static void display() {
        if (head == null) {
            System.out.println("No Registrations Available");
            return;
        }

        System.out.println("Registered Students:");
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
            System.out.println("1. Register at Beginning");
            System.out.println("2. Register at End");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Search Registration");
            System.out.println("5. Display Registrations");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            ch = sc.nextInt();
     
if (ch == 1) {
    System.out.print("Enter Registration ID: ");
    id = sc.nextInt();
    insertBegin(id);
}
else if (ch == 2) {
    System.out.print("Enter Registration ID: ");
    id = sc.nextInt();
    insertEnd(id);
}
else if (ch == 3) {
    System.out.print("Enter Registration ID: ");
    id = sc.nextInt();
    delete(id);
}
else if (ch == 4) {
    System.out.print("Enter Registration ID: ");
    id = sc.nextInt();
    search(id);
}
else if (ch == 5) {
    display();
}
else if (ch == 6) {
    System.out.println("Thank You!");
}
else {
    System.out.println("Invalid Choice");
}

                   } while (ch != 6);
    }
}
