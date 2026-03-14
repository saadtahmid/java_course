/**
 * Lesson 01 – Hello World
 *
 * The simplest possible Java program:
 *   - One class whose name matches the file name
 *   - A main method as the entry point
 *   - Printing text to the console
 */
public class HelloWorld {

    public static void main(String[] args) {
        // Print a greeting to the console, followed by a newline
        System.out.println("Hello, World!");

        // System.out.print does NOT add a newline at the end
        System.out.print("Hello");
        System.out.print(", ");
        System.out.println("Java!");   // newline here

        // printf lets you embed values using format specifiers
        String name = "Learner";
        System.out.printf("Welcome, %s! Let's start coding.%n", name);
    }
}
