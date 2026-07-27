import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EvenCheckerTest {

    // This annotation tells JUnit to run this test multiple times with different values
    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, 8, 10}) // These are the numbers we are testing
    public void testIsEven(int number) {
        EvenChecker checker = new EvenChecker();
        
        // Assert that every number in our list above is truly even
        assertTrue(checker.isEven(number));
    }
}