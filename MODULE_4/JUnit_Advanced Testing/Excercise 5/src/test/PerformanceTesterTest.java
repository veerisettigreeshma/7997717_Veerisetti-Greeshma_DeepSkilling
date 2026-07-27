import org.junit.jupiter.api.Test;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTimeout;

public class PerformanceTesterTest {

    @Test
    public void testPerformanceTimeout() {
        PerformanceTester tester = new PerformanceTester();

        // This asserts that the task MUST finish within a maximum limit of 100 milliseconds
        assertTimeout(Duration.ofMillis(100), () -> {
            tester.performTask();
        });
    }
}