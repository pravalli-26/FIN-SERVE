import java.util.*;

public class BankService {

    HashMap<String, Account> accounts = new HashMap<>();
    Queue<ServiceRequest> serviceQueue = new LinkedList<>();
    PriorityQueue<FraudAlert> fraudQueue = new PriorityQueue<>();

    Scanner sc = new Scanner(System.in);

    public void start() {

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
            System.out.println("10. View All Accounts");
            System.out.println("11. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> viewBalance();
                case 5 -> showTransactions();
                case 6 -> undoTransaction();
                case 7 -> addServiceRequest();
                case 8 -> processServiceRequest();
                case 9 -> processFraud();
                case 10 -> AccountViewer.viewAllAccounts(accounts);
                case 11 -> System.exit(0);

                default -> System.out.println("Invalid Choice");
            }
        }
    }

    void createAccount() {

        System.out.print("Enter Account Number: ");
        String acc = sc.next();

        if (accounts.containsKey(acc)) {
            System.out.println("Account already exists!");
        } else {
            accounts.put(acc, new SavingsAccount(acc));
            System.out.println("Account Created Successfully.");
        }
    }

    void deposit() {

        System.out.print("Account No: ");
        String acc = sc.next();

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        Account a = accounts.get(acc);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        a.deposit(amt);

        if (amt > 200000) {
            fraudQueue.add(new FraudAlert(acc, amt));
        }
    }

    void withdraw() {

        System.out.print("Account No: ");
        String acc = sc.next();

        System.out.print("Amount: ");
        double amt = sc.nextDouble();

        Account a = accounts.get(acc);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        a.withdraw(amt);

        if (amt > 100000) {
            fraudQueue.add(new FraudAlert(acc, amt));
        }
    }

    void viewBalance() {

        System.out.print("Account No: ");
        String acc = sc.next();

        Account a = accounts.get(acc);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Balance: " + a.getBalance());
    }

    void showTransactions() {

        System.out.print("Account No: ");
        String acc = sc.next();

        Account a = accounts.get(acc);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        a.showTransactions();
    }

    void undoTransaction() {

        System.out.print("Account No: ");
        String acc = sc.next();

        Account a = accounts.get(acc);

        if (a == null) {
            System.out.println("Account not found!");
            return;
        }

        a.undoTransaction();
    }

    void addServiceRequest() {

        System.out.print("Enter Account Number: ");
        String acc = sc.next();

        if (!accounts.containsKey(acc)) {
            System.out.println("Account not found!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Service Request: ");
        String req = sc.nextLine();

        serviceQueue.add(new ServiceRequest(acc, req));

        System.out.println("Service request added (Status: Pending)");
    }

    void processServiceRequest() {

        if (serviceQueue.isEmpty()) {
            System.out.println("No Service Requests.");
            return;
        }

        System.out.println("\n===== Service Requests =====");

        for (ServiceRequest r : serviceQueue) {
            System.out.println(r);
        }
    }

    void processFraud() {

        if (fraudQueue.isEmpty()) {
            System.out.println("No Fraud Alerts.");
            return;
        }

        System.out.println("\n===== Fraud Alerts =====");

        while (!fraudQueue.isEmpty()) {
            System.out.println(fraudQueue.poll());
        }
    }
}