import java.util.*;

abstract class Student {
    String name, department;
    int rollNo;

    Student(String name, int rollNo, String department) {
        this.name = name;
        this.rollNo = rollNo;
        this.department = department;
    }

    abstract double calculateGrade();

    void showDetails() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Grade: " + calculateGrade() + ", Department: " + department);
    }
}

class Undergraduate extends Student {
    Undergraduate(String name, int rollNo, String department) { super(name, rollNo, department); }
    double calculateGrade() { return 60; }
}

class Postgraduate extends Student {
    Postgraduate(String name, int rollNo, String department) { super(name, rollNo, department); }
    double calculateGrade() { return 65; }
}

public class StudentTrack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Enter type (UG/PG): ");
            String type = sc.nextLine().trim();
            System.out.println("Enter name: ");
            String name = sc.nextLine();
            System.out.println("Enter roll number: ");
            int rollNo = Integer.parseInt(sc.nextLine());
            System.out.println("Enter department: ");
            String dept = sc.nextLine();

            if (type.equalsIgnoreCase("UG")) students.add(new Undergraduate(name, rollNo, dept));
            else if (type.equalsIgnoreCase("PG")) students.add(new Postgraduate(name, rollNo, dept));
            else System.out.println("Invalid type! Skipping student...");
        }

        System.out.println("\n--- Student Details ---");
        for (Student s : students) s.showDetails();

        sc.close();
    }
}
