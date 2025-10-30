package Constructor_overloading;

public class Person {
	// Fields
    String name;
    int age;

    // Default Constructor
    Person() {
        name = "Unknown";
        age = 0;
    }

    // Parameterized Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age : " + age);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {
        // Creating object using default constructor
        Person p1 = new Person();
        System.out.println("Details of p1 (default constructor):");
        p1.displayDetails();

        // Creating object using parameterized constructor
        Person p2 = new Person("Priyadharsini", 25);
        System.out.println("Details of p2 (parameterized constructor):");
        p2.displayDetails();
    }
}
