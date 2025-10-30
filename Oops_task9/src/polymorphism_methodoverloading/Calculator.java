package polymorphism_methodoverloading;

public class Calculator {
	
	 // Method 1: Add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method 2: Add three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: Add two double values
    public double add(double a, double b) {
        return a + b;
    }

}
