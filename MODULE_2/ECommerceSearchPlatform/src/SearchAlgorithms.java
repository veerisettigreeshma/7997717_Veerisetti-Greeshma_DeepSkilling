public class SearchAlgorithms {

    // 1. Linear Search Algorithm
    public static int linearSearch(Product[] products, String targetName) {
        for (int i = 0; i < products.length; i++) {
            if (products[i].getProductName().equalsIgnoreCase(targetName)) {
                return i; // Target product found, return its index
            }
        }
        return -1; // Target product not found
    }

    // 2. Binary Search Algorithm (Assumes the input array is already sorted)
    public static int binarySearch(Product[] products, String targetName) {
        int left = 0;
        int right = products.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int comparison = products[mid].getProductName().compareToIgnoreCase(targetName);

            if (comparison == 0) {
                return mid; // Target product found at the middle index
            }
            if (comparison < 0) {
                left = mid + 1; // Discard the left half of the search range
            } else {
                right = mid - 1; // Discard the right half of the search range
            }
        }
        return -1; // Target product not found
    }
}