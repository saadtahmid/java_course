# Lesson 06 — Arrays

## What You Will Learn
- Declaring and initialising arrays
- Accessing and modifying elements
- Iterating over arrays
- Common array operations
- Two-dimensional arrays

## Key Concepts

### Declaring an Array

```java
int[] numbers;            // declaration (no memory allocated yet)
numbers = new int[5];     // allocate space for 5 integers (all 0 by default)

// Declaration + allocation + initialisation in one line:
int[] primes = {2, 3, 5, 7, 11};
```

### Accessing Elements
Arrays are **zero-indexed**:

```java
System.out.println(primes[0]);  // 2  (first element)
System.out.println(primes[4]);  // 11 (last element)
primes[2] = 99;                 // modify an element
```

### Array Length

```java
System.out.println(primes.length);  // 5
```

### Common Operations

```java
// Sort an array
java.util.Arrays.sort(numbers);

// Copy an array
int[] copy = java.util.Arrays.copyOf(numbers, numbers.length);

// Print as a string
System.out.println(java.util.Arrays.toString(numbers));
```

### Two-Dimensional Arrays

```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};

System.out.println(matrix[1][2]);  // 6 (row 1, column 2)
```

## How to Run
```bash
javac ArraysDemo.java
java ArraysDemo
```

## Exercise
Create an array of 10 integers.  Fill it with the squares of 1–10
(i.e., 1, 4, 9, 16, …) and print them out.
