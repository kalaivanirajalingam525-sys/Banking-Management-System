import java.util.ArrayList;

public abstract class BankAccount implements BankOperations {

    private String accountHolder;
    private String accountNumber;
    protected double balance;

    private ArrayList<Transaction> transactions;

    public BankAccount(String accountHolder, String accountNumber,
                       double balance) {

        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

        transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;

            transactions.add(new Transaction("Deposit", amount));

            System.out.println("Amount deposited successfully!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount <= balance) {

            balance -= amount;

            transactions.add(new Transaction("Withdraw", amount));

            System.out.println("Amount withdrawn successfully!");
        }
        else {
            System.out.println("Insufficient balance!");
        }
    }

    public void showAccountDetails() {

        System.out.println("\nAccount Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
    }

    public void showTransactionHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
        }

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }
}