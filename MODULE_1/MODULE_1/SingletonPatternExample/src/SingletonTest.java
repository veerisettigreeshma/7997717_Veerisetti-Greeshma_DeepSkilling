public class SingletonTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Singleton Pattern ---");

        // Request the Logger instance for the first time 
        Logger logger1 = Logger.getInstance();
        logger1.log("This is the first log message.");

        // Request the Logger instance a second time 
        Logger logger2 = Logger.getInstance();
        logger2.log("This is the second log message.");

        // Verify that both references point to the exact same object instance 
        System.out.println("\nChecking if both instances are the same...");
        if (logger1 == logger2) {
            System.out.println("SUCCESS: Both logger1 and logger2 point to the SAME instance.");
        } else {
            System.out.println("FAILURE: Different instances were created.");
        }
        
        // Print hashcodes to visually confirm memory locations
        System.out.println("Logger 1 HashCode: " + logger1.hashCode());
        System.out.println("Logger 2 HashCode: " + logger2.hashCode());
    }
}