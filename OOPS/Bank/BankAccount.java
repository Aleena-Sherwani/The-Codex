package Bank;
import java.util.ArrayList;

class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;
    private ArrayList<Transaction> transactions;

    // Constructor
    public BankAccount(int accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactions = new ArrayList<>();
        transactions.add(new Transaction("Account Opened", initialBalance, balance));
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount, balance));
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdraw", amount, balance));
            System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
        } else {
            System.out.println("Invalid withdraw amount or insufficient balance!");
        }
    }

    // Show account info
    public void showAccountInfo() {
        System.out.println("Account No: " + accountNumber + " | Holder: " + accountHolder + " | Balance: " + balance);
    }

    // Show transaction history
    public void showTransactions() {
        System.out.println("Transaction History for " + accountHolder + ":");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}