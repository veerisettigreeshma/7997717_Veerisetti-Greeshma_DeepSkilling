import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.assertTrue;

// This annotation tells JUnit to look at the @Order numbers on each method
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderedTests {

    @Test
    @Order(1) // This runs FIRST
    public void firstTest() {
        System.out.println("--- Running Step 1: Login ---");
        assertTrue(true);
    }

    @Test
    @Order(2) // This runs SECOND
    public void secondTest() {
        System.out.println("--- Running Step 2: View Profile ---");
        assertTrue(true);
    }

    @Test
    @Order(3) // This runs THIRD
    public void thirdTest() {
        System.out.println("--- Running Step 3: Logout ---");
        assertTrue(true);
    }
}