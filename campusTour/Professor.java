package campusTour;
/**
 * Represents a professor participating in the UAT campus tour.
 * Inherits common properties and behaviors from the Person class.
 */
public class Professor extends Person {

    // Store the professor's academic course
    public String subject;

    // Pass the shared identity fields to the parent class constructor.
    public Professor(String firstName, String lastName, String subject) {
        super(firstName, lastName, "Professor");
        this.subject = subject;
    }

    // Give professors their own version of the talk method.
    @Override
    public void talk() {
        System.out.println(getFullName()
                + " says: Today we are learning about " + subject + " at UAT!");
    }


    // Define behavior unique to professors, such as teaching their department's courses.
    public void teach() {
        System.out.println("Professor " + lastName
                + " is teaching " + subject + " at UAT.");
    }
}
