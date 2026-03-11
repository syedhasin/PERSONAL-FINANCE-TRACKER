package persistence;

import model.Transaction;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class JsonTest {
    // Helper method to check the details of a transaction
    protected void checkTransaction(Transaction transaction, double expectedAmount, String expectedDate, String expectedDescription) {
        assertEquals(expectedAmount, transaction.getAmount());
        assertEquals(expectedDescription, transaction.getDescription());

        // Parse the date from the transaction and compare
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = sdf.parse(expectedDate);
            assertEquals(date, transaction.getDate());
        } catch (ParseException e) {
            fail("Date parsing failed for " + expectedDate);
        }
    }
}
