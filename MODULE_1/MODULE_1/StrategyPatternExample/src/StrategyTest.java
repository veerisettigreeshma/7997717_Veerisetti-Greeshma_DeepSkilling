public class StrategyTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Strategy Pattern ---\n");

        PaymentContext cart = new PaymentContext();

        // Scenario A: Customer selects Credit Card at checkout
        System.out.println("--- Customer 1 Checkout ---");
        cart.setPaymentStrategy(new CreditCardPayment("Greeshma V", "1234-5678-9876-5432"));
        cart.executePayment(1500.00);

        // Scenario B: Next customer selects PayPal at checkout
        System.out.println("\n--- Customer 2 Checkout ---");
        cart.setPaymentStrategy(new PayPalPayment("greeshma@example.com"));
        cart.executePayment(2450.50);
    }
}