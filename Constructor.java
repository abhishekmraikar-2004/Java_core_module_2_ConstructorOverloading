package module2;

/*
 * Constructors in Java:
 * A constructor is a special method used to initialize objects.
 *
 * Types covered:
 * 1. Default Constructor
 * 2. User-Defined Constructor
 * 3. Zero-Argument Constructor
 * 4. Parameterized Constructor
 * 5. Using Object Reference
 * 6. Using this keyword
 * 7. Local Variable and Member Variable
 */

public class Constructors {

    // Member / Instance Variables
    int studentId;
    String studentName;

    // ======================================
    // USER-DEFINED ZERO-ARGUMENT CONSTRUCTOR
    // ======================================

    Constructors() {

        System.out.println("Zero-Argument Constructor Executed");

        // Assigning values to member variables
        studentId = 101;
        studentName = "Abhishek";
    }

    // ======================================
    // PARAMETERIZED CONSTRUCTOR
    // ======================================

    Constructors(int studentId, String studentName) {

        // Using this keyword to differentiate
        // member variables and local variables

        this.studentId = studentId;
        this.studentName = studentName;
    }

    // Method to display details
    public void displayDetails() {

        // Local variable
        String course = "Java Full Stack";

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {

        // ======================================
        // USING OBJECT REFERENCE
        // ======================================

        // Calling zero-argument constructor
        Constructors obj1 = new Constructors();

        obj1.displayDetails();

        System.out.println();

        // Calling parameterized constructor
        Constructors obj2 =
                new Constructors(102, "Rahul");

        obj2.displayDetails();
    }
}