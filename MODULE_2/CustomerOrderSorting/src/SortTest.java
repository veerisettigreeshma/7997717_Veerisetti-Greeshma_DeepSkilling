import java.util.Arrays;

public class SortTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Customer Orders Sorting Platform ---\n");

        // Set up test orders data
        Order[] ordersForBubble = {
            new Order("O001", "Rahul", 3500.50),
            new Order("O002", "Anjali", 1200.00),
            new Order("O003", "Amit", 8900.99),
            new Order("O004", "Sneha", 450.00)
        };

        // Clone array to have a fresh copy for Quick Sort testing
        Order[] ordersForQuick = ordersForBubble.clone();

        // --- 1. Testing Bubble Sort ---
        System.out.println("--- Executing Bubble Sort ---");
        SortAlgorithms.bubbleSort(ordersForBubble);
        for (Order o : ordersForBubble) {
            System.out.println(o);
        }

        // --- 2. Testing Quick Sort ---
        System.out.println("\n--- Executing Quick Sort ---");
        SortAlgorithms.quickSort(ordersForQuick, 0, ordersForQuick.length - 1);
        for (Order o : ordersForQuick) {
            System.out.println(o);
        }
    }
}