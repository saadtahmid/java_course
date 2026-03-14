# Lesson 07 — Methods

## What You Will Learn
- Defining and calling methods
- Parameters and return values
- Method overloading
- Scope of variables
- Recursion basics

## Key Concepts

### Defining a Method

```
<access modifier> <return type> <name>(<parameters>) {
    // body
    return value;   // omit if return type is void
}
```

```java
public static int add(int a, int b) {
    return a + b;
}
```

### Calling a Method

```java
int result = add(3, 5);   // result = 8
```

### void Methods
Methods that perform an action but return no value use `void`:

```java
public static void greet(String name) {
    System.out.println("Hello, " + name + "!");
}
```

### Method Overloading
Multiple methods may share the same name as long as their **parameter lists differ**:

```java
public static double area(double radius) {
    return Math.PI * radius * radius;
}

public static double area(double width, double height) {
    return width * height;
}
```

Java picks the correct version based on the arguments you supply.

### Variable Scope
Variables declared inside a method are **local** to that method and cannot
be accessed from outside it.

### Recursion
A method that calls itself:

```java
public static int factorial(int n) {
    if (n <= 1) return 1;          // base case
    return n * factorial(n - 1);   // recursive call
}
```

Always have a **base case** to prevent infinite recursion.

## How to Run
```bash
javac MethodsDemo.java
java MethodsDemo
```

## Exercise
Write a recursive method `fibonacci(int n)` that returns the n-th Fibonacci number.
