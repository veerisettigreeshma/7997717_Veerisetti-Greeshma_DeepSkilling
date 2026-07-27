public class DecoratorTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Decorator Pattern ---\n");

        // Scenario A: A user wants baseline Email alerts only
        System.out.println("--- Scenario A: Email Only ---");
        Notifier standardNotifier = new EmailNotifier();
        standardNotifier.send("System Maintenance at 12:00 AM.");

        // Scenario B: A user dynamically adds SMS tracking on top of Email alerts
        System.out.println("\n--- Scenario B: Email + SMS (Decorated) ---");
        Notifier fullyDecoratedNotifier = new SMSNotifierDecorator(new EmailNotifier());
        fullyDecoratedNotifier.send("CRITICAL: Server downtime detected!");
    }
}