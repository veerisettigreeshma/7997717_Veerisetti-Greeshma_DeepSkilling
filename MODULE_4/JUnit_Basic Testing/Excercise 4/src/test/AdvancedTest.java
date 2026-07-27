import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

public class AdvancedTest {
    
    private java.util.ArrayList<String> list; // This is our Test Fixture (the data object we are testing)

    // 1. SETUP: This runs automatically BEFORE the test starts
    @Before
    public void setUp() {
        list = new java.util.ArrayList<>(); // Arrange: Initialize an empty list
    }

    // 2. THE TEST: Written using the Arrange-Act-Assert (AAA) pattern
    @Test
    public void testListBehavior() {
        // ARRANGE
        String element = "JUnit";

        // ACT
        list.add(element);

        // ASSERT
        assertEquals(1, list.size());          // Check if list now has 1 item
        assertEquals("JUnit", list.get(0));    // Check if the item is correct
    }

    // 3. TEARDOWN: This runs automatically AFTER the test finishes
    @After
    public void tearDown() {
        list.clear(); // Clean up: Empty out the list to reset everything safely
    }
}