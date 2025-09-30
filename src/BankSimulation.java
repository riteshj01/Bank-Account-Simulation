import java.util.ArrayList;
import java.util.List;

class Account {
    private String accountHolder;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial balance: $" + initialBalance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: $" + amount + ", New balance: $" + balance);
        System.out.println("Deposited $" + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal failed.");
            return;
        }
        balance -= amount;
        transactionHistory.add("Withdrew: $" + amount + ", New balance: $" + balance);
        System.out.println("Withdrew $" + amount);
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactionHistory() {
        System.out.println("Transaction History for " + accountHolder + ":");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {
        Account myAccount = new Account("John Doe", 1000.0);

        myAccount.deposit(500);
        myAccount.withdraw(200);
        myAccount.withdraw(1500); // Should fail due to insufficient funds
        myAccount.deposit(-50);   // Should fail due to invalid amount

        System.out.println("Current balance: $" + myAccount.getBalance());

        myAccount.printTransactionHistory();
    }
}