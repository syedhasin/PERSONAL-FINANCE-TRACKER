package model;


import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.List;

// This represents an account with Name and weekly expenditure (in $CAD)

public class Account implements Writable {
    private String name;
    private double balance;
    private List<Transaction> transactions;

    // REQUIRES: Account name not be null
    // EFFECTS: Creates the name of the account with balance 0 with transcction list
    public Account(String name) {
        this.name = name;
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }


    // MODIFIES: this
    // EFFECTS: Adds transaction
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        balance += transaction.getAmount();
        EventLog.getInstance().logEvent(new Event("Transaction added: " + transaction));
    }


    // EFFECTS: This gets the recent transaction on this account
    public List<Transaction> getTransactions() {
        return transactions;
    }

    // EFFECTS: This returns the balance of the statement
    public double getBalance() {
        return balance;
    }


    // EFFECTS: This returns the name of the account HOLDER
    public String getName() {
        return name;
    }

    // EFFECTS: It counts the number of transactions that goes beyond a specified amount.
    public int countLargeTransactions(double thresholdAmount) {
        int count = 0;
        for (Transaction transaction : transactions) {
            if (transaction.getAmount() > thresholdAmount) {
                count++;
            }
        }
        return count;

    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", this.name);
        json.put("balance", this.balance);
        json.put("transactions", transactionsToJson());
        return json;
    }

    private JSONArray transactionsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Transaction t : transactions) {
            jsonArray.put(t.toJson());
        }
        return jsonArray;
    }

    // MODIFIES: this
    // EFFECTS: Clears all transactions from the account and resets the balance
    public void clearTransactions() {
        transactions.clear();
        balance = 0;
        EventLog.getInstance().logEvent(new Event("All transactions cleared"));
    }


}




/*

    public void setName(String name) {s
        this.name = name;
    }

*/

















