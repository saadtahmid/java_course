# Lesson 05 — Loops

## What You Will Learn
- `for` loop
- `while` loop
- `do-while` loop
- Enhanced `for-each` loop
- `break` and `continue`

## Key Concepts

### for Loop
Best when you know the number of iterations up front:

```java
for (int i = 0; i < 5; i++) {
    System.out.println("i = " + i);
}
```

Structure: `for (initialisation; condition; update)`

### while Loop
Best when the number of iterations depends on a condition:

```java
int count = 0;
while (count < 5) {
    System.out.println("count = " + count);
    count++;
}
```

### do-while Loop
The body always executes **at least once** before checking the condition:

```java
int n;
do {
    System.out.println("Enter a positive number:");
    n = scanner.nextInt();
} while (n <= 0);
```

### for-each Loop
Cleaner syntax for iterating over arrays and collections:

```java
int[] numbers = {10, 20, 30, 40};
for (int num : numbers) {
    System.out.println(num);
}
```

### break and continue

```java
for (int i = 0; i < 10; i++) {
    if (i == 5) break;       // exit the loop entirely
    if (i % 2 == 0) continue; // skip even numbers, go to next iteration
    System.out.println(i);
}
```

## How to Run
```bash
javac LoopsDemo.java
java LoopsDemo
```

## Exercise
Use a `for` loop to print the multiplication table for the number 7 (7×1 through 7×10).
