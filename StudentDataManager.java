import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentDataManager {
    private static List<Studentcls> students = new ArrayList<>();  // Fixed name: students
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nStudent Data Manager");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");  // Fixed: print() + prompt

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    // FIXED: Methods INSIDE class with correct code
    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Dept: ");
        String dept = scanner.nextLine();
        System.out.print("Enter Mark: ");  // Fixed prompt
        int mark = scanner.nextInt();      // FIXED: declare mark variable

        Studentcls student = new Studentcls(id, name, dept, mark);  // FIXED: use mark
        students.add(student);             // FIXED: correct variable & list name
        System.out.println("Student added successfully!");  // Fixed spelling
    }

    private static void displayAll() {
        if (students.isEmpty()) {  // FIXED: students list
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Studentcls s : students) {  // FIXED: students list
            s.display();
        }
    }
}
