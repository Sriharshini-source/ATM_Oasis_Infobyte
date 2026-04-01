import java.util.*;
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User demoUser = new User("oasis", "123", 5000.00);

        System.out.println("--- WELCOME TO ATM LOGIN ---");
        System.out.print("User ID: ");
        String id = sc.nextLine();
        System.out.print("User PIN: ");
        String pin = sc.nextLine();

        if (id.equals(demoUser.getUserId()) && pin.equals(demoUser.getUserPin())) {
            System.out.println("Login Successful!");
            new ATM(demoUser).start();
        } else {
            System.out.println("Access Denied: Invalid Credentials.");
        }
        sc.close();
    }
}
class Transaction {
    private String type;
    private double amount;
    private String timestamp;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.timestamp = new Date().toString();
    }

    @Override
    public String toString() {
        return String.format("[%s] %-15s: $%.2f", timestamp, type, amount);
    }
}

// 2. Class: Account - Manages balance and history
class Account {
    private double balance;
    private ArrayList<Transaction> transactionHistory;

    public Account(double initialBalance) {
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
    }

    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add(new Transaction("Deposit", amount));
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add(new Transaction("Withdrawal", amount));
            return true;
        }
        return false;
    }

    public void addTransferRecord(String note, double amount) {
        transactionHistory.add(new Transaction(note, amount));
    }

    public void displayHistory() {
        System.out.println("\n========== TRANSACTION HISTORY ==========");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction t : transactionHistory) System.out.println(t);
        }
        System.out.println("==========================================");
    }
}

// 3. Class: User - Holds credentials
class User {
    private String userId;
    private String userPin;
    private Account account;

    public User(String userId, String userPin, double initialBalance) {
        this.userId = userId;
        this.userPin = userPin;
        this.account = new Account(initialBalance);
    }

    public String getUserId() { return userId; }
    public String getUserPin() { return userPin; }
    public Account getAccount() { return account; }
}

// 4. Class: ATM - Core Logic and Menu
class ATM {
    private User user;
    private Scanner scanner = new Scanner(System.in);

    public ATM(User user) {
        this.user = user;
    }

    public void start() {
        while (true) {
            System.out.println("\n--- ATM MAIN MENU ---");
            System.out.println("1. Transaction History\n2. Withdraw\n3. Deposit\n4. Transfer\n5. Quit");
            System.out.print("Enter choice: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            if (choice == 5) {
                System.out.println("Session terminated. Goodbye!");
                break;
            }

            switch (choice) {
                case 1 -> user.getAccount().displayHistory();
                case 2 -> performWithdraw();
                case 3 -> performDeposit();
                case 4 -> performTransfer();
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void performWithdraw() {
        System.out.print("Enter amount: $");
        double amount = scanner.nextDouble();
        if (user.getAccount().withdraw(amount)) {
            System.out.println("Success! Remaining Balance: $" + user.getAccount().getBalance());
        } else {
            System.out.println("Error: Insufficient funds.");
        }
    }

    private void performDeposit() {
        System.out.print("Enter amount: $");
        double amount = scanner.nextDouble();
        user.getAccount().deposit(amount);
        System.out.println("Deposit complete.");
    }

    private void performTransfer() {
        System.out.print("Recipient ID: ");
        String recipient = scanner.next();
        System.out.print("Amount: $");
        double amount = scanner.nextDouble();
        if (user.getAccount().withdraw(amount)) {
            user.getAccount().addTransferRecord("Transfer to " + recipient, amount);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Transfer failed.");
        }
    }
}

// 5. Main Class: ATMSystem - Entry Point
