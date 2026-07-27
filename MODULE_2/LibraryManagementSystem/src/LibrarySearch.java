public class LibrarySearch {

    // 1. Linear Search by Title
    public static int linearSearchByTitle(Book[] books, String targetTitle) {
        for (int i = 0; i < books.length; i++) {
            if (books[i].getTitle().equalsIgnoreCase(targetTitle)) {
                return i; // Found book, return its index
            }
        }
        return -1; // Book not found
    }

    // 2. Binary Search by Title (Requires the books array to be sorted alphabetically)
    public static int binarySearchByTitle(Book[] books, String targetTitle) {
        int left = 0;
        int right = books.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int comparison = books[mid].getTitle().compareToIgnoreCase(targetTitle);

            if (comparison == 0) {
                return mid; // Found book at mid index
            }
            if (comparison < 0) {
                left = mid + 1; // Search the right half
            } else {
                right = mid - 1; // Search the left half
            }
        }
        return -1; // Book not found
    }
}