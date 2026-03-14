/**
 * Lesson 09 – Inheritance and Polymorphism: Demo
 *
 * Shows:
 *   - Creating subclass objects
 *   - Polymorphism: treating objects through their parent type
 *   - Runtime method dispatch (dynamic dispatch)
 *   - instanceof check
 */
public class InheritanceDemo {

    public static void main(String[] args) {

        // ── Create specific shape instances ───────────────────────────────────
        Circle    c  = new Circle("red",   5.0);
        Rectangle r1 = new Rectangle("blue",  4.0, 6.0);
        Rectangle r2 = new Rectangle("green", 3.0, 3.0);

        // ── Polymorphism: store them in a Shape array ─────────────────────────
        Shape[] shapes = { c, r1, r2 };

        System.out.println("All shapes:");
        System.out.printf("%-12s | %-8s | %8s | %10s%n",
                "Type", "Color", "Area", "Perimeter");
        System.out.println("-".repeat(55));
        for (Shape shape : shapes) {
            shape.printInfo();   // Java calls the *overridden* version at runtime
        }

        // ── Total area ─────────────────────────────────────────────────────────
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.area();
        }
        System.out.printf("%nTotal area of all shapes: %.2f%n", totalArea);

        // ── instanceof check ──────────────────────────────────────────────────
        System.out.println("\nType checks:");
        for (Shape shape : shapes) {
            if (shape instanceof Circle) {
                Circle circle = (Circle) shape;
                System.out.println("  Circle with radius " + circle.getRadius());
            } else if (shape instanceof Rectangle) {
                Rectangle rect = (Rectangle) shape;
                System.out.printf("  Rectangle %.1f x %.1f%n",
                        rect.getWidth(), rect.getHeight());
            }
        }

        // ── All shapes are also Objects ───────────────────────────────────────
        System.out.println("\nAll shapes extend Object? " + (c instanceof Object));
    }
}
