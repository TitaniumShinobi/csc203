package campusTour;
/**
 * Represents a person participating in the UAT campus tour.
 * Stores the person's first name, last name, title, and location.
 * Provides shared methods for talking, eating, and sleeping.
 * Uses public getter and setter methods to manage the private location.
 * Serves as the parent class for Student and Professor,
 * which inherit its properties and behaviors.
 */

public class Person {

    // Public identity properties required by the assignment. 
    public String firstName;
    public String lastName;
    public String title;

    // Private location can only be changed through this class's setter method.
    private String location;

    // Initialize the person's identity and assign their starting location.
    public Person(String firstName, String lastName, String title) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.location = "Campus Entrance";
    }

    // Return the person's complete name for display.
    public String getFullName() {
        return title + " " + firstName + " " + lastName;
    }

    // Allow the person to speak.
    public void talk() {
        System.out.println(getFullName()
                + " says: Welcome to UAT!");
    }

    // Represent a meal break.
    public void eat() {
        System.out.println(getFullName()
                + " is taking a meal break.");
    }

    // Represent resting after a long day.
    public void sleep() {
        System.out.println(getFullName()
                + " heads home to get some sleep.");
    }

    // Read the private location without exposing the field directly.
    public String getLocation() {
        return location;
    }

    // Update the private location through this class's setter method.
    public void setLocation(String newLocation) {
        if (newLocation != null && !newLocation.isBlank()) {
            this.location = newLocation;
        } else {
            System.out.println("Invalid location: " + newLocation);
        }
    }
}