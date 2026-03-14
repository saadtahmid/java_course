# Lesson 09 — Inheritance and Polymorphism

## What You Will Learn
- Extending a class with `extends`
- Method overriding with `@Override`
- The `super` keyword
- Polymorphism — treating objects by their parent type
- Abstract classes and the `abstract` keyword
- Interfaces

## Key Concepts

### Inheritance
A **subclass** inherits all non-private fields and methods from its
**superclass**:

```java
public class Animal {
    protected String name;

    public Animal(String name) { this.name = name; }

    public void speak() {
        System.out.println(name + " makes a sound.");
    }
}

public class Dog extends Animal {
    public Dog(String name) {
        super(name);   // call the parent constructor
    }

    @Override
    public void speak() {
        System.out.println(name + " barks!");
    }
}
```

### Polymorphism
You can refer to a `Dog` object through an `Animal` variable, and Java will
call the overridden method at runtime:

```java
Animal a = new Dog("Rex");
a.speak();   // prints "Rex barks!"  — not "Rex makes a sound."
```

### Abstract Classes
An abstract class cannot be instantiated; it exists to be extended:

```java
public abstract class Shape {
    public abstract double area();   // must be implemented by subclasses

    public void printArea() {
        System.out.println("Area: " + area());
    }
}
```

### Interfaces
An interface defines a **contract** — a set of methods a class must implement:

```java
public interface Drawable {
    void draw();   // implicitly public and abstract
}

public class Circle extends Shape implements Drawable {
    // ...
}
```

A class can implement **multiple** interfaces but extend only one class.

## How to Run
```bash
javac Shape.java Circle.java Rectangle.java InheritanceDemo.java
java InheritanceDemo
```

## Exercise
Create an interface `Resizable` with a method `resize(double factor)`.
Implement it in both `Circle` and `Rectangle`.
