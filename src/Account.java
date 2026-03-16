import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Account {

    protected String accountNumber;
    protected double balance;
    protected List<Transaction> transactions;
    protected Stack<Transaction> transactionStack;

    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0;
        this.transactions = new ArrayList<>();
        this.transactionStack = new Stack<>();
    }

    public void deposit(double amount) {

        balance += amount;

        Transaction t = new Transaction("Deposit", amount);
        transactions.add(t);
        transactionStack.push(t);

        System.out.println("Deposit successful!");
        System.out.println("Current Balance: " + balance);
    }

    public void withdraw(double amount) {

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= amount;

        Transaction t = new Transaction("Withdraw", amount);
        transactions.add(t);
        transactionStack.push(t);

        System.out.println("Withdrawal successful!");
        System.out.println("Current Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }

    public void showTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("\n===== Transaction History =====");

        for (Transaction t : transactions) {
            System.out.println(t.getDetails());
        }
    }

    public void undoTransaction() {

        if (transactionStack.isEmpty()) {
            System.out.println("No transaction to undo.");
            return;
        }

        Transaction last = transactionStack.pop();

        if (last.getType().equals("Deposit")) {
            balance -= last.getAmount();
        } else {
            balance += last.getAmount();
        }

        transactions.remove(last);

        System.out.println("Last transaction undone.");
        System.out.println("Current Balance: " + balance);
    }
}