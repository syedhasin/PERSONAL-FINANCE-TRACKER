package model;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

public class TransactionTest {


    private Transaction transaction;
    private double amount;
    private Date date;
    private String description;
    double newAmount = 300;


    @BeforeEach
    void setUp() {
        amount = 200;
        date = new Date();
        description = "Transaction test";
        transaction = new Transaction(amount, date, description);
    }

    @Test
    public void testConstructor() {

        assertEquals(amount, transaction.getAmount());
        assertEquals(date, transaction.getDate());
        assertEquals(description, transaction.getDescription());
    }

    @Test
    public void testSetAmount() {
        transaction.setAmount(amount);
        assertEquals(amount, transaction.getAmount());
    }

    @Test
    public void testSetDate() {
        assertEquals(date, transaction.getDate());
    }

    @Test
    public void testSetDescription() {
        assertEquals(description, transaction.getDescription());
    }

    @Test
    public void testAmount() {
        assertTrue(transaction.getAmount() >= 0);
    }


    @Test
    public void testDescription() {
        assertNotNull(transaction.getDescription());
    }


    @Test
    void testTransactionToJson() {
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Transaction transaction = new Transaction(100.0, date, "Deposit");

        JSONObject json = transaction.toJson();
        assertEquals(100.0, json.getDouble("amount"));
        assertEquals("Deposit", json.getString("description"));
        assertEquals(sdf.format(date), json.getString("date"));
    }


}
