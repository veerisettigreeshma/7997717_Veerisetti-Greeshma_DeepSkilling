public class AdapterTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Adapter Pattern ---\n");

        // 1. Using the XPay Gateway through its Adapter
        XPayGateway xPayInstance = new XPayGateway();
        PaymentProcessor xPayProcessor = new XPayAdapter(xPayInstance);
        
        System.out.println("Client calling XPay via Adapter:");
        xPayProcessor.processPayment(150.00);


        // 2. Using PayByCheck via an anonymous adapter implementation for demo
        PayByCheckGateway checkInstance = new PayByCheckGateway();
        PaymentProcessor checkProcessor = new PaymentProcessor() {
            @Override
            public void processPayment(double amount) {
                checkInstance.submitCheck(amount);
            }
        };

        System.out.println("\nClient calling PayByCheck via Adapter:");
        checkProcessor.processPayment(450.50);
    }
}