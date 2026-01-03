import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Scanner;

public class MiniBankingApp {

    public static void main(String[] args) {

        // FRAME SETUP
        JFrame frame = new JFrame("Mini Banking System App");
        frame.setSize(500, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // HEADER PANEL WITH LOGO
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        try {
            ImageIcon icon = new ImageIcon("images/bank_logo.png"); // logo path
            Image img = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            JLabel logo = new JLabel(new ImageIcon(img));
            topPanel.add(logo);
        } catch (Exception ex) {
            System.out.println("Logo not found!");
        }

        JLabel title = new JLabel("Mini Banking System");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        topPanel.add(title);

        frame.add(topPanel, BorderLayout.NORTH);

        // BUTTONS
        JButton createBtn = new JButton("Create Account");
        JButton depositBtn = new JButton("Deposit Money");
        JButton withdrawBtn = new JButton("Withdraw Money");
        JButton balanceBtn = new JButton("Check Balance");
        JButton historyBtn = new JButton("Transaction History");

        JPanel panel = new JPanel(new GridLayout(5, 1, 12, 12));
        panel.add(createBtn);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(balanceBtn);
        panel.add(historyBtn);

        frame.add(panel, BorderLayout.CENTER);

        // CREATE ACCOUNT
        createBtn.addActionListener(e -> {
            try {
                String name = JOptionPane.showInputDialog(frame, "Enter account holder name:");
                String balStr = JOptionPane.showInputDialog(frame, "Enter initial balance:");

                if (name == null || balStr == null) return;

                double balance = Double.parseDouble(balStr);
                int accNo = BankService.createAccount(name, balance);

                JOptionPane.showMessageDialog(frame, "Account created successfully!\nAccount Number: " + accNo);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        // DEPOSIT
        depositBtn.addActionListener(e -> {
            try {
                int accNo = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter account number:"));
                double amount = Double.parseDouble(JOptionPane.showInputDialog(frame, "Enter deposit amount:"));

                boolean success = BankService.deposit(accNo, amount);
                JOptionPane.showMessageDialog(frame, success ? "Deposit successful!" : "Deposit failed!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        // WITHDRAW
        withdrawBtn.addActionListener(e -> {
            try {
                int accNo = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter account number:"));
                double amount = Double.parseDouble(JOptionPane.showInputDialog(frame, "Enter withdraw amount:"));

                boolean success = BankService.withdraw(accNo, amount);
                JOptionPane.showMessageDialog(frame, success ? "Withdrawal successful!" : "Insufficient balance / account not found!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        // CHECK BALANCE
        balanceBtn.addActionListener(e -> {
            try {
                int accNo = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter account number:"));

                Double balance = BankService.checkBalance(accNo);
                JOptionPane.showMessageDialog(frame, balance != null ? "Current Balance: ₹" + balance : "Account not found!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        // TRANSACTION HISTORY
        historyBtn.addActionListener(e -> {
            try {
                int accNo = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter account number:"));

                StringBuilder history = new StringBuilder();
                Scanner sc = new Scanner(new File("transactions.txt"));
                while (sc.hasNextLine()) {
                    String line = sc.nextLine();
                    if (line.contains("," + accNo + ",")) {
                        history.append(line).append("\n");
                    }
                }
                sc.close();

                if (history.length() == 0)
                    JOptionPane.showMessageDialog(frame, "No transactions found for account " + accNo);
                else
                    JOptionPane.showMessageDialog(frame, history.toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid input!");
            }
        });

        frame.setVisible(true);
    }
}
