public class MobileApp implements Observer {
    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("[Mobile UI] Push Notification -> " + stockSymbol + " is now trading at: ₹" + price);
    }
}