import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExceptionThrowerTest {

    @Test
    public void testExpectedException() {
        ExceptionThrower thrower = new ExceptionThrower();

        // This checks if calling the method with -5 throws an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            thrower.throwException(-5);
        });
    }
}