package polymorphism_methodoverriding;

public class Rectangle extends Shape{
	
	@Override
	void draw() {
		System.out.println("Drawing Rectangle");
	}
}
