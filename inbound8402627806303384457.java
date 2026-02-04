import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int id;
    double[] grades;
    double average;
    String remark;

    Student(String name, int id, double[] grades) {
        this.name = name;
        this.id = id;
        this.grades = grades;
        computeAverage();
        setRemark();
    }

    void computeAverage() {
        double total = 0;
        for (double g : grades) {
            total += g;
        }
        average = total / grades.length;
    }

    void setRemark() {
        if (average >= 90) remark = "Excellent";
        else if (average >= 80) remark = "Very Good";
        else if (average >= 70) remark = "Good";
        else if (average >= 60) remark = "Needs Improvement";
        else remark = "Fail";
    }
}

public class StudentGradeManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\nSTUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            if (choice == 1) {
                addStudent();
            } else if (choice == 2) {
                viewStudents();
            } else if (choice == 3) {
                System.out.println("Program ended.");
            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter student ID: ");
        int id = input.nextInt();

        double[] grades = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = input.nextDouble();
        }

        students.add(new Student(name, id, grades));
        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        System.out.println("\nID\tName\t\tAverage\tRemark");
        for (Student s : students) {
            System.out.printf("%d\t%-12s\t%.2f\t%s%n",
                    s.id, s.name, s.average, s.remark);
        }
    }
}