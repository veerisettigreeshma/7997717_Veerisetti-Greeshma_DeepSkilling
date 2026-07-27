import java.util.ArrayList;
import java.util.List;

public class StockMarket implements Stock {
    private List<Observer> observers;
    private String stockSymbol;
    private double price;

    public StockMarket() {
        observers = new ArrayList<>();
    }

    @Override
    public void register(Observer o) {
        observers.add(o);
        System.out.println("Subscribed a new observer client.");
    }

    @Override
    public void deregister(Observer o) {
        observers.remove(o);
        System.out.println("Unsubscribed an observer client.");
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(stockSymbol, price);
        }
    }

    public void setStockData(String stockSymbol, double price) {
        this.stockSymbol = stockSymbol;
        this.price = price;
        System.out.println("\n[MARKET UPDATE]: " + stockSymbol + " changed to ₹" + price);
        notifyObservers();
    }
}