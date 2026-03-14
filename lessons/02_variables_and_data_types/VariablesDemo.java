/**
 * Lesson 02 – Variables and Data Types
 *
 * Demonstrates:
 *   - All eight Java primitive types
 *   - The String reference type
 *   - Widening and narrowing type casts
 */
public class VariablesDemo {

    public static void main(String[] args) {

        // ── Primitive types ──────────────────────────────────────────────────

        byte  smallNumber  = 100;
        short mediumNumber = 32_000;   // underscores improve readability
        int   age          = 25;
        long  worldPopulation = 8_100_000_000L;  // L suffix required for long literals

        float  pi     = 3.14159f;     // f suffix required for float literals
        double precise = 3.141592653589793;

        char  grade   = 'A';          // single quotes for char
        boolean isJavaFun = true;

        // ── Printing primitives ───────────────────────────────────────────────
        System.out.println("byte:    " + smallNumber);
        System.out.println("short:   " + mediumNumber);
        System.out.println("int:     " + age);
        System.out.println("long:    " + worldPopulation);
        System.out.println("float:   " + pi);
        System.out.println("double:  " + precise);
        System.out.println("char:    " + grade);
        System.out.println("boolean: " + isJavaFun);

        // ── String ───────────────────────────────────────────────────────────
        String firstName = "Alice";
        String lastName  = "Smith";
        String fullName  = firstName + " " + lastName;  // concatenation

        System.out.println("\nFull name: " + fullName);
        System.out.println("Length:    " + fullName.length());
        System.out.println("Uppercase: " + fullName.toUpperCase());
        System.out.println("Substring: " + fullName.substring(0, 5));

        // ── Type casting ─────────────────────────────────────────────────────

        // Widening cast (automatic)
        int    intValue = 42;
        double doubleFromInt = intValue;
        System.out.println("\nWidening  int -> double: " + doubleFromInt);

        // Narrowing cast (explicit, may lose data)
        double doubleValue = 9.99;
        int truncated = (int) doubleValue;
        System.out.println("Narrowing double -> int: " + truncated + "  (decimal dropped)");

        // char to int reveals the Unicode code point
        char letter = 'Z';
        int  codePoint = letter;
        System.out.println("char '" + letter + "' as int: " + codePoint);
    }
}
