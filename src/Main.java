import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentDatabase studentDatabase = new StudentDatabase();
        boolean running = true;

        while (running) {

            System.out.println("\n=== Mini Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. View Student");
            System.out.println("4. View All Students");
            System.out.println("5. Count Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1: {
                    System.out.println("Enter the name of the Student:");
                    String name = scanner.nextLine();

                    System.out.println("Enter the age of the Student:");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter the classYear of the Student:");
                    int classYear = scanner.nextInt();
                    scanner.nextLine();

                    Student newStudent = new Student(age, name, classYear);
                    studentDatabase.addStudent(newStudent);

                    System.out.println("Student added successfully!");
                    break;
                }

                case 2: {
                    System.out.println("Enter the name of the Student to remove:");
                    String name = scanner.nextLine();

                    if (studentDatabase.removeStudent(name)) {
                        System.out.println("Student removed successfully.");
                    } else {
                        System.out.println("Student NOT found.");
                    }
                    break;
                }

                case 3: {
                    System.out.println("Enter the name of the Student to view:");
                    String name = scanner.nextLine();

                    Student student = studentDatabase.getStudentByName(name);
                    if (student != null) {
                        System.out.println(student.StudentInfo());
                    } else {
                        System.out.println("Student NOT found.");
                    }
                    break;
                }

                case 4: {
                    System.out.println("=== All Students ===");
                    for (Student student : studentDatabase.getAllStudents()) {
                        System.out.println(student.StudentInfo());
                    }
                    break;
                }

                case 5: {
                    System.out.println("Total Students: " + studentDatabase.CountStudents());
                    break;
                }

                case 6: {
                    System.out.println("Exiting program...");
                    running = false;
                    break;
                }

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        System.out.println("Program closed.");
    }
}
