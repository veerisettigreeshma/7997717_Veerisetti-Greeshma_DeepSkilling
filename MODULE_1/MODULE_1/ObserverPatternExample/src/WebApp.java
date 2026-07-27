public class WebApp implements Observer {
    @Override
    public void update(String stockSymbol, double price) {
        System.out.println("[Web Dashboard] Live Grid Refreshed -> " + stockSymbol + ": ₹" + price);
    }
}