package persistence;

import model.Account;
import model.Transaction;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;

// Represents a writer that writes JSON representation of account to file
public class JsonWriter {
    private static final int TAB = 4; // For pretty printing
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of account to file
    public void write(Account account) throws IOException {
        JSONObject json = accountToJson(account);
        try (FileWriter file = new FileWriter(destination)) {
            file.write(json.toString(TAB));
        }
    }

    // EFFECTS: converts an Account and its transactions to a JSONObject
    private JSONObject accountToJson(Account account) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", account.getName());
        jsonObject.put("balance", account.getBalance());
        jsonObject.put("transactions", transactionsToJson(account));
        return jsonObject;
    }

    // EFFECTS: converts the transactions of an Account into a JSONArray
    private JSONArray transactionsToJson(Account account) {
        JSONArray jsonArray = new JSONArray();
        for (Transaction t : account.getTransactions()) {
            jsonArray.put(transactionToJson(t));
        }
        return jsonArray;
    }

    // EFFECTS: converts a single Transaction into a JSONObject
    private JSONObject transactionToJson(Transaction transaction) {
        JSONObject json = new JSONObject();
        json.put("amount", transaction.getAmount());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        json.put("date", sdf.format(transaction.getDate()));
        json.put("description", transaction.getDescription());
        return json;
    }

}

