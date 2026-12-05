package campusTour;

import java.util.Scanner;

/**
 * CSC203 - Assignment 4.1
 * UAT: A Day on Campus
 * 
 * An interactive simulation of a day on the UAT campus, featuring students and professors.
 * This simulation demonstrates object-oriented programming concepts such as inheritance and polymorphism.
 */
public class Main {
    
    public static void main(String[] args) {
        
        // Create a Scanner to read input from the keyboard.
        Scanner scanner = new Scanner(System.in);

        // Introduce the player to the campus experience
        System.out.println("==================================");
        System.out.println("       UAT: A DAY ON CAMPUS");
        System.out.println("==================================");
        System.out.println("Welcome to the University of Advancing Technology!");

        // Ask the user to identify their student character
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine().trim();

        // Reject an empty first name
        while (firstName.isEmpty()) {
            System.out.print("First name cannot be empty. Please enter your first name: ");
            firstName = scanner.nextLine().trim();
        }

        // Ask for last name
        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine().trim();

        // Reject an empty last name
        while (lastName.isEmpty()) {
            System.out.print("Last name cannot be empty. Please enter your last name: ");
            lastName = scanner.nextLine().trim();
        }

        // Ask for major
        System.out.print("Enter your major: ");
        String major = scanner.nextLine().trim();

        // Reject an empty major
        while (major.isEmpty()) {
            System.out.print("Major cannot be empty. Please enter your major: ");
            major = scanner.nextLine().trim();
        }

        // Create a Student object using the supplied name.
        Student player = new Student (
                firstName,
                lastName,
                major
        );

        // Create a professor who teaches a subject
        Professor professor = new Professor(
            "Alex",
            "Morgan",
            "Object-Oriented Programming"
        );

        // Create an additional student for the campus.
        Student classmate = new Student(
            "Jordan",
            "Rivera",
            "Game Programming"
        );

        // Store the campus characters using their shared parent type.
        Person[] campusPeople = {player, classmate, professor};

        // Show the player's initial location and greeting.
        System.out.println("\nHello " + player.getFullName() + "!");
        System.out.println("You are majoring in " + player.major);
        System.out.println("Location: " + player.getLocation());
        System.out.println("You are now on the UAT campus.");

        // Each activity advances the simulated day.
        int activities = 0;
        final int maxActivities = 5;
        boolean finished = false;

        // Keep the campus menu active until the day ends.
        while (!finished && activities < maxActivities) {
         
            // Display an accessible numbered menu.
            System.out.println("\n---------- CAMPUS MENU ----------");
            System.out.println("Activities: " + activities
                    + "/" + maxActivities);
            System.out.println("Location: " + player.getLocation());
            System.out.println("1. Attend class");
            System.out.println("2. Study in library");
            System.out.println("3. Meet classmates");
            System.out.println("4. Visit cafeteria");
            System.out.println("5. View campus directory");
            System.out.println("6. Go home");
            System.out.print("Choose an activity: ");

            // Read input as text so invalid characters won't crash the program.
            String choice = scanner.nextLine().trim();

            // Assume an activity was completed unless the menu choice indicates otherwise.
            boolean completedActivity = true;

            // Activate the selected activity based on user choice.
            switch (choice) {

                case "1":
                    // Move the student and the professor to the classroom
                    player.setLocation("Classroom");
                    professor.setLocation("Classroom");
                    System.out.println("\nYou are attending class...");

                    // Show the professor's specialized behaviors.
                    professor.talk();
                    professor.teach();

                    System.out.println("You are now in the classroom.");
                    break;

                case "2":
                    // Change the player's location through the setter.
                    player.setLocation("University Library");

                    // Call the Student-specific study method.
                    player.study();
                    System.out.println("You are studying in the library.");
                    break;

                case "3":
                    // Create an interaction with another student.
                    player.setLocation("Student Lounge");
                    classmate.setLocation("Student Lounge");

                    System.out.println("You meet "
                            + classmate.getFullName() + " in the student lounge.");
                    classmate.talk();

                    System.out.println("You are now in the student lounge.");
                    break;

                case "4":
                    // Demonstrate inherited eating behavior.
                    player.setLocation("Campus Cafeteria");
                    player.eat();

                    System.out.println("You are now in the campus cafeteria.");
                    break;

                case "5":
                    // Display all campus people using the Person array.
                    System.out.println("\nCAMPUS DIRECTORY");
                    
                    for (Person person : campusPeople) {
                        System.out.println(person.getFullName()
                            + " | " + person.getLocation());
                        person.talk();
                    }

                    // Directory viewing does not use an activity.
                    completedActivity = false;
                    break;

                case "6":
                    // Allow the player to end the simulation early.
                    finished = true;
                    completedActivity = false;
                    break;

                default:
                    // Reject invalid entries without ending the program.
                    System.out.println("\nInvalid choice. Please try again.");
                    completedActivity = false;
                    break;
            }

            // Count only completed activities.
            if (completedActivity) {
                activities++;
            }
        }

        // Finish the day by demonstrating inherited sleeping behavior.
        player.setLocation("Home");

        System.out.println("\n==================================");
        System.out.println("         CAMPUS DAY COMPLETE");
        System.out.println("==================================");
        System.out.println("Student: " + player.getFullName());
        System.out.println("Activities completed: " + activities);
        System.out.println("Final location: " + player.getLocation());

        player.sleep();

        System.out.println("You are now at home. Thanks for touring UAT!");

        // Release the input resource when the program ends.
        scanner.close();
    }
}
