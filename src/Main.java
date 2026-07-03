
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner= new Scanner(System.in);

        int[] studentID = new int[10];
        String[] fullName = new String[10];
        int[] studentAge = new int [10];
        String[] studentCourse = new String [10];
        double[] studentGrade = new double[10];
        boolean[] enrolledStatus = new boolean[10];

        int count = 0;
        int menuOption = 0; // remove = 0 if error idk

        do{

            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("[1] Add Student");
            System.out.println("[2] View All Students");
            System.out.println("[3] Search Student by ID");
            System.out.println("[4] View Statistics");
            System.out.println("[5] Exit");
            System.out.println("Enter choice: ");

            menuOption = scanner.nextInt();
            scanner.nextLine();

            switch (menuOption){

                case 1:
                    if (count == 10){
                        System.out.println("System is already full.");
                        break;
                    }

                    System.out.println("Enter Student ID: ");
                    studentID[count] = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter Full Name: ");
                    fullName[count] = scanner.nextLine();

                    do {
                        System.out.println("Enter Age: ");
                        studentAge[count] = scanner.nextInt();

                        if (studentAge[count] <= 0){
                            System.out.println("Age must be a positive number.");
                        }
                    } while (studentAge[count] <= 0);

                    scanner.nextLine();

                    System.out.println("Enter Course: ");
                    studentCourse[count] = scanner.nextLine();

                    do {
                        System.out.println("Enter Grade: ");
                        studentGrade[count] = scanner.nextDouble();

                        if  (studentGrade[count] < 0 || studentGrade[count] > 100){
                            System.out.println("Grade must be between 0 and 100.");
                        }
                    } while (studentGrade[count] < 0 || studentGrade[count] > 100);

                    System.out.println("Is Student Enrolled? (true/false): ");
                    enrolledStatus[count] = scanner.nextBoolean();

                    count++;
                    System.out.println(">> Student added successfully!");

                    break;
                case 2:
                    if (count == 0){
                        System.out.println("No students available.");
                        break;
                    } else {

                        System.out.println("\n--- STUDENT RECORDS ---");

                    }

                    break;
                case 3:
                    if (count == 0){
                        System.out.println("No students available.");
                        break;
                    }

                    System.out.println("Enter Student ID to search: ");
                    int searchID = scanner.nextInt();

                    boolean foundID = false;

                    for (int i = 0; i < count; i ++){
                        if (studentID[i] == searchID){
                            System.out.println("\nStudent Found");
                            System.out.println("ID: + studentID[i]");
                            System.out.println("Name: + fullName[i]");
                            System.out.println("Age: + studentAge[i]");
                            System.out.println("Course: + studentCourse[i]");
                            System.out.println("Grade: + studentGrade[i]");
                            System.out.println("Status: + enrolledStatus[i]");

                            foundID = true;
                            break;
                        }
                    }

                    if (!foundID) {
                        System.out.println("Student not found.");
                    }

                    break;
                case 4:
                    if (count == 0){
                        System.out.println("No students available.");
                        break;
                    } else {

                        double total = 0;
                        double highestGrade = studentGrade[0];
                        String topStudent = fullName[0];

                        for (int i = 0; i < count; i++){
                            total += studentGrade[i];

                            if (studentGrade[i] > highestGrade){
                                highestGrade = studentGrade[i];
                                topStudent = fullName[i];
                            }
                        }

                        double average = total / count;

                        System.out.println("\n--- STATISTICS ---");
                        System.out.println("Total Students: " + total);
                        System.out.println("Average Grade: " + average);
                        System.out.println("Top Student: " + topStudent);
                    }

                    break;
                case 5:
                    System.out.println("Exiting program. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }

        } while (menuOption != 5);

        scanner.close();

    }



}

