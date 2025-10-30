package abstraction3;

public class Square extends Shape {
	 double side;

	    // Constructor
	    Square(double side) {
	        this.side = side;
	    }

	    // Implement abstract method
	    @Override
	    double calculateArea() {
	        return side * side;
	    }
	
}
