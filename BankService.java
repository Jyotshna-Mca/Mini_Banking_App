import java.io.IOException;

public class BankService {

    // Create new account
    public static int createAccount(String name, double initialBalance) throws IOException {
        AccountFileHandler.createAccount(name, initialBalance);
        return AccountFileHandler.generateAccountNumber() - 1;
    }

    // Deposit money
    public static boolean deposit(int accountNumber, double amount) throws IOException {
        if (amount <= 0) return false;
        return AccountFileHandler.updateBalance(accountNumber, amount, true);
    }

    // Withdraw money
    public static boolean withdraw(int accountNumber, double amount) throws IOException {
        if (amount <= 0) return false;
        return AccountFileHandler.updateBalance(accountNumber, amount, false);
    }

    // Check balance
    public static Double checkBalance(int accountNumber) throws IOException {
        return AccountFileHandler.getBalance(accountNumber);
    }
}
