import java.util.*;

 class AccountSearch {

    // ---------------- LINEAR SEARCH ----------------
    public static void linearSearch(String[] arr, String target) {
        int comparisons = 0;
        int first = -1, last = -1;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;

            if (arr[i].equals(target)) {
                if (first == -1) first = i;
                last = i;
            }
        }

        System.out.println("Linear Search:");
        System.out.println("First occurrence: " + first);
        System.out.println("Last occurrence: " + last);
        System.out.println("Comparisons: " + comparisons);
        System.out.println("Time Complexity: O(n)");
    }

    // ---------------- BINARY SEARCH (FIRST OCCURRENCE) ----------------
    public static int binarySearchFirst(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int result = -1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid].equals(target)) {
                result = mid;
                high = mid - 1; // search left
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Search (First) Comparisons: " + comparisons);
        return result;
    }

    // ---------------- BINARY SEARCH (LAST OCCURRENCE) ----------------
    public static int binarySearchLast(String[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int result = -1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid].equals(target)) {
                result = mid;
                low = mid + 1; // search right
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Search (Last) Comparisons: " + comparisons);
        return result;
    }

    // ---------------- COUNT OCCURRENCES ----------------
    public static void binarySearch(String[] arr, String target) {
        int first = binarySearchFirst(arr, target);
        int last = binarySearchLast(arr, target);

        int count = (first == -1) ? 0 : (last - first + 1);

        System.out.println("Binary Search:");
        System.out.println("First occurrence: " + first);
        System.out.println("Last occurrence: " + last);
        System.out.println("Count: " + count);
        System.out.println("Time Complexity: O(log n)");
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        String[] logs = {"accB", "accA", "accB", "accC"};

        // Linear Search (unsorted)
        linearSearch(logs, "accB");

        // Sort for Binary Search
        Arrays.sort(logs);
        System.out.println("\nSorted Logs: " + Arrays.toString(logs));

        // Binary Search
        binarySearch(logs, "accB");
    }
}
