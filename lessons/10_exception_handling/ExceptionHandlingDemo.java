/**
 * Lesson 10 – Exception Handling
 *
 * Demonstrates:
 *   - try / catch / finally
 *   - Multiple catch blocks
 *   - throw
 *   - A custom checked exception
 *   - Unchecked (runtime) exceptions
 */
public class ExceptionHandlingDemo {

    // ── Custom exception ──────────────────────────────────────────────────────

    /** Thrown when a withdrawal exceeds the available balance. */
    static class InsufficientFundsException extends Exception {
        private final double amount;

        public InsufficientFundsException(double amount) {
            super(String.format("Cannot withdraw £%.2f – insufficient funds.", amount));
            this.amount = amount;
        }

        public double getAmount() {
            return amount;
        }
    }

    // ── Simulated bank account ─────────────────────────────────────────────────

    static double balance = 200.00;

    static void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount);
        }
        balance -= amount;
        System.out.printf("Withdrew £%.2f. Balance: £%.2f%n", amount, balance);
    }

    // ── Main ──────────────────────────────────────────────────────────────────

    public static void main(String[] args) {

        // ── Basic try/catch/finally ────────────────────────────────────────────
        System.out.println("=== Arithmetic ===");
        try {
            int result = 10 / 0;     // throws ArithmeticException
            System.out.println("Result: " + result);  // never reached
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("finally block always runs.\n");
        }

        // ── NullPointerException ──────────────────────────────────────────────
        System.out.println("=== NullPointerException ===");
        try {
            String s = null;
            System.out.println(s.length());  // throws NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: variable was null\n");
        }

        // ── ArrayIndexOutOfBoundsException ────────────────────────────────────
        System.out.println("=== ArrayIndexOutOfBounds ===");
        int[] nums = {10, 20, 30};
        try {
            System.out.println(nums[5]);   // valid indices are 0, 1, 2
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage() + "\n");
        }

        // ── NumberFormatException ─────────────────────────────────────────────
        System.out.println("=== NumberFormatException ===");
        String input = "abc";
        try {
            int parsed = Integer.parseInt(input);
            System.out.println("Parsed: " + parsed);
        } catch (NumberFormatException e) {
            System.out.println("Caught: \"" + input + "\" is not a valid integer\n");
        }

        // ── Custom checked exception ──────────────────────────────────────────
        System.out.println("=== Custom exception – InsufficientFundsException ===");
        System.out.printf("Starting balance: £%.2f%n", balance);

        try {
            withdraw(50.00);    // succeeds
            withdraw(300.00);   // fails – not enough funds
        } catch (InsufficientFundsException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid argument: " + e.getMessage());
        }
        System.out.printf("Final balance:    £%.2f%n%n", balance);

        // ── Throwing on bad input ─────────────────────────────────────────────
        System.out.println("=== IllegalArgumentException ===");
        try {
            withdraw(-10.00);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Caught InsufficientFunds: " + e.getMessage());
        }
    }
}
