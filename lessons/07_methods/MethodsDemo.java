/**
 * Lesson 07 – Methods
 *
 * Demonstrates:
 *   - Defining and calling methods
 *   - Parameters and return values
 *   - void methods
 *   - Method overloading
 *   - Variable scope
 *   - Recursion (factorial and Fibonacci)
 */
public class MethodsDemo {

    public static void main(String[] args) {

        // ── Calling basic methods ─────────────────────────────────────────────
        greet("Alice");
        greet("Bob");

        int sum = add(7, 3);
        System.out.println("7 + 3 = " + sum);

        System.out.println("Maximum of 15 and 27: " + max(15, 27));

        // ── Method overloading ────────────────────────────────────────────────
        System.out.println("\narea(5.0)       = " + area(5.0));         // circle
        System.out.println("area(4.0, 6.0)  = " + area(4.0, 6.0));    // rectangle

        // ── Variable scope ────────────────────────────────────────────────────
        int x = 100;           // outer (main) scope
        System.out.println("\nx in main: " + x);
        demonstrateScope();    // x inside that method is completely separate

        // ── Recursion – factorial ────────────────────────────────────────────
        System.out.println("\nFactorials:");
        for (int i = 0; i <= 10; i++) {
            System.out.printf("  %2d! = %d%n", i, factorial(i));
        }

        // ── Recursion – Fibonacci ─────────────────────────────────────────────
        System.out.println("\nFirst 10 Fibonacci numbers:");
        for (int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }

    // ── Method definitions ────────────────────────────────────────────────────

    /** Prints a personalised greeting. */
    public static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    /** Returns the sum of two integers. */
    public static int add(int a, int b) {
        return a + b;
    }

    /** Returns the larger of two integers. */
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Overloaded area methods ─────────────────────────────────────────────────

    /** Returns the area of a circle given its radius. */
    public static double area(double radius) {
        return Math.PI * radius * radius;
    }

    /** Returns the area of a rectangle given its width and height. */
    public static double area(double width, double height) {
        return width * height;
    }

    /** Shows that the local variable x is separate from the one in main. */
    public static void demonstrateScope() {
        int x = 42;   // new variable, only visible in this method
        System.out.println("x in demonstrateScope: " + x);
    }

    /**
     * Returns n! (n factorial) recursively.
     * Base case: 0! == 1
     */
    public static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    /**
     * Returns the n-th Fibonacci number (0-indexed) recursively.
     * fibonacci(0) = 0, fibonacci(1) = 1, fibonacci(n) = fibonacci(n-1) + fibonacci(n-2)
     */
    public static int fibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
