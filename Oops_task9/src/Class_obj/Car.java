package Class_obj;

public class Car {
	String make;
    String model;
    int year;

    // Constructor to initialize values
    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        
    }
}
