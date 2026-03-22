import java.util.Scanner;

/**
 * TriangleDriver for MidTerm Exam Preparation
 * @author Cristian Paraschiv
 * @version 1.0
 * @since 03/03/2026
 */
public class Triangle {

    // Variables with private modifier
    private String name;
    private double base;
    private double height;

    // No-arg constructor
    /**
     * Initializes a Triangle with default values.
     */
    public Triangle() {
        this.name = "Unknown";
        this.base = 0.0;
        this.height = 0.0;
    }

    // constructor parameterized
    /**
     * Initializes a Triangle with specific dimensions.
     * @param name   The name of the triangle
     * @param base   The base length
     * @param height The vertical height
     */
    public Triangle(String name, double base, double height) {
        this.name = name;
        this.base = base;
        this.height = height;
    }

    // Getters setters
    /** @param name Sets the name of the triangle 
     */
    public void setName(String name) {
        this.name = name;
    }

    /** @param base Sets the base dimension 
     */
    public void setBase(double base) {
        this.base = base;
    }

    /** @param height Sets the height dimension */
    public void setHeight(double height) {
        this.height = height;
    }

    // Operations methods
    /**
     * Private helper to calculate triangle area.
     * Formula: (base * height) / 2
     * @return The calculated area as a double
     */
    private double getArea() {
        return (base * height) / 2.0;
    }

    /**
     * Prompts the user to enter triangle details via console.
     */
    public void readInput() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is the triangle's name: ");
        this.name = keyboard.nextLine();
        System.out.print("What is the triangle's base: ");
        this.base = keyboard.nextDouble();
        System.out.print("What is the triangle's height: ");
        this.height = keyboard.nextDouble();
    }

    /**
     * Displays triangle data and calculated area rounded to one decimal place.
     */
    public void writeOutput() {
        System.out.println("Triangle name is: " + this.name);
        System.out.println("Triangle base is: " + this.base);
        System.out.println("Triangle height is: " + this.height);
        System.out.printf("Triangle area is: %.1f%n%n", getArea());
    }
}