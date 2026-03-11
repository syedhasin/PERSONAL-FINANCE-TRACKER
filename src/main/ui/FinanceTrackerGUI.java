package ui;


import javax.swing.*;
import java.awt.*;
import model.Account;
import model.Transaction;
import persistence.JsonReader;
import persistence.JsonWriter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FinanceTrackerGUI extends JFrame {
    private static final String JSON_STORE = "./data/financeTracker.json";

    private Account account;
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    private JComboBox<String> transactionTypeComboBox;
    private DefaultTableModel tableModel;
    private JLabel balanceLabel;
    private JTextField amountField;
    private JTextField descriptionField;
    private JTable transactionsTable;

    public FinanceTrackerGUI() {
        super("Personal Finance Tracker");
        initialize();

        Image appIcon = new ImageIcon(getClass().getResource("/resources/logo.png")).getImage();
        setIconImage(appIcon);
    }

    // MODIFIES: this
    // EFFECT: Initializes the components and sets up the GUI
    private void initialize() {
        jsonReader = new JsonReader(JSON_STORE);
        jsonWriter = new JsonWriter(JSON_STORE);
        account = new Account("Default Account");

        initializeUI();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // MODIFIES: The JFrame's layout and components
    // EFFECTS: Initializes and organizes UI elements
    private void initializeUI() {
        setLayout(new BorderLayout());
        initTransactionPanel();
        initTableAndScrollPane();
        initBalanceDisplay();
        initBottomPanel();

        // Menu Bar Setup
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem viewBalanceItem = new JMenuItem("View Balance");

        // Action Listener for "View Balance"
        viewBalanceItem.addActionListener(e -> {
            double balance = calculateBalance();
            JOptionPane.showMessageDialog(this,
                    "Current total balance: $" + String.format("%.2f", balance),
                    "Balance", JOptionPane.INFORMATION_MESSAGE);
        });

        fileMenu.add(viewBalanceItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    //  MODIFIES: this
    //  EFFECTS: calculates the balance starts with 0 ,0 if no transactions
    private double calculateBalance() {
        double balance = 0;
        for (Transaction t : account.getTransactions()) {
            balance += t.getAmount();
        }
        return balance;
    }

    // MODIFIES: The JFrame's north panel.
    // EFFECTS: Sets up the transaction input area
    private void initTransactionPanel() {
        transactionTypeComboBox = new JComboBox<>(new String[]{"Deposit", "Withdrawal"});
        amountField = new JTextField();
        descriptionField = new JTextField();
        JButton addButton = new JButton("Add Transaction");
        addButton.addActionListener(e -> addTransaction());

        JPanel transactionPanel = new JPanel(new GridLayout(0, 2, 5, 5));
        transactionPanel.add(new JLabel("Transaction Type:"));
        transactionPanel.add(transactionTypeComboBox);
        transactionPanel.add(new JLabel("Amount:"));
        transactionPanel.add(amountField);
        transactionPanel.add(new JLabel("Description:"));
        transactionPanel.add(descriptionField);
        transactionPanel.add(addButton);

        add(transactionPanel, BorderLayout.NORTH);
    }

    // MODIFIES: The JFrame's center panel.
    // EFFECTS: Initializes the transactions table and wraps it in a scroll pane.
    private void initTableAndScrollPane() {
        String[] columnNames = {"Type", "Description", "Amount", "Date"};
        tableModel = new DefaultTableModel(columnNames, 0);
        transactionsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(transactionsTable);

        add(scrollPane, BorderLayout.CENTER);
    }

    // MODIFIES: The JFrame's south panel.
    // EFFECTS: Initializes the balance display label
    private void initBalanceDisplay() {
        balanceLabel = new JLabel("Balance: $0.00");
        updateBalanceDisplay();
        add(balanceLabel, BorderLayout.SOUTH);
    }

    // MODIFIES: The JFrame's bottom panel.
    // EFFECTS: Adds "Save", "Load" and "Clear" buttons
    private void initBottomPanel() {
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> saveAccountData());

        JButton loadButton = new JButton("Load");
        loadButton.addActionListener(e -> loadAccountData());

        JButton clearAllButton = new JButton("Clear All Transactions");
        clearAllButton.addActionListener(e -> clearAllTransactions());

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(saveButton);
        bottomPanel.add(loadButton);
        bottomPanel.add(clearAllButton);

        add(bottomPanel, BorderLayout.PAGE_END);
    }

    // MODIFIES: account, tableModel, JSON file
    // EFFECTS: Loads account data, updates UI, shows a message
    private void loadAccountData() {
        try {
            account = jsonReader.read();
            updateTransactionsDisplay();
            updateBalanceDisplay();
            JOptionPane.showMessageDialog(this, "Account data loaded.", "Load", JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "File not found: " + JSON_STORE, "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading account data.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }


    // MODIFIES: account, tableModel, JSON file
    // EFFECTS: Saves the account data, shows a message
    private void saveAccountData() {
        try {
            jsonWriter.write(account);
            JOptionPane.showMessageDialog(this, "Account data saved.", "Save", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving account data.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    //REQUIRES: Valid input in amountField; transactionTypeComboBox and descriptionField not null.
    //MODIFIES: this account, tableModel
    //EFFECTS: Adds a new transaction, updates the table and balance
    private void addTransaction() {
        try {
            String type = (String) transactionTypeComboBox.getSelectedItem();
            double amount = Double.parseDouble(amountField.getText());
            if ("Withdrawal".equals(type)) {
                amount *= -1;
            }
            String description = descriptionField.getText();
            Date date = new Date();

            Transaction transaction = new Transaction(amount, date, description);
            account.addTransaction(transaction);

            amountField.setText("");
            descriptionField.setText("");

            updateTransactionsDisplay();
            updateBalanceDisplay();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for the amount.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    // MODIFIES: this  tableModel.
    // EFFECTS: Clears and updates the transactions table
    private void updateTransactionsDisplay() {
        DefaultTableModel model = (DefaultTableModel) transactionsTable.getModel();
        model.setRowCount(0);

        for (Transaction t : account.getTransactions()) {
            String type = t.getAmount() >= 0 ? "Deposit" : "Withdrawal";
            Object[] row = new Object[]{
                    new SimpleDateFormat("yyyy-MM-dd").format(t.getDate()),
                    type,
                    String.format("$%.2f", Math.abs(t.getAmount())),
                    t.getDescription()
            };
            model.addRow(row);
        }
    }

    // MODIFIES: balanceLabel.
   //  EFFECTS: Calculates the current balance from the account and updates balanceLabel
    private void updateBalanceDisplay() {
        double balance = 0;
        for (Transaction t : account.getTransactions()) {
            balance += t.getAmount();
        }

        balanceLabel.setText(String.format("Total Balance: $%.2f", balance));
    }


    // REQUIRES: User confirmation via a dialog box.
    // MODIFIFES: account, tableModel, and potentially a JSON file.
    // EFFECTS: Clears all transactions from account, updates the transactions table and
    //         balance display, and optionally saves the updated account data.
   //         Displays a confirmation dialog before proceeding.
    private void clearAllTransactions() {
        int response = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to clear all transactions?",
                "Confirm Clear",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (response == JOptionPane.YES_OPTION) {
            account.clearTransactions();
            updateTransactionsDisplay();
            updateBalanceDisplay();
        }
    }


}