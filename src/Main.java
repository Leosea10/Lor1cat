import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Account> accounts = FileImporter.importAccounts("Accounts.txt");
        List<Transaction> transactions = FileImporter.importTransactions("Transactions.txt");
        Map<String, Integer> riskRatings = Auditor.calculateRiskRating(accounts, transactions);

        boolean running = true;
        while (running) {
            System.out.println("\n===== Risk Audit Menu =====");
            System.out.println("1. Show all accounts");
            System.out.println("2. Show all transactions");
            System.out.println("3. Show account risk ratings");
            System.out.println("4. Exit");
            System.out.print("Please enter your choice: ");

            // Requirement7: handle non‑integer input
            if (!scanner.hasNextInt()) {
                System.out.println("[Input Error] Please enter a valid integer menu option.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Accounts List ---");
                    accounts.forEach(System.out::println);
                    break;
                case 2:
                    System.out.println("\n--- Transactions List ---");
                    transactions.forEach(System.out::println);
                    break;
                case 3:
                    System.out.println("\n--- Account Risk Ratings ---");
                    riskRatings.forEach((acc, risk) -> System.out.println(acc + " → Risk rating: " + risk));
                    break;
                case 4:
                    running = false;
                    System.out.println("Program exiting.");
                    break;
                default:
                    System.out.println("[Warning] Menu choice out of range. Please select 1‑4.");
            }
        }
        scanner.close();
    }
}
