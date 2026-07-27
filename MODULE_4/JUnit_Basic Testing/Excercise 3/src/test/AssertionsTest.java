import org.junit.Test;
import static org.junit.Assert.*;

public class AssertionsTest {
    
    @Test
    public void testAssertions() {
        // 1. Assert Equals: Verifies if 2 + 3 equals 5
        assertEquals(5, 2 + 3);

        // 2. Assert True: Verifies if the condition is true (5 is greater than 3)
        assertTrue(5 > 3);

        // 3. Assert False: Verifies if the condition is false (5 is NOT less than 3)
        assertFalse(5 < 3);

        // 4. Assert Null: Verifies if an object is completely null/empty
        assertNull(null);

        // 5. Assert Not Null: Verifies if a new object actually exists
        assertNotNull(new Object());
    }
}