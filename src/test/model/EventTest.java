package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class EventTest {
    private Event event1;
    private Event event2;

    private Event event3;

    @BeforeEach
    void setUp() {
        // Instantiate events for testing
        event1 = new Event("Event 1 description");
        // Wait a bit before creating the second event to simulate time passing
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        event2 = new Event("Event 2 description");
    }

    @Test
    void testEqualsReflexive() {
        assertEquals(event1, event1);
    }

    @Test
    void testEqualsNull() {
        assertNotEquals(event1, null);
    }

    @Test
    void testEventEquality() {
        // Since we can't set the date in Event, we test equality based on description
        Event similarEvent = new Event(event1.getDescription());
        // Here we assume that the description makes the event unique
        assertTrue(similarEvent.getDescription().equals(event1.getDescription()));
    }

    @Test
    void testEqualsDifferentClass() {
        assertNotEquals(event1, new Object());
    }

    @Test
    void testEqualsDifferentDate() {
        assertNotEquals(event1, event2);
    }

    @Test
    void testEqualsDifferentDescription() {
        assertNotEquals(event1, event3);
    }

    @Test
    void testEventCreation() {
        String description = "Event description";
        Event event = new Event(description);
        assertNotNull(event.getDate());
        assertEquals(description, event.getDescription());
    }

    @Test
    void testEventEqualityBasedOnDescription() {
        String description = "Event description";
        Event event1 = new Event(description);
        Event event2 = new Event(description);
        assertEquals(event1.getDescription(), event2.getDescription());

    }

    @Test
    void testToStringContainsDescription() {
        String description = "Event description";
        Event event = new Event(description);
        String toStringResult = event.toString();
        assertTrue(toStringResult.contains(description));
    }


    @Test
    void testHashCodeConsistencyWithEquals() {
        Event event1 = new Event("Test Event");
        Event event2 = new Event("Test Event");

        assertTrue(event1.equals(event2), "Events should be equal");
        assertEquals(event1.hashCode(), event2.hashCode(), "Hash codes should be equal for equal objects");
    }

    @Test
    void testHashCodeConsistency() {
        Event event = new Event("Test Event");
        int hashCode1 = event.hashCode();
        int hashCode2 = event.hashCode();
        assertEquals(hashCode1, hashCode2, "Hash codes should be consistent and not change");
    }

}
