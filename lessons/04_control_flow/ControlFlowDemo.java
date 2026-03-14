/**
 * Lesson 04 – Control Flow
 *
 * Demonstrates:
 *   - if / else if / else
 *   - Nested conditionals
 *   - Classic switch statement
 *   - Enhanced switch expression (Java 14+)
 */
public class ControlFlowDemo {

    public static void main(String[] args) {

        // ── if / else if / else ──────────────────────────────────────────────
        int score = 76;
        System.out.println("Score: " + score);
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }

        // ── Nested if ────────────────────────────────────────────────────────
        int age = 20;
        boolean hasID = true;
        System.out.println("\nAge: " + age + ", hasID: " + hasID);
        if (age >= 18) {
            if (hasID) {
                System.out.println("Entry granted.");
            } else {
                System.out.println("Age OK, but please show ID.");
            }
        } else {
            System.out.println("Entry denied – must be 18 or older.");
        }

        // ── Classic switch ───────────────────────────────────────────────────
        int dayNumber = 3;
        System.out.println("\nDay number: " + dayNumber);
        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
            case 7:
                System.out.println("Weekend!");
                break;
            default:
                System.out.println("Invalid day number");
        }

        // ── Season switch (grouping months) ──────────────────────────────────
        int month = 7;
        String season;
        switch (month) {
            case 12: case 1: case 2:
                season = "Winter";
                break;
            case 3: case 4: case 5:
                season = "Spring";
                break;
            case 6: case 7: case 8:
                season = "Summer";
                break;
            default:
                season = "Autumn";
        }
        System.out.println("Month " + month + " -> " + season);

        // ── Enhanced switch expression (Java 14+) ───────────────────────────
        String dayName = switch (dayNumber) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6, 7 -> "Weekend";
            default -> "Unknown";
        };
        System.out.println("Enhanced switch -> " + dayName);
    }
}
