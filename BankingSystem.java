import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount("John", 1000.00, "1234");

        System.out.print("Enter 4-digit PIN to access account: ");
        String enteredPin = scanner.nextLine().trim();
        if (!account.authenticate(enteredPin)) {
            System.out.println("Authentication failed. Access denied.");
            scanner.close();
            return;
        }

        int choice = 0;
        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Display Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = scanner.nextInt();

                if (choice == 1) {
                    account.displayAccount();
                } else if (choice == 2) {
                    System.out.print("Enter deposit amount: ");
                    double amount = scanner.nextDouble();
                    account.deposit(amount);
                } else if (choice == 3) {
                    System.out.print("Enter withdrawal amount: ");
                    double amount = scanner.nextDouble();
                    account.withdraw(amount);
                } else if (choice == 4) {
                    System.out.println("Thank you for banking!");
                } else {
                    System.out.println("Invalid choice. Please enter 1 to 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input from scanner buffer
            }
        } while (choice != 4);

        scanner.close();
    }
}