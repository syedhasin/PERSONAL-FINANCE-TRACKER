package persistence;

import model.Account;
import model.Transaction;
import org.json.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.Date;
import java.text.SimpleDateFormat;

// Represents a reader that reads an account from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads account from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Account read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseAccount(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (var stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses account from JSON object and returns it
    private Account parseAccount(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Account account = new Account(name);
        addTransactions(account, jsonObject);
        return account;
    }

    // MODIFIES: account
    // EFFECTS: parses transactions from JSON object and adds them to account
    private void addTransactions(Account account, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("transactions");
        for (Object json : jsonArray) {
            JSONObject nextTransaction = (JSONObject) json;
            addTransaction(account, nextTransaction);
        }
    }

    // MODIFIES: account
    // EFFECTS: parses transaction from JSON object and adds it to account
    private void addTransaction(Account account, JSONObject jsonObject) {
        double amount = jsonObject.getDouble("amount");
        String dateString = jsonObject.getString("date");
        String description = jsonObject.getString("description");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = sdf.parse(dateString);
        } catch (ParseException e) {
            // Log the error or handle it according to your application's needs.
            // For simplicity, we'll just print a message and leave the date as null.
            System.out.println("Error parsing date: " + dateString + ". Setting date to null.");
        }

        Transaction transaction = new Transaction(amount, date, description);
        account.addTransaction(transaction);
    }

}