import java.util.*;

class RiskThresholdLookup {

    // ---------------- LINEAR SEARCH (UNSORTED) ----------------
    public static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;

            if (arr[i] == target) {
                System.out.println("Linear Search: Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Linear Search: Not found");
        }

        System.out.println("Comparisons: " + comparisons);
        System.out.println("Time Complexity: O(n)");
    }

    // ---------------- BINARY SEARCH INSERTION POINT ----------------
    public static int insertionPoint(int[] arr, int target) {
        int low = 0, high = arr.length;

        while (low < high) {
            int mid = (low + high) / 2;

            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid;
        }

        return low; // position where element should be inserted
    }

    // ---------------- FLOOR (<= target) ----------------
    public static Integer floor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        Integer floorVal = null;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) {
                floorVal = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floorVal = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Floor comparisons: " + comparisons);
        return floorVal;
    }

    // ---------------- CEILING (>= target) ----------------
    public static Integer ceiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        Integer ceilVal = null;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) {
                ceilVal = arr[mid];
                break;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                ceilVal = arr[mid];
                high = mid - 1;
            }
        }

        System.out.println("Ceiling comparisons: " + comparisons);
        return ceilVal;
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        int[] risks = {10, 25, 50, 100};

        // Linear Search (unsorted scenario)
        linearSearch(risks, 30);

        // Binary Search operations (array must be sorted)
        Arrays.sort(risks);
        System.out.println("\nSorted Risks: " + Arrays.toString(risks));

        int target = 30;

        int insertPos = insertionPoint(risks, target);
        System.out.println("Insertion Point for " + target + ": Index " + insertPos);

        Integer floorVal = floor(risks, target);
        Integer ceilVal = ceiling(risks, target);

        System.out.println("Floor(" + target + "): " + floorVal);
        System.out.println("Ceiling(" + target + "): " + ceilVal);
    }
}