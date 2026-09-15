// Payment.java
public abstract class Payment {   // TODO 3
    private final int id;
    private String payerName;
    private double amount;

    public Payment(int id, String payerName, double amount) {
        this.id = id;
        this.payerName = payerName;
        this.amount = amount;
    }

    public int getId() { return id; }
    public String getPayerName() { return payerName; }
    public double getAmount() { return amount; }

    // TODO 4
    public abstract void pay();
    public abstract String provider();

    public double serviceFee() {
        return amount * 0.02;
    }

    // TODO 5 — overload
    public double serviceFee(double rate) {
        return amount * rate;
    }

    public void printReceipt() {
        // TODO 6
        System.out.printf("[%d] %-6s %-10s PHP %10.2f%n", id, provider(), payerName, amount);
        pay();
    }

    public void printThankYou() {
        System.out.println("   Thank you for your payment.");
    }
}