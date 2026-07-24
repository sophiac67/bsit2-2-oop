import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class EnrollmentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course>  courses  = new ArrayList<>();
        HashMap<String, ArrayList<String>> enrollments =
                new HashMap<>();
        String[] validPrograms = {"BSIT", "BSCS"};

        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("--- REGISTER STUDENT ---");

                    System.out.println("Student ID   : ");
                    String id = sc.nextLine();

                    System.out.println("Student Name   : ");
                    String studentName = sc.nextLine();

                    System.out.print("Program   : ");
                    String studentProgram = sc.nextLine();

                    // TODO: validate program vs validPrograms

                    System.out.println("Year Level   : ");
                    int yearLevel = sc.nextInt();
                    try {
                        yearLevel = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Year level must be a number!");
                    }
                    if ( yearLevel < 1 || yearLevel > 4) {
                        System.out.println("[ERROR] Year level must be from 1 to 4!");
                    }

                    students.add(new Student(id, studentName, studentProgram, yearLevel));
                    System.out.println("[OK] Student registered successfully!");
                    break;
                case 2:
                    System.out.println("--- ADD COURSE OFFERING ---");

                    System.out.println("Course Code   : ");
                    String code = sc.nextLine();

                    System.out.println("Course Title   : ");
                    String title = sc.nextLine();

                    System.out.println("Course Units   : ");
                    int units = sc.nextInt();

                    System.out.println("Course Capacity   : ");
                    int capacity = sc.nextInt();

                    courses.add(new Course(code, title, units, capacity));
                    System.out.println("[OK] Course added!");
                    break;
                case 3:  // TODO: Enroll Student to Course
                    System.out.println("--- ENROLL STUDENT ---");

                    break;
                case 4:  // TODO:
                    System.out.println("--- VIEW ALL STUDENTS ---");

                    break;
                case 5:  // TODO:
                    System.out.println("--- VIEW ALL COURSES ---");
                    break;
                case 6:  // TODO:
                    System.out.println("--- VIEW STUDENT LOAD ---");
                    System.out.println("Student ID   : ");
                    sc.nextLine();

                    System.out.println();
                    System.out.println("--- STUDENT LOAD: " + " ---");
                    break;
                case 0:
                    System.out.println("Thank you for using the Liceo Enrollment System!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    static void printMenu() {
        System.out.println("========================================");
        System.out.println("     LICEO ENROLLMENT SYSTEM (CLI)");
        System.out.println("========================================");
        System.out.println("[1] Register Student");
        System.out.println("[2] Add Course Offering");
        System.out.println("[3] Enroll Student to Course");
        System.out.println("[4] View All Students");
        System.out.println("[5] View All Courses");
        System.out.println("[6] View Student Load (Courses + Total Units)");
        System.out.println("[0] Exit");
        System.out.println("----------------------------------------");
        System.out.print("Enter choice: ");
    }

    static Student findStudent(ArrayList<Student> list,
                               String id) {
        for (Student s : list) {
            if (s.getStudentId().equals(id)) {
                return s;
            }
        }
        return null;
    }
}

