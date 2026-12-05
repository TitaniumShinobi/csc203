package campusTour;
/**
 * Represents a student participating in the UAT campus tour.
 * Inherits common properties and behaviors from the Person class.
 */
public class Student extends Person {

    // Store the student's academic program
    public String major;

    // Pass the shared identity fields to the parent class constructor.
    public Student(String firstName, String lastName, String major) {
        super(firstName, lastName, "Student");
        this.major = major;
    }

    // Give students their own version of the talk method.
    @Override
    public void talk() {
        System.out.println(getFullName()
                + " says: I am studying " + major + " at UAT!");
    }

    // Define behavior unique to students, such as studying their major.
    public void study() {
        System.out.println(getFullName()
                + " is studying " + major + " at UAT.");
    }
}