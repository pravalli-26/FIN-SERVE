public class FraudAlert implements Comparable<FraudAlert> {

    String accountNumber;
    double amount;

    public FraudAlert(String accountNumber, double amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    public int compareTo(FraudAlert other) {
        return Double.compare(other.amount, this.amount);
    }

    public String toString() {
        return "⚠ Fraud Alert → Account: " + accountNumber +
                " Amount: " + amount;
    }
}