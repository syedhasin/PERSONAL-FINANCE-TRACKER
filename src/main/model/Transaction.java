package model;


import org.json.JSONObject;
import persistence.Writable;

import java.text.SimpleDateFormat;
import java.util.Date;

// This Represents a financial transaction with an amount, date, and description

public class Transaction implements Writable {
    private double amount;
    private Date date;
    private String description;


    // EFFECTS: Constructs a transaction with the given amount, date, and description.
    public Transaction(double amount, Date date, String description) {
        this.amount = amount;
        this.date = date;
        this.description = description;
    }


    // EFFECTS : Returns the amount of the transaction
    public double getAmount() {
        return amount;
    }


    // EFFECTS: Gets the date of the transaction and returns the date
    public Date getDate() {
        return date;
    }


    // EFFECTS: Returns the description of the transaction
    public String getDescription() {
        return description;
    }

    // MODIFIES : this
    // EFFECTS: sets the amount
    public void setAmount(double amount) {
        this.amount = amount;
    }



/*
    // MODIFIES : this
    // EFFECTS: sets the date
    public void setDate(Date date) {
        this.date = date;
    }


    // MODIFIES : this
    // EFFECTS: sets the description
    public void setDescription(String description) {
        this.description = description;
    }



*/

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("amount", this.amount);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        json.put("date", sdf.format(this.date));
        json.put("description", this.description);
        return json;
    }


}