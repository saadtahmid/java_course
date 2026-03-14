/**
 * Lesson 03 – Operators
 *
 * Demonstrates:
 *   - Arithmetic operators
 *   - Assignment shorthand operators
 *   - Increment / decrement
 *   - Comparison (relational) operators
 *   - Logical operators
 *   - The ternary operator
 */
public class OperatorsDemo {

    public static void main(String[] args) {

        // ── Arithmetic ───────────────────────────────────────────────────────
        int a = 17, b = 5;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b  = " + (a + b));
        System.out.println("a - b  = " + (a - b));
        System.out.println("a * b  = " + (a * b));
        System.out.println("a / b  = " + (a / b) + "  (integer division)");
        System.out.println("a % b  = " + (a % b) + "  (remainder)");

        // Float division: promote at least one operand to double
        System.out.println("a / b  = " + ((double) a / b) + "  (floating-point division)");

        // ── Assignment shorthand ─────────────────────────────────────────────
        int x = 10;
        System.out.println("\nx starts at " + x);
        x += 5;  System.out.println("x += 5  -> " + x);
        x -= 3;  System.out.println("x -= 3  -> " + x);
        x *= 2;  System.out.println("x *= 2  -> " + x);
        x /= 4;  System.out.println("x /= 4  -> " + x);
        x %= 3;  System.out.println("x %= 3  -> " + x);

        // ── Increment / decrement ────────────────────────────────────────────
        int n = 5;
        System.out.println("\nn = " + n);
        System.out.println("n++ (post): " + n++);  // prints 5, then n becomes 6
        System.out.println("n after:    " + n);     // 6
        System.out.println("++n (pre):  " + (++n)); // n becomes 7, then prints 7

        // ── Comparison operators ─────────────────────────────────────────────
        int p = 8, q = 12;
        System.out.println("\np = " + p + ", q = " + q);
        System.out.println("p == q : " + (p == q));
        System.out.println("p != q : " + (p != q));
        System.out.println("p >  q : " + (p > q));
        System.out.println("p <  q : " + (p < q));
        System.out.println("p >= q : " + (p >= q));
        System.out.println("p <= q : " + (p <= q));

        // ── Logical operators ────────────────────────────────────────────────
        boolean isAdult  = age(25);
        boolean hasTicket = true;
        System.out.println("\nisAdult=" + isAdult + ", hasTicket=" + hasTicket);
        System.out.println("isAdult && hasTicket : " + (isAdult && hasTicket));
        System.out.println("isAdult || hasTicket : " + (isAdult || hasTicket));
        System.out.println("!isAdult             : " + (!isAdult));

        // ── Ternary operator ─────────────────────────────────────────────────
        int score = 73;
        String result = (score >= 50) ? "Pass" : "Fail";
        System.out.println("\nScore " + score + " -> " + result);

        int bigger = (p > q) ? p : q;
        System.out.println("Larger of " + p + " and " + q + " is: " + bigger);
    }

    // Helper – returns true if the given age is 18 or older
    private static boolean age(int years) {
        return years >= 18;
    }
}
