package ph.com.bpi.M4Activity8;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankAccount {
    private static final Logger logger = LoggerFactory.getLogger(BankAccount.class);
    private double balance = 10000.0; 

    public void deposit(double amount) throws InvalidAmountException {
        logger.info("Deposit requested: ₱{}", amount);

        if (amount <= 0) {
            logger.error("Invalid deposit amount: ₱{}", amount);
            throw new InvalidAmountException("Deposit amount must be positive");
        }

        if (amount >= 50000) {
            logger.info("Large deposit: ₱{} - requires verification", amount); // INFO instead of WARN
        }

        balance += amount;
        logger.info("Deposit completed: ₱{}, New balance: ₱{}", amount, balance);
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        logger.info("Withdrawal requested: ₱{}", amount);

        if (amount <= 0) {
            logger.error("Invalid withdrawal amount: ₱{}", amount);
            throw new InvalidAmountException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            logger.warn("Insufficient funds: ₱{} available", balance);
            throw new InsufficientFundsException("Insufficient funds for withdrawal");
        }

        balance -= amount;
        logger.info("Withdrawal completed: ₱{}, New balance: ₱{}", amount, balance);
    }

    public double getBalance() {
        logger.debug("Checking balance: ₱{}", balance);
        return balance;
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        try {
            account.deposit(5000);        // Expected: balance becomes ₱15000
            account.withdraw(3000);       // Expected: balance becomes ₱12000
            account.deposit(-500);        // Triggers InvalidAmountException
        } catch (InvalidAmountException | InsufficientFundsException e) {
            logger.error("Deposit failed: {}", e.getMessage()); // Match expected wording
            logger.error("Exception stack:", e);
        }

        try {
            account.withdraw(20000);      // Triggers InsufficientFundsException
        } catch (InvalidAmountException | InsufficientFundsException e) {
            logger.error("Withdrawal failed: {}", e.getMessage()); // Match expected wording
            logger.error("Exception stack:", e);
        }

        try {
            account.deposit(60000);       // Large deposit warning (INFO level)
        } catch (InvalidAmountException e) {
            logger.error("Transaction failed: {}", e.getMessage());
            logger.error("Exception stack:", e);
        }
    }
}
