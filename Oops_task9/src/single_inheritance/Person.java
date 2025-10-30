package single_inheritance;

public class Person {
	String name;
    int age;

    // Constructor to initialize Person details
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person info
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

}
