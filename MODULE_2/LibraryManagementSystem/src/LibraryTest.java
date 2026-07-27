import java.util.Arrays;

public class LibraryTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Library Management Search Functionality ---\n");

        Book[] libraryCatalog = {
            new Book("B01", "Java Complete Reference", "Herbert Schildt"),
            new Book("B02", "Introduction to Algorithms", "Thomas H. Cormen"),
            new Book("B03", "Clean Code", "Robert C. Martin"),
            new Book("B04", "The Pragmatic Programmer", "Andrew Hunt")
        };

        String targetTitle = "Clean Code";

        // --- 1. Testing Linear Search ---
        System.out.println("--- Running Linear Search ---");
        int linearIndex = LibrarySearch.linearSearchByTitle(libraryCatalog, targetTitle);
        if (linearIndex != -1) {
            System.out.println("SUCCESS: Book found at catalogue position index: " + linearIndex);
            System.out.println("Details: " + libraryCatalog[linearIndex]);
        } else {
            System.out.println("Book not found via Linear Search.");
        }

        // --- 2. Testing Binary Search ---
        System.out.println("\n--- Running Binary Search ---");
        // Sort explicitly before binary search runs
        Arrays.sort(libraryCatalog);

        System.out.println("Alphabetically Sorted Catalog for Binary Search matching:");
        for (Book b : libraryCatalog) {
            System.out.println("  " + b);
        }

        int binaryIndex = LibrarySearch.binarySearchByTitle(libraryCatalog, targetTitle);
        if (binaryIndex != -1) {
            System.out.println("\nSUCCESS: Book found via Binary Search at index: " + binaryIndex);
            System.out.println("Details: " + libraryCatalog[binaryIndex]);
        } else {
            System.out.println("\nBook not found via Binary Search.");
        }
    }
}