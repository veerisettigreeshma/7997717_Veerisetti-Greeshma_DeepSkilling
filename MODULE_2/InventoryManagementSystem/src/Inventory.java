import java.util.HashMap;
import java.util.Map;

public class Inventory {
    // HashMap offers O(1) time complexity lookup based on productId
    private Map<String, Product> productMap;

    public Inventory() {
        this.productMap = new HashMap<>();
    }

    // 1. Add a product
    public void addProduct(Product product) {
        if (productMap.containsKey(product.getProductId())) {
            System.out.println("Product with ID " + product.getProductId() + " already exists!");
        } else {
            productMap.put(product.getProductId(), product);
            System.out.println("Added: " + product.getProductName());
        }
    }

    // 2. Update a product's quantity and price
    public void updateProduct(String productId, int newQuantity, double newPrice) {
        Product product = productMap.get(productId);
        if (product != null) {
            product.setQuantity(newQuantity);
            product.setPrice(newPrice);
            System.out.println("Updated ID " + productId + " successfully.");
        } else {
            System.out.println("Product ID " + productId + " not found to update.");
        }
    }

    // 3. Delete a product
    public void deleteProduct(String productId) {
        Product removedProduct = productMap.remove(productId);
        if (removedProduct != null) {
            System.out.println("Deleted: " + removedProduct.getProductName());
        } else {
            System.out.println("Product ID " + productId + " not found to delete.");
        }
    }

    // 4. View all items in the inventory
    public void displayInventory() {
        if (productMap.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        System.out.println("\n--- Current Warehouse Inventory ---");
        for (Product p : productMap.values()) {
            System.out.println(p);
        }
        System.out.println("-----------------------------------\n");
    }
}