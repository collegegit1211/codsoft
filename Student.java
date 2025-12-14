import java.io.Serializable;

public class Student implements Serializable {

    private String name;
    private int rollNumber;
    private String grade;
    private int age;

    public Student(String name, int rollNumber, String grade, int age) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.age = age;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Roll No: " + rollNumber +
                ", Name: " + name +
                ", Grade: " + grade +
                ", Age: " + age;
    }
}
import java.io.*;
import java.util.*;

public class StudentManagementSystem {

    private List<Student> students;
    private final String FILE_NAME = "students.dat";
    private Scanner sc;

    public StudentManagementSystem() {
        sc = new Scanner(System.in);
        students = loadFromFile();
    }

    // MENU
    public void start() {
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                sc.next();
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> editStudent();
                case 3 -> removeStudent();
                case 4 -> searchStudent();
                case 5 -> displayStudents();
                case 6 -> saveToFile();
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 6);
    }

    // ADD STUDENT
    private void addStudent() {
        System.out.print("Enter roll number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        if (findStudent(roll) != null) {
            System.out.println("Student with this roll number already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter grade: ");
        String grade = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (name.isEmpty() || grade.isEmpty() || age <= 0) {
            System.out.println("Invalid input.");
            return;
        }

        students.add(new Student(name, roll, grade, age));
        System.out.println("Student added successfully!");
    }

    // EDIT STUDENT
    private void editStudent() {
        System.out.print("Enter roll number to edit: ");
        int roll = sc.nextInt();
        sc.nextLine();

        Student s = findStudent(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        s.setName(sc.nextLine());

        System.out.print("Enter new grade: ");
        s.setGrade(sc.nextLine());

        System.out.print("Enter new age: ");
        s.setAge(sc.nextInt());

        System.out.println("Student updated successfully!");
    }

    // REMOVE STUDENT
    private void removeStudent() {
        System.out.print("Enter roll number to remove: ");
        int roll = sc.nextInt();

        Student s = findStudent(roll);
        if (s != null) {
            students.remove(s);
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    // SEARCH STUDENT
    private void searchStudent() {
        System.out.print("Enter roll number to search: ");
        int roll = sc.nextInt();

        Student s = findStudent(roll);
        System.out.println(s != null ? s : "Student not found.");
    }

    // DISPLAY ALL
    private void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        students.forEach(System.out::println);
    }

    // FIND STUDENT
    private Student findStudent(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll)
                return s;
        }
        return null;
    }

    // FILE HANDLING
    private void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(students);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    private List<Student> loadFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (List<Student>) in.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {
        new StudentManagementSystem().start();
    }
}
