import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite // Marks this class as a test suite master container
@SelectClasses({ FirstTest.class, SecondTest.class }) // Tells JUnit which specific classes to group up
public class AllTests {
    // This class stays completely empty! It only uses annotations to run the selected classes.
}