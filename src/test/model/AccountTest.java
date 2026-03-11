package model;


import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AccountTest {
    private Account account;

    @BeforeEach
    void setUpAccount() {
        account = new Account("Test Account");
    }

    @Test
    void testCreateAccountAmount() {
        assertEquals("Test Account", account.getName());
        assertEquals(0, account.getBalance());
    }

    @Test
    void testAddDeposit() {
        account.addTransaction(new Transaction(100.0, new Date(), "Deposit"));
        assertEquals(100.0, account.getBalance(), "It should reflect the deposit made");
    }

    @Test
    void testAddWithdrawal() {
        account.addTransaction(new Transaction(-50.0, new Date(), "Withdrawal"));
        assertEquals(-50.0, account.getBalance(), "Balance should reflect the withdrawal.");
    }

    @Test
    void testMultipleTransactions() {
        account.addTransaction(new Transaction(200.0, new Date(), "Deposit"));
        account.addTransaction(new Transaction(-100.0, new Date(), "Withdrawal"));
        assertEquals(100.0, account.getBalance(), "Balance should reflect the sum of transactions.");
    }


    @Test
    void testClearTransactions() {
        account.addTransaction(new Transaction(200.0, new Date(), "Deposit"));
        account.addTransaction(new Transaction(-100.0, new Date(), "Withdrawal"));

        account.clearTransactions();

        assertTrue(account.getTransactions().isEmpty(), "Transactions list should be empty after clearing.");
        assertEquals(0, account.getBalance(), "Balance should be reset to zero after clearing transactions.");


        boolean clearEventLogged = false;
        for (Event event : EventLog.getInstance()) {
            if (event.getDescription().equals("All transactions cleared")) {
                clearEventLogged = true;
                break;
            }
        }
        assertTrue(clearEventLogged, "Clearing transactions should log the correct event.");
    }

    @Test
    void testTransactionOverview() {
        Transaction t1 = new Transaction(100.0, new Date(), "Deposit");
        Transaction t2 = new Transaction(-50.0, new Date(), "Withdrawal");
        account.addTransaction(t1);
        account.addTransaction(t2);
        List<Transaction> transactions = account.getTransactions();
        assertTrue(transactions.contains(t1) && ((List<?>) transactions).contains(t2), "Transaction should be recorded in the timeline.");
    }


    @Test
    void testCountLargeTransactionsNone() {
        account.addTransaction(new Transaction(500.0, new Date(), "Groceries"));
        account.addTransaction(new Transaction(750.0, new Date(), "Utilities"));
        assertEquals(0, account.countLargeTransactions(1000.0));
    }

    @Test
    void testCountLargeTransactionsSome() {
        account.addTransaction(new Transaction(1200.0, new Date(), "Rent"));
        account.addTransaction(new Transaction(500.0, new Date(), "Groceries"));
        assertEquals(1, account.countLargeTransactions(1000.0));
    }

    @Test
    void testCountLargeTransactionsAll() {
        account.addTransaction(new Transaction(1500.0, new Date(), "Rent"));
        account.addTransaction(new Transaction(2000.0, new Date(), "Electronics"));
        assertEquals(2, account.countLargeTransactions(1000.0));
    }

    //think
    @Test
    void testCountLargeTransactionsExactThreshold() {
        account.addTransaction(new Transaction(1000.0, new Date(), "Rent"));
        account.addTransaction(new Transaction(2000.0, new Date(), "Electronics"));
        assertEquals(1, account.countLargeTransactions(1000.0));
    }


    @Test
    void testCountLargeTransactionsOneLess() {
        account.addTransaction(new Transaction(999.0, new Date(), "Rent"));
        assertEquals(0, account.countLargeTransactions(1000.0));
    }


    @Test
    void testCountLargeTransactionsOneMore() {
        account.addTransaction(new Transaction(1001.0, new Date(), "Rent"));
        assertEquals(1, account.countLargeTransactions(1000.0));
    }

    @Test
    void testAccountToJson() {
        Account account = new Account("Test Account");
        account.addTransaction(new Transaction(100.0, new Date(), "Deposit"));
        account.addTransaction(new Transaction(-50.0, new Date(), "Withdrawal"));

        JSONObject json = account.toJson();
        assertEquals("Test Account", json.getString("name"));
        JSONArray transactions = json.getJSONArray("transactions");
        assertEquals(2, transactions.length());

        // Verify the structure of the first transaction
        JSONObject firstTransaction = transactions.getJSONObject(0);
        assertEquals(100.0, firstTransaction.getDouble("amount"));
    }

}



