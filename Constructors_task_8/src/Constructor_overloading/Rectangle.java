package Constructor_overloading;

public class Rectangle {
	// Fields
    double length;
    double width;

    // Default Constructor
    Rectangle() {
        length = 5;
        width = 10;
    }

    // Parameterized Constructor
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate area
    double calculateArea() {
        return length * width;
    }

    public static void main(String[] args) {
        // Using default constructor
        Rectangle rect1 = new Rectangle();
        System.out.println("Area of rect1 (default constructor): " + rect1.calculateArea());

        // Using parameterized constructor
        Rectangle rect2 = new Rectangle(5, 3);
        System.out.println("Area of rect2 (parameterized constructor): " + rect2.calculateArea());
    }
	

}
