# Lesson 10 — Exception Handling

## What You Will Learn
- What exceptions are
- `try`, `catch`, `finally`
- Throwing exceptions with `throw`
- Checked vs unchecked exceptions
- Creating custom exception classes

## Key Concepts

### What Is an Exception?
An **exception** is an event that disrupts normal program flow (e.g., dividing
by zero, opening a missing file).  Java represents exceptions as objects.

### try / catch / finally

```java
try {
    int result = 10 / 0;           // throws ArithmeticException
} catch (ArithmeticException e) {
    System.out.println("Error: " + e.getMessage());
} finally {
    System.out.println("This always runs.");
}
```

- `try` — code that might throw an exception
- `catch` — handles a specific exception type
- `finally` — always executes (great for cleanup like closing files)

### Multiple catch Blocks

```java
try {
    // ...
} catch (NullPointerException e) {
    System.out.println("Null reference: " + e.getMessage());
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("Bad array index: " + e.getMessage());
} catch (Exception e) {
    System.out.println("Unexpected error: " + e.getMessage());
}
```

More specific exceptions must come **before** more general ones.

### throw

```java
public class Person {
    private int age;

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
        this.age = age;
    }
}
```

### Checked vs Unchecked Exceptions

| Category | Examples | Must be caught/declared? |
|----------|----------|--------------------------|
| Unchecked (`RuntimeException`) | `NullPointerException`, `ArithmeticException` | No |
| Checked (`Exception`) | `IOException`, `SQLException` | Yes |

### Custom Exception Class

```java
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(double amount) {
        super("Insufficient funds; tried to withdraw " + amount);
    }
}
```

## How to Run
```bash
javac ExceptionHandlingDemo.java
java ExceptionHandlingDemo
```

## Exercise
Write a method `divide(int a, int b)` that throws a custom
`DivisionByZeroException` when `b == 0`, and handles it gracefully in `main`.
