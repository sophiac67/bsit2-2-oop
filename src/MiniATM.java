/*
 * ============================================================================
 * LAB ACTIVITY 5 — Exception Handling & Debugging
 * Program : Mini ATM (Command-Line Interface)
 * Course  : Object-Oriented Programming (Java)
 * ----------------------------------------------------------------------------
 * COMPLETED VERSION — all TODOs from the starter scaffold have been filled in.
 *
 * How to compile and run (from this folder, in the terminal):
 *   javac MiniATM.java
 *   java MiniATM
 * ============================================================================
 */
import java.util.Scanner;

public class MiniATM {

    // The account balance shared by the whole program.
    static double balance = 1000.00;

    // One Scanner for reading everything the user types.
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("           WELCOME TO THE MINI ATM");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = input.nextLine().trim();

            switch (choice) {
                case "1":
                    deposit();
                    break;
                case "2":
                    withdraw();
                    break;
                case "3":
                    checkBalance();
                    break;
                case "4":
                    running = false;
                    System.out.println("\nThank you for using the Mini ATM. Goodbye!");
                    break;
                default:
                    // A friendly message beats a crash. (Task 5 — menu is already safe.)
                    System.out.println("\n[!] Please choose a number from 1 to 4.\n");
            }
        }
    }

    static void printMenu() {
        System.out.println("Current options:");
        System.out.println("  [1] Deposit");
        System.out.println("  [2] Withdraw");
        System.out.println("  [3] Check balance");
        System.out.println("  [4] Exit");
        System.out.print("Enter your choice: ");
    }

    // -------------------------------------------------------------------------
    // DEPOSIT
    // -------------------------------------------------------------------------
    static void deposit() {
        System.out.print("Enter amount to deposit: ");
        String line = input.nextLine().trim();

        // Task 2: guard the parsing. Task 3: guard the business rule.
        // Task 4: finally always runs, regardless of success/failure.
        try {
            double amount = Double.parseDouble(line);

            if (amount <= 0) {
                throw new InvalidAmountException("Deposit amount must be positive.");
            }

            balance += amount;
            System.out.printf("Deposited PHP %.2f. New balance: PHP %.2f%n%n", amount, balance);

        } catch (NumberFormatException e) {
            System.out.println("[!] Please enter a valid number.");
        } catch (InvalidAmountException e) {
            System.out.println("[!] " + e.getMessage());
        } finally {
            System.out.println("-- transaction finished --");
        }
    }

    // -------------------------------------------------------------------------
    // WITHDRAW
    // -------------------------------------------------------------------------
    static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        String line = input.nextLine().trim();

        try {
            double amount = Double.parseDouble(line);

            if (amount <= 0) {
                throw new InvalidAmountException("Withdrawal amount must be positive.");
            }

            if (amount > balance) {
                double shortfall = amount - balance;
                throw new InsufficientFundsException(
                        String.format("Insufficient funds. You are short by PHP %.2f.", shortfall),
                        shortfall
                );
            }

            balance -= amount;
            System.out.printf("Withdrew PHP %.2f. New balance: PHP %.2f%n%n", amount, balance);

        } catch (NumberFormatException e) {
            System.out.println("[!] Please enter a valid number.");
        } catch (InvalidAmountException | InsufficientFundsException e) {
            // Task 4: multi-catch — both are handled the same way here.
            System.out.println("[!] " + e.getMessage());
        } finally {
            System.out.println("-- transaction finished --");
        }
    }

    // -------------------------------------------------------------------------
    // CHECK BALANCE
    // -------------------------------------------------------------------------
    static void checkBalance() {
        System.out.printf("%nYour current balance is: PHP %.2f%n%n", balance);
    }
}

/*
 * ============================================================================
 * CUSTOM EXCEPTIONS
 * These live in the SAME file for simplicity. They are not `public`, so the
 * file name only has to match the public class (MiniATM).
 * ============================================================================
 */

// Task 3: thrown when a withdrawal exceeds the current balance.
// Carries the shortfall amount so callers can report exactly how much
// more the user needs (the "add context" best practice from the tip).
class InsufficientFundsException extends Exception {
    private final double shortfall;

    public InsufficientFundsException(String message, double shortfall) {
        super(message);
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }
}

// Task 3: thrown when a deposit or withdrawal amount is zero or negative.
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}