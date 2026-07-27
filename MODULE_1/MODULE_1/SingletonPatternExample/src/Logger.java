public class Logger {

    // 1. Create a private static instance of itself (lazy initialization) 
    private static Logger instance;

    // 2. Make the constructor private so no other class can instantiate it [cite: 9]
    private Logger() {
        System.out.println("Logger initialized successfully.");
    }

    // 3. Provide a public static method to get the single instance of the class [cite: 10]
    public static Logger getInstance() {
        // Create the instance only if it doesn't exist yet [cite: 12]
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // A simple method to simulate logging activity
    public void log(String message) {
        System.out.println("[LOG]: " + message);
    }
}