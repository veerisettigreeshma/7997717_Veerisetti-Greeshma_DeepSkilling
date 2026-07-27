public class ProxyTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Proxy Pattern ---\n");

        Image image = new ProxyImage("high_res_photo.png");

        // First call: Image has to be loaded from the "server"
        System.out.println("--- First Display Command ---");
        image.display(); 

        // Second call: Image should display instantly via the proxy cache
        System.out.println("\n--- Second Display Command ---");
        image.display(); 
    }
}