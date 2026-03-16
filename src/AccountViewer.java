import java.util.HashMap;

public class AccountViewer {

    public static void viewAllAccounts(HashMap<String, Account> accounts) {

        if (accounts.isEmpty()) {
            System.out.println("No accounts registered.");
            return;
        }

        System.out.println("\n===== Registered Accounts =====");

        for (Account acc : accounts.values()) {
            System.out.println("Account Number: " + acc.accountNumber +
                    " | Balance: " + acc.getBalance());
        }
    }
}