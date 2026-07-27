public class SMSNotifierDecorator extends NotifierDecorator {
    
    public SMSNotifierDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        super.send(message); // Executes previous message methods first
        sendSMS(message);    // Dynamically adds SMS functionality
    }

    private void sendSMS(String message) {
        System.out.println("Sending SMS text message: " + message);
    }
}