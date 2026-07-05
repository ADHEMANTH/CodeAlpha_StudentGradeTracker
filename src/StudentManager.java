import java.util.ArrayList;
import java.util.Iterator;

public class StudentManager {

    private ArrayList<Student> students;

    // Constructor
    public StudentManager() {
        students = FileManager.loadStudents();
    }

    // Add Student
    public void addStudent(Student student) {

        students.add(student);
        FileManager.saveStudents(students);

        System.out.println("Student added successfully!");
    }

    // Check Duplicate ID
    public boolean isStudentIdExists(int id) {

        for (Student student : students) {

            if (student.getStudentId() == id) {
                return true;
            }
        }

        return false;
    }

    // Display All Students
    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }

        System.out.println("\n==================================================================");
        System.out.printf("%-10s %-20s %-15s %-10s%n",
                "ID", "NAME", "MARKS", "GRADE");
        System.out.println("==================================================================");

        for (Student student : students) {

            System.out.printf("%-10d %-20s %-15.2f %-10s%n",
                    student.getStudentId(),
                    student.getStudentName(),
                    student.getMarks(),
                    student.getGrade());
        }

        System.out.println("==================================================================");
    }

    // Search Student
    public void searchStudent(int id) {

        for (Student student : students) {

            if (student.getStudentId() == id) {

                System.out.println("\n========== STUDENT DETAILS ==========");
                System.out.println("Student ID   : " + student.getStudentId());
                System.out.println("Student Name : " + student.getStudentName());
                System.out.printf("Marks        : %.2f%n", student.getMarks());
                System.out.println("Grade        : " + student.getGrade());
                System.out.println("=====================================");

                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Update Student Marks
    public void updateStudentMarks(int id, double newMarks) {

        for (Student student : students) {

            if (student.getStudentId() == id) {

                student.setMarks(newMarks);

                FileManager.saveStudents(students);

                System.out.println("Marks updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete Student
    public void deleteStudent(int id) {

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {

            Student student = iterator.next();

            if (student.getStudentId() == id) {

                iterator.remove();

                FileManager.saveStudents(students);

                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Student Statistics
    public void showStatistics() {

        if (students.isEmpty()) {

            System.out.println("No students found.");
            return;
        }

        double totalMarks = 0;
        double highestMarks = students.get(0).getMarks();
        double lowestMarks = students.get(0).getMarks();

        for (Student student : students) {

            totalMarks += student.getMarks();

            if (student.getMarks() > highestMarks) {
                highestMarks = student.getMarks();
            }

            if (student.getMarks() < lowestMarks) {
                lowestMarks = student.getMarks();
            }
        }

        double average = totalMarks / students.size();

        System.out.println("\n================ STUDENT STATISTICS ================");
        System.out.println("Total Students : " + students.size());
        System.out.printf("Average Marks  : %.2f%n", average);
        System.out.printf("Highest Marks  : %.2f%n", highestMarks);
        System.out.printf("Lowest Marks   : %.2f%n", lowestMarks);
        System.out.println("====================================================");
    }

    // Getter
    public ArrayList<Student> getStudents() {
        return students;
    }
}