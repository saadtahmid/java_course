# Lesson 02 — Variables and Data Types

## What You Will Learn
- How to declare and initialise variables
- Java's eight primitive data types
- The `String` reference type
- Type casting (widening and narrowing)

## Key Concepts

### Declaring Variables
```java
int age = 25;           // declare and initialise in one line
double salary;          // declare only
salary = 50000.0;       // initialise later
```

### Primitive Data Types

| Type | Size | Range / Notes | Example |
|------|------|---------------|---------|
| `byte` | 8 bits | −128 to 127 | `byte b = 100;` |
| `short` | 16 bits | −32 768 to 32 767 | `short s = 1000;` |
| `int` | 32 bits | ~±2 billion | `int n = 42;` |
| `long` | 64 bits | ~±9.2 × 10¹⁸ | `long l = 123L;` |
| `float` | 32 bits | ~6–7 decimal digits | `float f = 3.14f;` |
| `double` | 64 bits | ~15–16 decimal digits | `double d = 3.14;` |
| `char` | 16 bits | Single Unicode character | `char c = 'A';` |
| `boolean` | — | `true` or `false` | `boolean ok = true;` |

### The `String` Type
`String` is a **class** (not a primitive), but it is used so frequently that
Java gives it special syntax:

```java
String name = "Alice";
String greeting = "Hello, " + name + "!";   // string concatenation
int length = name.length();                 // 5
```

### Type Casting

**Widening** (safe, automatic):
```java
int i = 42;
double d = i;   // int → double, no data loss
```

**Narrowing** (explicit cast required, may lose data):
```java
double pi = 3.14159;
int truncated = (int) pi;   // 3  — decimal part is dropped
```

## How to Run
```bash
javac VariablesDemo.java
java VariablesDemo
```

## Exercise
1. Declare a `char` variable containing the first letter of your name.
2. Print its numeric (Unicode) value by casting it to an `int`.
