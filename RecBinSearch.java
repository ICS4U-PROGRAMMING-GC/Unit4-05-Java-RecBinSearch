import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Recursive binary search program.
 *
 * @author Carel Gumuyire
 * @version 1.0
 * @since 2026-12-03
 */
public final class RecBinarySearch {

    // private constructor to prevent instantiation
    private RecBinarySearch() {
    }

    /**
     * Searches for a number in a sorted array using recursion.
     *
     * @param arrayOfNum the sorted array to search
     * @param searchNum the target number
     * @param low the low index boundary
     * @param high the high index boundary
     * @return the index of the first occurrence, or -1 if not found
     */
    public static int recBinSearch(
        final int[] arrayOfNum,
        final int searchNum,
        final int low,
        final int high
    ) {
        // base case: search range is empty
        if (low > high) {
            return -1;
        }

        final int mid = low + (high - low) / 2;

        // check if an earlier element also matches searchNum
        if (arrayOfNum[mid] == searchNum) {
            final int earlierIndex = recBinSearch(
                arrayOfNum,
                searchNum,
                low,
                mid - 1
            );
            if (earlierIndex != -1) {
                return earlierIndex;
            }
            return mid;
        }

        // search left half
        if (searchNum < arrayOfNum[mid]) {
            return recBinSearch(arrayOfNum, searchNum, low, mid - 1);
        }

        // search right half
        return recBinSearch(arrayOfNum, searchNum, mid + 1, high);
    }

    /**
     * Reads test cases from input.txt and prints search results.
     *
     * @param args command-line arguments
     */
    public static void main(final String[] args) {
        final File inputFile = new File("input.txt");

        // process each test case line
        try (Scanner scanner = new Scanner(inputFile)) {
            int caseNum = 1;

            while (scanner.hasNextInt()) {
                final int count = scanner.nextInt();
                final int[] arrayOfNum = new int[count];

                // read array elements
                for (int i = 0; i < count && scanner.hasNextInt(); i++) {
                    arrayOfNum[i] = scanner.nextInt();
                }

                // sort array for binary search
                Arrays.sort(arrayOfNum);

                if (!scanner.hasNextInt()) {
                    break;
                }
                final int searchNum = scanner.nextInt();

                if (!scanner.hasNextInt()) {
                    break;
                }
                final int expectedIndex = scanner.nextInt();

                final int actualIndex = recBinSearch(
                    arrayOfNum,
                    searchNum,
                    0,
                    arrayOfNum.length - 1
                );
                final boolean matches = actualIndex == expectedIndex;

                System.out.printf(
                    "Case %d | Search: %d | Expected: %d | "
                    + "Actual: %d | Match: %b%n",
                    caseNum,
                    searchNum,
                    expectedIndex,
                    actualIndex,
                    matches
                );
                caseNum++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: input.txt not found.");
        }
    }
}
