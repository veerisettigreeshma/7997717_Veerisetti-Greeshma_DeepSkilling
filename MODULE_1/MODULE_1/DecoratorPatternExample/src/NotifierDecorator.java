public abstract class NotifierDecorator implements Notifier {
    protected Notifier wrappedNotifier; // Reference to the target notifier object [cite: 74]

    public NotifierDecorator(Notifier notifier) {
        this.wrappedNotifier = notifier;
    }

    @Override
    public void send(String message) {
        wrappedNotifier.send(message); // Forward execution to the wrapped component
    }
}