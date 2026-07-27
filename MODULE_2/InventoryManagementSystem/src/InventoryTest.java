public class InventoryTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Inventory Management System ---\n");

        Inventory warehouse = new Inventory();

        // 1. Testing Add Operation
        Product prod1 = new Product("P001", "Laptop", 15, 55000.00);
        Product prod2 = new Product("P002", "Smartphone", 50, 25000.00);
        Product prod3 = new Product("P003", "Wireless Mouse", 120, 1200.00);

        warehouse.addProduct(prod1);
        warehouse.addProduct(prod2);
        warehouse.addProduct(prod3);

        // Display state
        warehouse.displayInventory();

        // 2. Testing Update Operation
        System.out.println("Updating Laptop inventory metrics...");
        warehouse.updateProduct("P001", 12, 53500.00);
        warehouse.displayInventory();

        // 3. Testing Delete Operation
        System.out.println("Removing Smartphone from inventory stock tracking...");
        warehouse.deleteProduct("P002");
        warehouse.displayInventory();
    }
}