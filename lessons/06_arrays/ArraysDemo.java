import java.util.Arrays;

/**
 * Lesson 06 – Arrays
 *
 * Demonstrates:
 *   - Declaring and initialising 1-D arrays
 *   - Accessing, modifying, and iterating elements
 *   - Common utility methods (Arrays.sort, Arrays.copyOf, etc.)
 *   - 2-D arrays
 *   - Finding min, max, and sum manually
 */
public class ArraysDemo {

    public static void main(String[] args) {

        // ── Declaring and initialising ────────────────────────────────────────
        int[] numbers = new int[5];           // all elements default to 0
        numbers[0] = 10;
        numbers[1] = 40;
        numbers[2] = 20;
        numbers[3] = 50;
        numbers[4] = 30;

        System.out.println("Original: " + Arrays.toString(numbers));
        System.out.println("Length:   " + numbers.length);

        // Initialiser list
        String[] fruits = {"Banana", "Apple", "Cherry", "Date"};
        System.out.println("\nFruits: " + Arrays.toString(fruits));

        // ── Sorting ───────────────────────────────────────────────────────────
        Arrays.sort(numbers);
        System.out.println("\nSorted numbers: " + Arrays.toString(numbers));

        Arrays.sort(fruits);
        System.out.println("Sorted fruits:  " + Arrays.toString(fruits));

        // ── Copying ───────────────────────────────────────────────────────────
        int[] copy = Arrays.copyOf(numbers, numbers.length);
        System.out.println("\nCopy:           " + Arrays.toString(copy));

        // Partial copy (first 3 elements)
        int[] partial = Arrays.copyOf(numbers, 3);
        System.out.println("Partial copy:   " + Arrays.toString(partial));

        // ── for-each iteration ────────────────────────────────────────────────
        System.out.println("\nIterating with for-each:");
        for (int n : numbers) {
            System.out.print(n + " ");
        }
        System.out.println();

        // ── Min, max, sum ─────────────────────────────────────────────────────
        int min = numbers[0], max = numbers[0], sum = 0;
        for (int n : numbers) {
            if (n < min) min = n;
            if (n > max) max = n;
            sum += n;
        }
        System.out.println("\nMin: " + min);
        System.out.println("Max: " + max);
        System.out.println("Sum: " + sum);
        System.out.printf("Avg: %.2f%n", (double) sum / numbers.length);

        // ── 2-D array ─────────────────────────────────────────────────────────
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("\n3x3 matrix:");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.printf("%3d", matrix[row][col]);
            }
            System.out.println();
        }

        System.out.println("matrix[1][2] = " + matrix[1][2]);  // 6
    }
}
