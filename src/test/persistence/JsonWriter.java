package persistence;

import model.Account;
import model.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {

    @TempDir
    Path tempDir;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private Account account;

    @BeforeEach
    void setup() {
        // Initialize an Account with two transactions
        account = new Account("Test Account");
        try {
            account.addTransaction(new Transaction(100.0, DATE_FORMAT.parse("2024-03-07"), "Deposit"));
            account.addTransaction(new Transaction(-50.0, DATE_FORMAT.parse("2024-03-08"), "Withdrawal"));
        } catch (Exception e) {
            fail("Failed to add transactions to the account.");
        }
    }



    @Test
    void testWriterEmptyAccount() {
        try {
            Account emptyAccount = new Account("Empty Account");
            JsonWriter writer = new JsonWriter(tempDir.resolve("testWriterEmptyAccount.json").toString());
            writer.write(emptyAccount);

            JsonReader reader = new JsonReader(tempDir.resolve("testWriterEmptyAccount.json").toString());
            emptyAccount = reader.read();
            assertEquals("Empty Account", emptyAccount.getName());
            assertTrue(emptyAccount.getTransactions().isEmpty());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralAccount() {
        try {
            JsonWriter writer = new JsonWriter(tempDir.resolve("testWriterGeneralAccount.json").toString());
            writer.write(account);

            JsonReader reader = new JsonReader(tempDir.resolve("testWriterGeneralAccount.json").toString());
            account = reader.read();
            assertEquals("Test Account", account.getName());
            List<Transaction> transactions = account.getTransactions();
            assertEquals(2, transactions.size());
            checkTransaction(transactions.get(0), 100.0, "2024-03-07", "Deposit");
            checkTransaction(transactions.get(1), -50.0, "2024-03-08", "Withdrawal");
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
