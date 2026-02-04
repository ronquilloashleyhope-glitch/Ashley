class Student {
    String name;
    int age;
    String course;

    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Student Information");
        System.out.println("-------------------");

        Student s1 = new Student("Ana Cruz", 20, "BSIT");
        s1.displayInfo();
        System.out.println();

        Student s2 = new Student("Mark Santos", 21, "BSCS");
        s2.displayInfo();
    }
}