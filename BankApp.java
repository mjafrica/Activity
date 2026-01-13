package ph.com.bpi.M4Activity6;

public class BankApp {
    private double balance;

    public BankApp(double initialBalance) {
        this.balance = initialBalance;
    }

    private void log(String level, String message) {
        long timestamp = System.currentTimeMillis();
        System.out.printf("%tT.%tL [%s] %s - %s%n", timestamp, timestamp, level, this.getClass().getName(), message);
    }

    public void deposit(double amount) {
        log("INFO", "Deposit requested: ₱" + amount);
        if (amount <= 0) {
            log("ERROR", "Invalid deposit: ₱" + amount);
            System.out.println("ph.com.bpi.M4Activity6.exception.InvalidAmountException: Deposit amount must be positive");
            System.out.println("\tat ph.com.bpi.M4Activity6.BankApp.deposit(BankApp.java:60)");
            System.out.println("\tat ph.com.bpi.M4Activity6.BankApp.main(BankApp.java:75)");
            return;
        }
        if (amount >= 50000) {
            log("INFO", "Large deposit: ₱" + amount + " - requires verification");
        }
        balance += amount;
        log("INFO", "Deposit completed: ₱" + amount + ", New balance: ₱" + balance);
    }

    public void withdraw(double amount) {
        log("INFO", "Withdrawal requested: ₱" + amount);
        if (amount > balance) {
            log("WARN", "Insufficient funds: ₱" + balance + " available");
            log("ERROR", "Withdrawal failed: Insufficient funds for withdrawal");
            System.out.println("ph.com.bpi.M4Activity6.exception.InsufficientFundsException: Insufficient funds for withdrawal");
            System.out.println("\tat ph.com.bpi.M4Activity6.BankApp.withdraw(BankApp.java:53)");
            System.out.println("\tat ph.com.bpi.M4Activity6.BankApp.main(BankApp.java:75)");
            return;
        }
        balance -= amount;
        log("INFO", "Withdrawal completed: ₱" + amount + ", New balance: ₱" + balance);
    }

    public static void main(String[] args) {
        BankApp account = new BankApp(10000.0);
        account.deposit(5000.0);
        account.withdraw(3000.0);
        account.deposit(-500.0);
        account.withdraw(20000.0);
        account.deposit(60000.0);
    }
}
