import java.util.Arrays;

public class SearchTest {
    public static void main(String[] args) {
        System.out.println("--- Testing E-commerce Search Functionality ---\n");

        // Initializing the product array
        Product[] products = {
            new Product("P101", "Sony Headphones", "Electronics"),
            new Product("P102", "Apple iPhone", "Electronics"),
            new Product("P103", "Leather Wallet", "Accessories"),
            new Product("P104", "Running Shoes", "Footwear"),
            new Product("P105", "Gaming Mouse", "Electronics")
        };

        String searchTarget = "Running Shoes";

        // --- 1. Testing Linear Search ---
        System.out.println("--- Execution: Linear Search ---");
        int linearResultIndex = SearchAlgorithms.linearSearch(products, searchTarget);
        if (linearResultIndex != -1) {
            System.out.println("SUCCESS: Found product via Linear Search at index: " + linearResultIndex);
            System.out.println("Details: " + products[linearResultIndex]);
        } else {
            System.out.println("Product not found via Linear Search.");
        }

        // --- 2. Testing Binary Search ---
        System.out.println("\n--- Execution: Binary Search ---");
        // Crucial step: Binary Search strictly requires a completely sorted array to work properly
        Arrays.sort(products);

        System.out.println("Sorted Array for Binary Search validation:");
        for (Product p : products) {
            System.out.println("  " + p);
        }

        int binaryResultIndex = SearchAlgorithms.binarySearch(products, searchTarget);
        if (binaryResultIndex != -1) {
            System.out.println("\nSUCCESS: Found product via Binary Search at index: " + binaryResultIndex);
            System.out.println("Details: " + products[binaryResultIndex]);
        } else {
            System.out.println("\nProduct not found via Binary Search.");
        }
    }
}