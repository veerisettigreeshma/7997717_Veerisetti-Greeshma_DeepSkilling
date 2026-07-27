public class XPayAdapter implements PaymentProcessor {
    private XPayGateway xPayGateway;

    public XPayAdapter(XPayGateway xPayGateway) {
        this.xPayGateway = xPayGateway;
    }

    @Override
    public void processPayment(double amount) {
        // Translating the call to the gateway-specific method
        xPayGateway.makePayment(amount);
    }
}