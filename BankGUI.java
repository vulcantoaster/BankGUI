import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BankGUI extends JFrame {
    private double balance = 0.0;
    private JLabel balanceLabel;
    private JTextField amountField;

    public BankGUI() {
        // 1. Setup the Window (JFrame)
        setTitle("Simple Bank Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 2. Create the JPanel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 3. Create Components
        balanceLabel = new JLabel("Current Balance: $0.00", SwingConstants.CENTER);
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));

        amountField = new JTextField();
        
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton exitButton = new JButton("Exit & Show Final Balance");

        // 4. Add ActionListeners
        depositButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleTransaction(true);
            }
        });

        withdrawButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleTransaction(false);
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Final Balance: $" + String.format("%.2f", balance));
                System.exit(0);
            }
        });

        // 5. Assemble the Panel
        panel.add(balanceLabel);
        panel.add(new JLabel("Enter Amount:"));
        panel.add(amountField);
        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(exitButton);

        // Add panel to frame
        add(panel);
    }

    private void handleTransaction(boolean isDeposit) {
        try {
            double amount = Double.parseDouble(amountField.getText());
            if (isDeposit) {
                balance += amount;
            } else {
                if (amount <= balance) {
                    balance -= amount;
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient funds!");
                }
            }
            updateDisplay();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        }
        amountField.setText(""); // Clear field
    }

    private void updateDisplay() {
        balanceLabel.setText("Current Balance: $" + String.format("%.2f", balance));
    }

    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new BankGUI().setVisible(true);
        });
    }
}