
import java.util.ArrayList;

public class GradeManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add student with validation
    public boolean addStudent(Student student) {

        if (student.getMark() < 0 || student.getMark() > 100) {
            System.out.println("Invalid mark! Enter 0 to 100.");
            return false;
        }

        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return false;
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
        return true;
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            System.out.println("--------------------");
            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Mark: " + s.getMark());
            System.out.println("Grade: " + s.calculateGrade());
        }
    }

    // Search student
    public void searchStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student Found!");
                System.out.println("Name: " + s.getName());
                System.out.println("Mark: " + s.getMark());
                System.out.println("Grade: " + s.calculateGrade());
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete student
    public void deleteStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Average marks
    public double calculateAverage() {

        if (students.isEmpty()) return 0;

        double total = 0;

        for (Student s : students) {
            total += s.getMark();
        }

        return total / students.size();
    }

    // Highest mark
    public double findHighest() {

        if (students.isEmpty()) return 0;

        double highest = students.get(0).getMark();

        for (Student s : students) {
            if (s.getMark() > highest) {
                highest = s.getMark();
            }
        }

        return highest;
    }

    // Lowest mark
    public double findLowest() {

        if (students.isEmpty()) return 0;

        double lowest = students.get(0).getMark();

        for (Student s : students) {
            if (s.getMark() < lowest) {
                lowest = s.getMark();
            }
        }

        return lowest;
    }
}
