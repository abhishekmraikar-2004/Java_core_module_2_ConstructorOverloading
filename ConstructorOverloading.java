package module2;

/*
 * Constructor Overloading in Java:
 * Constructor overloading means defining multiple constructors
 * with different parameters inside the same class.
 *
 * It helps initialize objects in different ways.
 */

public class ConstructorOverloading {

    int studentId;
    String studentName;
    double studentMarks;

    // Default Constructor
   public ConstructorOverloading() {

        studentId = 101;
        studentName = "Abhishek";
        studentMarks = 85.5;

        System.out.println("Default Constructor Called");
    }

    // Parameterized Constructor (2 parameters)
    public ConstructorOverloading(int id, String name) {

        studentId = id;
        studentName = name;

        System.out.println("Parameterized Constructor (2 Arguments)");
    }

    // Parameterized Constructor (3 parameters)
   public ConstructorOverloading(int id, String name, double marks) {

        studentId = id;
        studentName = name;
        studentMarks = marks;

        System.out.println("Parameterized Constructor (3 Arguments)");
    }

    // Method to display student details
    void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student Marks: " + studentMarks);

        System.out.println();
    }

    public static void main(String[] args) {

        // Calling default constructor
        ConstructorOverloading obj1 = new ConstructorOverloading();
        obj1.displayDetails();

        // Calling constructor with 2 arguments
        ConstructorOverloading obj2 =
                new ConstructorOverloading(102, "Rahul");
        obj2.displayDetails();

        // Calling constructor with 3 arguments
        ConstructorOverloading obj3 =
                new ConstructorOverloading(103, "Anjali", 92.4);
        obj3.displayDetails();
    }
}