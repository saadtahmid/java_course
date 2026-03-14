/**
 * Lesson 08 – OOP Basics: Demo
 *
 * Shows how to create and use BankAccount objects.
 */
public class OOPDemo {

    public static void main(String[] args) {

        // ── Create objects ─────────────────────────────────────────────────────
        BankAccount alice = new BankAccount("Alice", 1000.00);
        BankAccount bob   = new BankAccount("Bob",    500.00);

        System.out.println("Created accounts:");
        System.out.println("  " + alice);
        System.out.println("  " + bob);

        // ── Use methods ────────────────────────────────────────────────────────
        System.out.println("\nAlice deposits £250:");
        alice.deposit(250.00);

        System.out.println("\nBob withdraws £200:");
        bob.withdraw(200.00);

        System.out.println("\nBob tries to withdraw £400 (insufficient funds):");
        bob.withdraw(400.00);

        System.out.println("\nAlice tries to deposit a negative amount:");
        alice.deposit(-50.00);

        // ── Final state ────────────────────────────────────────────────────────
        System.out.println("\nFinal account states:");
        System.out.printf("  %-8s balance: £%.2f%n", alice.getOwner(), alice.getBalance());
        System.out.printf("  %-8s balance: £%.2f%n", bob.getOwner(),   bob.getBalance());

        // ── Each object is independent ─────────────────────────────────────────
        System.out.println("\nAre alice and bob the same object? " + (alice == bob));
    }
}
