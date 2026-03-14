# Lesson 08 — Object-Oriented Programming Basics

## What You Will Learn
- Classes and objects
- Fields (attributes) and methods (behaviour)
- Constructors
- The `this` keyword
- Encapsulation and access modifiers
- Getters and setters

## Key Concepts

### Class vs Object
| Term | Meaning |
|------|---------|
| **Class** | A blueprint / template |
| **Object** | An instance created from the blueprint |

```java
// Blueprint
public class Dog {
    String name;
    int age;

    void bark() {
        System.out.println(name + " says: Woof!");
    }
}

// Create objects (instances)
Dog rex = new Dog();
rex.name = "Rex";
rex.bark();
```

### Constructors
Special methods invoked when creating an object with `new`:

```java
public class Dog {
    private String name;
    private int age;

    // Constructor
    public Dog(String name, int age) {
        this.name = name;
        this.age  = age;
    }
}

Dog rex = new Dog("Rex", 4);
```

### Access Modifiers

| Modifier | Accessible from |
|----------|----------------|
| `public` | Everywhere |
| `private` | Inside the class only |
| `protected` | Same package + subclasses |
| *(none)* | Same package (package-private) |

### Encapsulation
Hide internal state (`private` fields) and expose behaviour through
`public` methods:

```java
private double balance;          // hidden

public double getBalance() {     // getter
    return balance;
}

public void deposit(double amount) {   // controlled setter-like method
    if (amount > 0) balance += amount;
}
```

## How to Run
```bash
javac BankAccount.java OOPDemo.java
java OOPDemo
```

## Exercise
Create a `Rectangle` class with `width` and `height` fields, a constructor,
and methods `area()` and `perimeter()`.
