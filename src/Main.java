import java.util.*;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> roster = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (true) {
            System.out.println("\n===== Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. View all students");
            System.out.println("3. Class average");
            System.out.println("4. Exit");
            System.out.print("Choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                sc.next();
                System.out.print("Choice: ");
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.next();

                    System.out.print("Enter grade (0-100): ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Invalid input. Please enter a numeric grade.");
                        sc.next();
                        System.out.print("Enter grade (0-100): ");
                    }
                    double grade = sc.nextDouble();

                    roster.add(new Student(name, grade));
                    System.out.println("Added " + name + "!");
                    break;

                case 2:
                    if (roster.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        for (Student s : roster) {
                            System.out.println(s.name + " - " + s.grade +
                                    " (" + GradeTracker.letterFor(s.grade) + ")");
                        }
                    }
                    break;

                case 3:
                    if (roster.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        double total = 0;

                        for (Student s : roster) {
                            total += s.grade;
                        }

                        double average = total / roster.size();
                        System.out.printf("Class Average: %.2f (%s)%n", average,
                                GradeTracker.letterFor(average));
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
