public class SavingsAccount extends BankAccount {

    public SavingsAccount(String name, String accountNumber,
                          double balance) {

        super(name, accountNumber, balance);
    }

    @Override
    public void checkBalance() {

        System.out.println("Savings Account Balance: Rs."
                           + getBalance());
    }
}