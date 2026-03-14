/**
 * Lesson 08 – OOP Basics: BankAccount class
 *
 * Demonstrates encapsulation:
 *   - private fields
 *   - public constructor
 *   - public getter methods
 *   - controlled mutator methods (deposit / withdraw)
 */
public class BankAccount {

    private String owner;
    private double balance;

    /** Constructs a new BankAccount with the given owner and initial balance. */
    public BankAccount(String owner, double initialBalance) {
        this.owner   = owner;
        this.balance = (initialBalance >= 0) ? initialBalance : 0;
    }

    /** Returns the account owner's name. */
    public String getOwner() {
        return owner;
    }

    /** Returns the current balance. */
    public double getBalance() {
        return balance;
    }

    /**
     * Deposits a positive amount into the account.
     * @param amount the amount to deposit (must be > 0)
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited £%.2f. New balance: £%.2f%n", amount, balance);
    }

    /**
     * Withdraws an amount from the account if sufficient funds exist.
     * @param amount the amount to withdraw (must be > 0)
     */
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        System.out.printf("Withdrew  £%.2f. New balance: £%.2f%n", amount, balance);
    }

    @Override
    public String toString() {
        return String.format("BankAccount[owner=%s, balance=£%.2f]", owner, balance);
    }
}
