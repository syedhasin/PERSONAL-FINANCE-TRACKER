package persistence;

import model.Account;
import model.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest {

    @TempDir
    Path tempDir; // Temporary directory for test files

    @BeforeEach
    void setup() {
        // This method is run before each test to set up any required objects or state.
    }

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader(tempDir.resolve("noSuchFile.json").toString());
        assertThrows(IOException.class, reader::read);
    }

    @Test
    void testReaderEmptyAccount() {
        String path = tempDir.resolve("testReaderEmptyAccount.json").toString();
        String content = "{\"name\":\"Test Account\",\"balance\":0.0,\"transactions\":[]}";
        writeStringToFile(path, content);

        JsonReader reader = new JsonReader(path);
        try {
            Account account = reader.read();
            assertEquals("Test Account", account.getName());
            assertEquals(0.0, account.getBalance());
            assertTrue(account.getTransactions().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralAccount() {
        String path = tempDir.resolve("testReaderGeneralAccount.json").toString();
        String content = "{\"name\":\"Test Account\",\"balance\":250.0,\"transactions\":["
                + "{\"amount\":100.0,\"date\":\"2024-03-07\",\"description\":\"Deposit\"},"
                + "{\"amount\":-150.0,\"date\":\"2024-03-08\",\"description\":\"Withdrawal\"}"
                + "]}";
        writeStringToFile(path, content);

        JsonReader reader = new JsonReader(path);
        try {
            Account account = reader.read();
            assertEquals("Test Account", account.getName());
            List<Transaction> transactions = account.getTransactions();
            assertEquals(2, transactions.size());
            checkTransaction(transactions.get(0), 100.0, "2024-03-07", "Deposit");
            checkTransaction(transactions.get(1), -150.0, "2024-03-08", "Withdrawal");
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    // Helper method to write a string to a file
    private void writeStringToFile(String path, String content) {
        try {
            Files.writeString(Path.of(path), content);
        } catch (IOException e) {
            fail("Failed to write to temporary test file.");
        }
    }


    @Test
    void testReaderTransactionWithBadDate() {
        String path = tempDir.resolve("testReaderTransactionWithBadDate.json").toString();
        String content = "{\"name\":\"Faulty Account\",\"balance\":100.0,\"transactions\":["
                + "{\"amount\":50.0,\"date\":\"invalid-date\",\"description\":\"Failed Deposit\"}]}";

        writeStringToFile(path, content);

        JsonReader reader = new JsonReader(path);
        try {
            Account account = reader.read();
            assertNotNull(account);
            assertEquals("Faulty Account", account.getName());
            assertEquals(1, account.getTransactions().size());
            Transaction transaction = account.getTransactions().get(0);
            assertEquals(50.0, transaction.getAmount());
            assertNull(transaction.getDate()); // Check that the date is null due to parsing failure
            assertEquals("Failed Deposit", transaction.getDescription());
        } catch (IOException e) {
            fail("IOException should not have been thrown");
        }
    }


    // Helper method to check the details of a transaction
    private void checkTransaction(Transaction transaction, double amount, String dateString, String description) {
        assertEquals(amount, transaction.getAmount());
        assertEquals(description, transaction.getDescription());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            assertEquals(sdf.parse(dateString), transaction.getDate());
        } catch (Exception e) {
            fail("Date parsing failed");
        }
    }
}
