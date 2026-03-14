# Lesson 03 — Operators

## What You Will Learn
- Arithmetic, assignment, comparison, and logical operators
- The increment / decrement operators
- The ternary operator
- Operator precedence

## Key Concepts

### Arithmetic Operators

| Operator | Meaning | Example |
|----------|---------|---------|
| `+` | Addition | `5 + 3` → `8` |
| `-` | Subtraction | `5 - 3` → `2` |
| `*` | Multiplication | `5 * 3` → `15` |
| `/` | Division | `7 / 2` → `3` (integer!) |
| `%` | Modulus (remainder) | `7 % 2` → `1` |

> **Tip:** For true decimal division, ensure at least one operand is a `double`:
> `7.0 / 2` → `3.5`

### Assignment Operators

```java
int x = 10;
x += 5;   // x = x + 5  → 15
x -= 3;   // x = x - 3  → 12
x *= 2;   // x = x * 2  → 24
x /= 4;   // x = x / 4  → 6
x %= 4;   // x = x % 4  → 2
```

### Increment and Decrement

```java
int a = 5;
a++;    // post-increment: use a (5), then a becomes 6
++a;    // pre-increment:  a becomes 7, then use it
a--;    // post-decrement
--a;    // pre-decrement
```

### Comparison (Relational) Operators

| Operator | Meaning |
|----------|---------|
| `==` | Equal to |
| `!=` | Not equal to |
| `>` | Greater than |
| `<` | Less than |
| `>=` | Greater than or equal to |
| `<=` | Less than or equal to |

All return a `boolean`.

### Logical Operators

| Operator | Meaning |
|----------|---------|
| `&&` | Logical AND (short-circuit) |
| `\|\|` | Logical OR (short-circuit) |
| `!` | Logical NOT |

### Ternary Operator
A concise way to write a simple if/else:

```java
int max = (a > b) ? a : b;   // if a > b use a, else use b
```

## How to Run
```bash
javac OperatorsDemo.java
java OperatorsDemo
```

## Exercise
Write an expression that checks whether a number is both positive **and** even.
