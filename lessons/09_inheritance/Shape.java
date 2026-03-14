/**
 * Lesson 09 – Inheritance and Polymorphism: Shape (abstract base class)
 */
public abstract class Shape {

    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    /** Subclasses must provide their own area calculation. */
    public abstract double area();

    /** Subclasses must provide their own perimeter calculation. */
    public abstract double perimeter();

    /** Concrete method shared by all shapes. */
    public void printInfo() {
        System.out.printf("%-12s | color=%-8s | area=%8.2f | perimeter=%8.2f%n",
                getClass().getSimpleName(), color, area(), perimeter());
    }
}
