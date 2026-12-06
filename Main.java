
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("      STUDENT GRADE TRACKER");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Find Highest Mark");
            System.out.println("5. Find Lowest Mark");
            System.out.println("6. Search Student");
            System.out.println("7. Delete Student");
            System.out.println("8. Exit");

            System.out.print("\nEnter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");

                    while (!sc.hasNextInt()) {
                        System.out.println("ID must be a number!");
                        sc.next();
                        System.out.print("Enter Student ID: ");
                    }

                    int id = sc.nextInt();

                    System.out.print("Enter Student Name: ");
                    String name = sc.next();

                    System.out.print("Enter Mark (0-100): ");

                    while (!sc.hasNextDouble()) {
                        System.out.println("Enter a valid mark!");
                        sc.next();
                        System.out.print("Enter Mark (0-100): ");
                    }

                    double mark = sc.nextDouble();

                    Student student = new Student(id, name, mark);

                    manager.addStudent(student);

                    break;

                case 2:

                    manager.displayStudents();

                    break;

                case 3:

                    System.out.printf("Average Marks: %.2f%n",
                            manager.calculateAverage());

                    break;

                case 4:

                    System.out.println("Highest Mark: "
                            + manager.findHighest());

                    break;

                case 5:

                    System.out.println("Lowest Mark: "
                            + manager.findLowest());

                    break;

                case 6:

                    System.out.print("Enter Student ID to Search: ");

                    int searchId = sc.nextInt();

                    manager.searchStudent(searchId);

                    break;

                case 7:

                    System.out.print("Enter Student ID to Delete: ");

                    int deleteId = sc.nextInt();

                    manager.deleteStudent(deleteId);

                    break;

                case 8:

                    System.out.println("Thank you for using Student Grade Tracker!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");

            }

        } while (choice != 8);

        sc.close();
    }
}
