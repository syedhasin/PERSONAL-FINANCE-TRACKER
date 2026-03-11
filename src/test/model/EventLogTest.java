package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class EventLogTest {
    private Event e1;
    private Event e2;
    private Event e3;

    @BeforeEach
    public void loadEvents() {
        // Clear the log before each test
        EventLog.getInstance().clear();

        // Load some events
        e1 = new Event("Transaction added: Deposit $100");
        e2 = new Event("Transaction added: Withdrawal $50");
        e3 = new Event("All transactions cleared");

        EventLog el = EventLog.getInstance();
        el.logEvent(e1);
        el.logEvent(e2);
        el.logEvent(e3);
    }

    @Test
    public void testLogEvent() {
        List<Event> loggedEvents = new ArrayList<>();

        EventLog el = EventLog.getInstance();
        for (Event next : el) {
            loggedEvents.add(next);
        }

        assertTrue(loggedEvents.contains(e1));
        assertTrue(loggedEvents.contains(e2));
        assertTrue(loggedEvents.contains(e3));
    }

    @Test
    public void testClear() {
        EventLog el = EventLog.getInstance();
        el.clear();

        Iterator<Event> itr = el.iterator();
        assertTrue(itr.hasNext());   // Should contain the "Event log cleared." event after clearing
        Event clearEvent = itr.next();
        assertEquals("Event log cleared.", clearEvent.getDescription());
        assertFalse(itr.hasNext());  // There should be no other events after clearing
    }
}
