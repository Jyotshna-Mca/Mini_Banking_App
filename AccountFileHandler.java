import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class AccountFileHandler {

    private static final String ACCOUNT_FILE = "accounts.txt";
    private static final String TRANSACTION_FILE = "transactions.txt";

    // Ensure files exist
    private static void ensureFiles() throws IOException {
        new File(ACCOUNT_FILE).createNewFile();
        new File(TRANSACTION_FILE).createNewFile();
    }

    // Generate next account number
    public static int generateAccountNumber() throws IOException {
        ensureFiles();
        int lastAccNo = 1000;

        try (Scanner sc = new Scanner(new File(ACCOUNT_FILE))) {
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                lastAccNo = Integer.parseInt(data[0]);
            }
        }
        return lastAccNo + 1;
    }

    // Create new account
    public static void createAccount(String name, double balance) throws IOException {
        ensureFiles();
        int accNo = generateAccountNumber();
        try (FileWriter fw = new FileWriter(ACCOUNT_FILE, true)) {
            fw.write(accNo + "," + name + "," + balance + "\n");
        }
        logTransaction(accNo, "CREATE", balance, balance);
    }

    // Update balance (deposit / withdraw)
    public static boolean updateBalance(int accNo, double amount, boolean deposit) throws IOException {
        ensureFiles();
        boolean success = false;
        StringBuilder sb = new StringBuilder();

        try (Scanner sc = new Scanner(new File(ACCOUNT_FILE))) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                int fileAccNo = Integer.parseInt(data[0]);
                double balance = Double.parseDouble(data[2]);

                if (fileAccNo == accNo) {
                    if (!deposit && balance < amount) return false;
                    balance = deposit ? balance + amount : balance - amount;
                    success = true;
                    logTransaction(accNo, deposit ? "DEPOSIT" : "WITHDRAW", amount, balance);
                }
                sb.append(fileAccNo).append(",")
                  .append(data[1]).append(",")
                  .append(balance).append("\n");
            }
        }

        if (success) {
            try (FileWriter fw = new FileWriter(ACCOUNT_FILE)) {
                fw.write(sb.toString());
            }
        }
        return success;
    }

    // Get balance
    public static Double getBalance(int accNo) throws IOException {
        ensureFiles();
        try (Scanner sc = new Scanner(new File(ACCOUNT_FILE))) {
            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                if (Integer.parseInt(data[0]) == accNo) {
                    return Double.parseDouble(data[2]);
                }
            }
        }
        return null;
    }

    // Log transaction
    private static void logTransaction(int accNo, String type, double amount, double balance)
            throws IOException {

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String time = LocalDateTime.now().format(dtf);

        try (FileWriter fw = new FileWriter(TRANSACTION_FILE, true)) {
            fw.write(time + "," + accNo + "," + type + "," + amount + "," + balance + "\n");
        }
    }
}
