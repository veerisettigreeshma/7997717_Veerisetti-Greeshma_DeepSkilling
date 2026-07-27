public class ObserverTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Observer Pattern ---\n");

        StockMarket market = new StockMarket();

        Observer mobileClient = new MobileApp();
        Observer webClient = new WebApp();

        market.register(mobileClient);
        market.register(webClient);

        market.setStockData("GOOGL", 175.50);
        market.setStockData("APPLE", 182.25);

        System.out.println();
        market.deregister(webClient);
        
        market.setStockData("AMZN", 130.10);
    }
}