import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    @Test
    public void testMyCalculator() {
        // We create a copy of our Calculator to test it
        Calculator calc = new Calculator();

        // This checks if 2 + 3 correctly equals 5
        assertEquals(5, calc.add(2, 3));
    }
}