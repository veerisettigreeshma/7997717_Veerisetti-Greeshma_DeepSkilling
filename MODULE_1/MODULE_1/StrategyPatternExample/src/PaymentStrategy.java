public interface PaymentStrategy {
    // Definitive method that every concrete algorithm must implement
    void pay(double amount);
}