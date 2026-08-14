public class Account {
    // Fields are PRIVATE — no one outside can touch them directly.
    private String owner;
    private double balance;

    // Constructor: runs when the account is created.
    public Account(String owner, double openingBalance) {
        this.owner = owner;
        // TODO 1: only accept an opening balance of 0 or more.
        if (openingBalance < 0) {
            this.balance = 0;
        } else {
            this.balance = openingBalance;
        }
    }

    // TODO 2: getter for owner
    public String getOwner() {
        return owner;
    }

    // TODO 3: getter for balance
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        // TODO 4
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
    }

    public void withdraw(double amount) {
        // TODO 5
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        // TODO 6
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ". New balance: " + balance);
    }
}