import java.io.*;
import java.util.*;

public class StudentManagementSystem {

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        int choice;

        // Check if the file exists
        File studentFile = new File("students.txt");
        if (!studentFile.exists()) {
            studentFile.createNewFile();
        }

        // loop
        while (true) {
            System.out.println("Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. View All Students");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                addStudent(scanner);
            } else if (choice == 2) {
                removeStudent(scanner);
            } else if (choice == 3) {
                viewStudents();
            } else if (choice == 4) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    public static void addStudent(Scanner scanner) {
        try {
            System.out.print("Enter ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Age: ");
            String age = scanner.nextLine();
            System.out.print("Enter Course: ");
            String course = scanner.nextLine();

            PrintWriter writer = new PrintWriter(new FileWriter("students.txt", true));
            writer.println(id + "," + name + "," + age + "," + course);
            writer.close();
            System.out.println("Student added.\n");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void removeStudent(Scanner scanner) {
        System.out.print("Enter ID to remove: ");
        String id = scanner.nextLine();
        List<String> lines = new ArrayList<>();
        boolean found = false;

        try {
            Scanner file = new Scanner(new File("students.txt"));
            while (file.hasNextLine()) {
                String line = file.nextLine();
                if (!line.startsWith(id + ",")) {
                    lines.add(line);
                } else {
                    found = true;
                }
            }
            file.close();

            PrintWriter writer = new PrintWriter("students.txt");
            for (String line : lines) {
                writer.println(line);
            }
            writer.close();

            if (found) {
                System.out.println("Student removed.\n");
            } else {
                System.out.println("Student not found.\n");
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewStudents() {
        System.out.println("List of Students:");
        try {
            Scanner file = new Scanner(new File("students.txt"));
            while (file.hasNextLine()) {
                System.out.println(file.nextLine());
            }
            file.close();
            System.out.println();
        } catch (FileNotFoundException e) {
            System.out.println("No student file found.");
        }
    }
}
