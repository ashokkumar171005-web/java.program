import java.util.Scanner;

class Student {
    private int roll;
    private String name;
    private int marks;

    Student(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        setMarks(marks);
    }

    int getMarks() {
        return marks;
    }

    void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    String getGrade() {
        if (marks >= 90)
            return "A";
        else if (marks >= 75)
            return "B";
        else if (marks >= 60)
            return "C";
        else
            return "Fail";
    }

    void display() {
        System.out.println("Roll Number: " + roll);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        int marks = sc.nextInt();

        Student s = new Student(roll, name, marks);
        s.display();
    }
}