import java.util.Scanner;

public class Main {

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    SavingsAccount account = new SavingsAccount(
        "Kalaivani", "1234567890", 10000
    );

    int choice;

    System.out.println("================================");
    System.out.println("  BANKING MANAGEMENT SYSTEM");
    System.out.println("================================");

    account.showAccountDetails();

    do {

        System.out.println("\n1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Transaction History");
        System.out.println("5. Exit");

        System.out.print("\nEnter your choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter deposit amount: ");
                double deposit = sc.nextDouble();
                account.deposit(deposit);
                break;

            case 2:
                System.out.print("Enter withdrawal amount: ");
                double withdraw = sc.nextDouble();
                account.withdraw(withdraw);
                break;

            case 3:
                account.checkBalance();
                break;

            case 4:
                account.showTransactionHistory();
                break;

            case 5:
                System.out.println("Thank you for using our bank!");
                break;

            default:
                System.out.println("Invalid choice! Try again.");
        }

    } while (choice != 5);

    sc.close();
}

}
