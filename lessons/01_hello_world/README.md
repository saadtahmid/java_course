# Lesson 01 — Hello World

## What You Will Learn
- The structure of a Java source file
- How to define a class and a `main` method
- How to print output to the console with `System.out.println`

## Key Concepts

### Java File Structure
Every Java program lives inside a **class**.  The class name must match the
file name exactly (including capitalisation).

```java
public class HelloWorld {          // class name = file name
    public static void main(String[] args) {   // entry point
        System.out.println("Hello, World!");
    }
}
```

### The `main` Method
Java always starts execution from a method with this exact signature:

```java
public static void main(String[] args)
```

| Keyword | Meaning |
|---------|---------|
| `public` | Accessible from anywhere |
| `static` | Belongs to the class, not an instance |
| `void` | Returns nothing |
| `String[] args` | Command-line arguments passed in |

### Printing to the Console

| Statement | Output |
|-----------|--------|
| `System.out.println("Hello")` | Prints text **followed by a newline** |
| `System.out.print("Hello")` | Prints text **without** a newline |
| `System.out.printf("Hi %s%n", name)` | Formatted print (like C's `printf`) |

## How to Run
```bash
javac HelloWorld.java
java HelloWorld
```

Expected output:
```
Hello, World!
```

## Exercise
Modify `HelloWorld.java` to print your own name on a second line.
