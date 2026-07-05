import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {

            System.out.println("\n========== STUDENT GRADE TRACKER ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Show Statistics");
            System.out.println("7. Exit");

            int choice;

            while (true) {
                System.out.print("Enter your choice: ");

                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                    break;
                } else {
                    System.out.println("Invalid choice! Please enter a number between 1 and 7.");
                    scanner.nextLine();
                }
            }

            switch (choice) {

                // ================= ADD STUDENT =================

                case 1:

                    int id;

                    while (true) {

                        System.out.print("Enter Student ID: ");

                        if (!scanner.hasNextInt()) {
                            System.out.println("Invalid ID! Please enter numbers only.");
                            scanner.nextLine();
                            continue;
                        }

                        id = scanner.nextInt();
                        scanner.nextLine();

                        if (id <= 0) {
                            System.out.println("Student ID must be greater than 0.");
                            continue;
                        }

                        if (manager.isStudentIdExists(id)) {
                            System.out.println("Student ID already exists! Enter another ID.");
                            continue;
                        }

                        break;
                    }

                    String name;

                    while (true) {

                        System.out.print("Enter Student Name: ");

                        name = scanner.nextLine().trim();

                        if (name.isEmpty()) {
                            System.out.println("Name cannot be empty.");
                            continue;
                        }

                        if (!name.matches("[a-zA-Z ]+")) {
                            System.out.println("Name should contain only letters and spaces.");
                            continue;
                        }

                        break;
                    }

                    double marks;

                    while (true) {

                        System.out.print("Enter Marks: ");

                        if (!scanner.hasNextDouble()) {
                            System.out.println("Invalid Marks! Please enter numeric values.");
                            scanner.nextLine();
                            continue;
                        }

                        marks = scanner.nextDouble();
                        scanner.nextLine();

                        if (marks < 0 || marks > 100) {
                            System.out.println("Marks should be between 0 and 100.");
                            continue;
                        }

                        break;
                    }

                    manager.addStudent(new Student(id, name, marks));

                    break;

                // ================= VIEW =================

                case 2:

                    manager.displayAllStudents();

                    break;

                // ================= SEARCH =================

                case 3:

                    int searchId;

                    while (true) {

                        System.out.print("Enter Student ID to Search: ");

                        if (scanner.hasNextInt()) {

                            searchId = scanner.nextInt();
                            scanner.nextLine();

                            if (searchId <= 0) {
                                System.out.println("Student ID must be greater than 0.");
                                continue;
                            }

                            break;

                        } else {

                            System.out.println("Invalid ID! Please enter numbers only.");
                            scanner.nextLine();
                        }
                    }

                    manager.searchStudent(searchId);

                    break;

                // ================= UPDATE =================

                case 4:

                    int updateId;

                    while (true) {

                        System.out.print("Enter Student ID: ");

                        if (scanner.hasNextInt()) {

                            updateId = scanner.nextInt();
                            scanner.nextLine();

                            if (updateId <= 0) {
                                System.out.println("Student ID must be greater than 0.");
                                continue;
                            }

                            break;

                        } else {

                            System.out.println("Invalid ID! Please enter numbers only.");
                            scanner.nextLine();
                        }
                    }

                    double newMarks;

                    while (true) {

                        System.out.print("Enter New Marks: ");

                        if (scanner.hasNextDouble()) {

                            newMarks = scanner.nextDouble();
                            scanner.nextLine();

                            if (newMarks < 0 || newMarks > 100) {
                                System.out.println("Marks should be between 0 and 100.");
                                continue;
                            }

                            break;

                        } else {

                            System.out.println("Invalid Marks! Please enter numeric values.");
                            scanner.nextLine();
                        }
                    }

                    manager.updateStudentMarks(updateId, newMarks);

                    break;

                // ================= DELETE =================

                case 5:

                    int deleteId;

                    while (true) {

                        System.out.print("Enter Student ID to Delete: ");

                        if (scanner.hasNextInt()) {

                            deleteId = scanner.nextInt();
                            scanner.nextLine();

                            if (deleteId <= 0) {
                                System.out.println("Student ID must be greater than 0.");
                                continue;
                            }

                            break;

                        } else {

                            System.out.println("Invalid ID! Please enter numbers only.");
                            scanner.nextLine();
                        }
                    }

                    manager.deleteStudent(deleteId);

                    break;

                // ================= STATISTICS =================

                case 6:

                    manager.showStatistics();

                    break;

                // ================= EXIT =================

                case 7:

                    System.out.println("\nThank you for using Student Grade Tracker.");
                    scanner.close();
                    return;

                // ================= INVALID =================

                default:

                    System.out.println("Invalid choice! Please choose between 1 and 7.");
            }
        }
    }
}