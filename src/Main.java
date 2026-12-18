import java.math.BigDecimal;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Bank bank = new Bank();
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("=== BANK ACCOUNT SYSTEM ===");
        while (running) {
            System.out.println("\\n1. Open account  2. List accounts  3. Deposit  4. Withdraw");
            System.out.println("5. Transfer  6. Print statement  7. Apply savings interest  0. Exit");
            System.out.print("Choose: ");
            String choice = input.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> openAccount();
                    case "2" -> listAccounts();
                    case "3" -> { Account a = askAccount(); a.deposit(askAmount()); System.out.println("Deposit successful. Balance: " + a.getBalance()); }
                    case "4" -> { Account a = askAccount(); a.withdraw(askAmount()); System.out.println("Withdrawal successful. Balance: " + a.getBalance()); }
                    case "5" -> {
                        System.out.print("From account number: "); String from = input.nextLine().trim();
                        System.out.print("To account number: "); String to = input.nextLine().trim();
                        bank.transfer(from, to, askAmount());
                        System.out.println("Transfer successful.");
                    }
                    case "6" -> printStatement(askAccount());
                    case "7" -> {
                        Account a = askAccount();
                        if (a instanceof SavingsAccount savings) { savings.applyInterest(); System.out.println("Interest applied. Balance: " + a.getBalance()); }
                        else System.out.println("Interest is available only for savings accounts.");
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Invalid menu choice.");
                }
            } catch (InsufficientFundsException | IllegalArgumentException ex) {
                System.out.println("Operation refused: " + ex.getMessage());
            }
        }
        System.out.println("Thank you.");
    }

    private static void openAccount() {
        System.out.print("Account number: "); String number = input.nextLine().trim();
        System.out.print("Holder name: "); String name = input.nextLine().trim();
        System.out.print("Type (S = Savings, C = Current): "); String type = input.nextLine().trim().toUpperCase();
        BigDecimal opening = askAmount();
        Account account;
        if (type.equals("S")) account = new SavingsAccount(number, name, opening);
        else if (type.equals("C")) account = new CurrentAccount(number, name, opening);
        else throw new IllegalArgumentException("Choose S or C.");
        bank.openAccount(account);
        System.out.println("Account opened successfully.");
    }
    private static Account askAccount() {
        System.out.print("Account number: ");
        return bank.findAccount(input.nextLine().trim());
    }
    private static BigDecimal askAmount() {
        System.out.print("Amount: ");
        return new BigDecimal(input.nextLine().trim());
    }
    private static void listAccounts() {
        if (bank.getAccounts().isEmpty()) { System.out.println("No accounts yet."); return; }
        for (Map.Entry<String, Account> entry : bank.getAccounts().entrySet()) {
            Account a = entry.getValue();
            System.out.println(a.getAccountNumber() + " | " + a.getHolderName() + " | "
                    + a.getClass().getSimpleName() + " | " + a.getBalance());
        }
    }
    private static void printStatement(Account account) {
        System.out.println("\\nSTATEMENT: " + account.getAccountNumber() + " - " + account.getHolderName());
        System.out.println("Current balance: " + account.getBalance());
        System.out.println("Date/time | Type | Amount | Balance after");
        if (account.getHistory().isEmpty()) System.out.println("No transactions.");
        else account.getHistory().forEach(System.out::println);
    }
}
