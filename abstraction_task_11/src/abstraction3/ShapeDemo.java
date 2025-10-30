package abstraction3;

public class ShapeDemo {
	public static void main(String[] args) {
		// Create objects of Circle and Square
        Shape circle = new Circle(3.2);
        Shape square = new Square(7.5);

        // Display results
        System.out.println("=== Shape Areas ===");
        System.out.println("Circle Area: " + circle.calculateArea());
        System.out.println("Square Area: " + square.calculateArea());
	}

}
