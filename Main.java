
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;

    Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

public class Main {

    static ArrayList<Student> students = new ArrayList<>();

    static void addStudent(int id, String name, String department) {
        students.add(new Student(id, name, department));
        System.out.println("Student added successfully!");
    }

    static void showStudents() {
        for (Student s : students) {
            s.display();
            System.out.println("----------");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        addStudent(101, "Hemalatha", "Computer Science");
        addStudent(102, "Priya", "Computer Science");

        System.out.println("\nStudent Management System");

        showStudents();

        sc.close();
    }
}
