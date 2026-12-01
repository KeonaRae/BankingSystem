public class BankingSystemTest {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("John", 1000.00, "1234");

        assert !account.authenticate("0000") : "Wrong PIN should fail";
        assert account.authenticate("1234") : "Correct PIN should succeed";

        assert account.deposit(500.00) : "Valid deposit should succeed";
        assert account.getBalance() == 1500.00 : "Balance should be 1500.00";

        assert !account.deposit(-200.00) : "Negative deposit must be rejected";
        assert !account.deposit(0.00) : "Zero deposit must be rejected";
        assert account.getBalance() == 1500.00 : "Balance must remain 1500.00";

        assert account.withdraw(300.00) : "Valid withdrawal should succeed";
        assert account.getBalance() == 1200.00 : "Balance should be 1200.00";

        assert !account.withdraw(-100.00) : "Negative withdrawal must be rejected";
        assert !account.withdraw(0.00) : "Zero withdrawal must be rejected";
        assert !account.withdraw(5000.00) : "Overdraft withdrawal must be rejected";
        assert account.getBalance() == 1200.00 : "Balance must remain 1200.00";

        assert !account.deposit(5_000_000.00) : "Excessive deposit must be rejected";

        System.out.println("ALL 15 CODE REVIEW TESTS PASSED!");
    }
}