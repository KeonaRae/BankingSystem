public class BankAccount {

    private final String accountName;
    private double balance;
    private final String pin;

    private static final double MAX_TRANSACTION_LIMIT = 1_000_000.00;

    public BankAccount(String accountName, double initialBalance, String pin) {
        this.accountName = accountName;
        this.balance = initialBalance;
        this.pin = pin;
    }

    public boolean authenticate(String inputPin) {
        return pin != null && pin.equals(inputPin);
    }

    public String getAccountName() {
        return accountName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            System.out.println("Error: Deposit amount must be greater than zero.");
            return false;
        }
        if (amount > MAX_TRANSACTION_LIMIT || (balance + amount) > Double.MAX_VALUE / 2) {
            System.out.println("Error: Deposit exceeds maximum transaction limit ($1,000,000.00).");
            return false;
        }
        balance += amount;
        System.out.printf("Deposit successful! New Balance: $%.2f%n", balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            System.out.println("Error: Withdrawal amount must be greater than zero.");
            return false;
        }
        if (amount > MAX_TRANSACTION_LIMIT) {
            System.out.println("Error: Withdrawal exceeds maximum transaction limit ($1,000,000.00).");
            return false;
        }
        if (amount > balance) {
            System.out.println("Error: Insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrawal successful! New Balance: $%.2f%n", balance);
        return true;
    }

    public void displayAccount() {
        System.out.println("Account Name: " + accountName);
        System.out.printf("Balance: $%.2f%n", balance);
    }
}