import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ExpenseTracker extends JFrame {

    private JTextField descriptionField;
    private JTextField amountField;
    private JComboBox<String> categoryBox;
    private JTable expenseTable;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;

    private double total = 0.0;

    public ExpenseTracker() {
        setTitle("Desktop Expense Tracker");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input panel
        JPanel inputPanel = new JPanel(new FlowLayout());

        descriptionField = new JTextField(12);
        amountField = new JTextField(8);

        String[] categories = {
            "Food", "Travel", "Shopping", "Bills", "Others"
        };

        categoryBox = new JComboBox<>(categories);

        JButton addButton = new JButton("Add Expense");

        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionField);

        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);

        inputPanel.add(new JLabel("Category:"));
        inputPanel.add(categoryBox);

        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // Table to display expenses
        String[] columns = {
            "Description", "Category", "Amount"
        };

        tableModel = new DefaultTableModel(columns, 0);
        expenseTable = new JTable(tableModel);

        add(new JScrollPane(expenseTable), BorderLayout.CENTER);

        // Total expenditure label
        totalLabel = new JLabel("Total Expenditure: Rs. 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(totalLabel, BorderLayout.SOUTH);

        // Button event handling
        addButton.addActionListener(e -> addExpense());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addExpense() {
        String description = descriptionField.getText().trim();
        String amountText = amountField.getText().trim();

        if (description.isEmpty() || amountText.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter description and amount."
            );
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Amount must be greater than zero."
                );
                return;
            }

            String category =
                (String) categoryBox.getSelectedItem();

            tableModel.addRow(new Object[]{
                description, category, String.format("%.2f", amount)
            });

            total += amount;

            totalLabel.setText(
                String.format("Total Expenditure: Rs. %.2f", total)
            );

            descriptionField.setText("");
            amountField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid numeric amount."
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpenseTracker());
    }
}