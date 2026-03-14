# Lesson 04 — Control Flow

## What You Will Learn
- `if`, `else if`, and `else` statements
- Nested conditionals
- The `switch` statement (classic and enhanced)

## Key Concepts

### if / else if / else

```java
int score = 75;

if (score >= 90) {
    System.out.println("A");
} else if (score >= 80) {
    System.out.println("B");
} else if (score >= 70) {
    System.out.println("C");
} else {
    System.out.println("F");
}
```

Braces `{}` are optional for single-statement bodies, but always including
them avoids common bugs.

### switch Statement (Classic)

```java
int day = 3;
switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    default:
        System.out.println("Other day");
}
```

> **Fall-through:** Without `break`, execution continues into the next `case`.

### Enhanced switch Expression (Java 14+)

```java
String dayName = switch (day) {
    case 1 -> "Monday";
    case 2 -> "Tuesday";
    case 3 -> "Wednesday";
    default -> "Other day";
};
```

The `->` arrow prevents fall-through automatically.

## How to Run
```bash
javac ControlFlowDemo.java
java ControlFlowDemo
```

## Exercise
Write a `switch` that maps a month number (1–12) to the season
(Winter, Spring, Summer, Autumn).
