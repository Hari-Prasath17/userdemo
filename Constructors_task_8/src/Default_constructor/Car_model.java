package Default_constructor;

class Car_model {
	 // Fields
    String make;
    String model;
    int year;

    // Default Constructor
    Car_model() {
        make = "feb";
        model = "innova";
        year = 2012;
    }

    // Method to display car details
    void displayDetails() {
        System.out.println("Car Make : " + make);
        System.out.println("Car Model: " + model);
        System.out.println("Car Year : " + year);
    }

    public static void main(String[] args) {
        // Create object using default constructor
        Car_model myCar = new Car_model();

        // Call method to display details
        myCar.displayDetails();
    }

}
