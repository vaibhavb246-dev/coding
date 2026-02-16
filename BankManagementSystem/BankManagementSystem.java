package BankManagementSystem;


import java.util.HashMap;
import java.util.Scanner;

// Bank Account class
class BankAccount {
    private int accountNumber;
    private String name;
    private String password;
    private double balance;
    private double loanAmount;

    public BankAccount(int accountNumber, String name, String password, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.password = password;
        this.balance = balance;
        this.loanAmount = 0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean checkPassword(String inputPassword) {
        return password.equals(inputPassword);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit successful.");
        System.out.println("Current Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Balance is insufficient.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
            System.out.println("Current Balance: " + balance);
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void takeLoan(double amount) {
        loanAmount += amount;
        balance += amount;
        System.out.println("Loan approved.");
        System.out.println("Loan Amount: " + loanAmount);
        System.out.println("Current Balance: " + balance);
    }
}

// Main class
public class BankManagementSystem {

    static HashMap<Integer, BankAccount> accounts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Thank you for using the system.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Create account
    public static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount account = new BankAccount(accNo, name, password, balance);
        accounts.put(accNo, account);

        System.out.println("Account created successfully.");
    }

    // Login
    public static void login() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        BankAccount account = accounts.get(accNo);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (!account.checkPassword(password)) {
            System.out.println("Incorrect password.");
            return;
        }

        // After successful login
        accountMenu(account);
    }

    // Account menu
    public static void accountMenu(BankAccount account) {
        while (true) {
            System.out.println("\n===== ACCOUNT MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Take Loan");
            System.out.println("5. Logout");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double wd = sc.nextDouble();
                    account.withdraw(wd);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    System.out.print("Enter loan amount: ");
                    double loan = sc.nextDouble();
                    account.takeLoan(loan);
                    break;

                case 5:
                    System.out.println("Logged out successfully.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

