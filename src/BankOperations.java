import java.util.*;

public class BankOperations {

    private Account account;
    private Scanner scanner = new Scanner(System.in);

    private Stack<String> undoStack = new Stack<>();
    private Queue<String> serviceRequests = new LinkedList<>();
    private Queue<String> fraudAlerts = new LinkedList<>();

    public void menu() {

        while (true) {

            System.out.println("\n===== FinServe Banking System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Undo Transaction");
            System.out.println("7. Add Service Request");
            System.out.println("8. Process Service Request");
            System.out.println("9. Process Fraud Alerts");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    deposit();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    viewBalance();
                    break;

                case 5:
                    account.showTransactions();
                    break;

                case 6:
                    undoTransaction();
                    break;

                case 7:
                    addServiceRequest();
                    break;

                case 8:
                    processServiceRequest();
                    break;

                case 9:
                    processFraudAlerts();
                    break;

                case 10:
                    System.out.println("Thank you for using FinServe!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void createAccount() {

        System.out.print("Enter Account Number: ");
        String accNo = scanner.next();

        account = new SavingsAccount(accNo);

        System.out.println("Account created successfully!");
    }

    private void deposit() {

        if (account == null) {
            System.out.println("Create account first.");
            return;
        }

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        account.deposit(amount);
        undoStack.push("DEPOSIT " + amount);
    }

    private void withdraw() {

        if (account == null) {
            System.out.println("Create account first.");
            return;
        }

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        account.withdraw(amount);
        undoStack.push("WITHDRAW " + amount);

        if (amount > 10000) {
            fraudAlerts.add("Large withdrawal: " + amount);
        }
    }

    private void viewBalance() {

        if (account == null) {
            System.out.println("Create account first.");
            return;
        }

        System.out.println("Balance: " + account.getBalance());
    }

    private void undoTransaction() {

        if (undoStack.isEmpty()) {
            System.out.println("No transaction to undo.");
            return;
        }

        String action = undoStack.pop();
        String[] parts = action.split(" ");

        String type = parts[0];
        double amount = Double.parseDouble(parts[1]);

        if (type.equals("DEPOSIT")) {
            account.withdraw(amount);
        } else {
            account.deposit(amount);
        }

        System.out.println("Transaction undone.");
    }

    private void addServiceRequest() {

        scanner.nextLine();
        System.out.print("Enter request: ");
        String req = scanner.nextLine();

        serviceRequests.add(req);

        System.out.println("Request added.");
    }

    private void processServiceRequest() {

        if (serviceRequests.isEmpty()) {
            System.out.println("No service requests.");
            return;
        }

        System.out.println("Processing: " + serviceRequests.poll());
    }

    private void processFraudAlerts() {

        if (fraudAlerts.isEmpty()) {
            System.out.println("No fraud alerts.");
            return;
        }

        while (!fraudAlerts.isEmpty()) {
            System.out.println("Fraud Alert: " + fraudAlerts.poll());
        }
    }
}