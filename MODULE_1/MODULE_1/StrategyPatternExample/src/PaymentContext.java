public class PaymentContext {
    private PaymentStrategy paymentStrategy;

    // Allows setting or changing the strategy dynamically at runtime
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }

    public void executePayment(double amount) {
        if (paymentStrategy == null) {
            System.out.println("Please select a payment method first!");
        } else {
            paymentStrategy.pay(amount); // Delegates behavior to the chosen strategy
        }
    }
}