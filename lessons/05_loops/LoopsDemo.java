/**
 * Lesson 05 – Loops
 *
 * Demonstrates:
 *   - for loop
 *   - while loop
 *   - do-while loop
 *   - for-each loop
 *   - break and continue
 *   - Nested loops (multiplication table)
 */
public class LoopsDemo {

    public static void main(String[] args) {

        // ── for loop ─────────────────────────────────────────────────────────
        System.out.println("for loop (0 to 4):");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Count down
        System.out.println("\nCountdown:");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("\nBlastoff!");

        // ── while loop ───────────────────────────────────────────────────────
        System.out.println("\nwhile loop – powers of 2 below 1000:");
        int power = 1;
        while (power < 1000) {
            System.out.print(power + " ");
            power *= 2;
        }
        System.out.println();

        // ── do-while loop ────────────────────────────────────────────────────
        System.out.println("\ndo-while loop (always runs at least once):");
        int count = 1;
        do {
            System.out.print(count + " ");
            count++;
        } while (count <= 5);
        System.out.println();

        // ── for-each loop ────────────────────────────────────────────────────
        String[] languages = {"Java", "Python", "C++", "JavaScript"};
        System.out.println("\nfor-each loop over String array:");
        for (String lang : languages) {
            System.out.println("  Language: " + lang);
        }

        // ── break and continue ────────────────────────────────────────────────
        System.out.println("\nbreak: stop when i == 5");
        for (int i = 0; i < 10; i++) {
            if (i == 5) break;
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("\ncontinue: skip even numbers");
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) continue;
            System.out.print(i + " ");
        }
        System.out.println();

        // ── Nested loops – multiplication table ──────────────────────────────
        System.out.println("\nMultiplication table (1–5):");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.printf("%4d", row * col);
            }
            System.out.println();
        }
    }
}
