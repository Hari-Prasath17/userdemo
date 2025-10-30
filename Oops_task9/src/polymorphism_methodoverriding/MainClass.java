package polymorphism_methodoverriding;

public class MainClass {
	public static void main(String[] args) {
		Shape shape = new Shape();
		Shape circle = new Circle();
		Shape rectangle = new Rectangle();
		
		shape.draw();
		circle.draw();
		rectangle.draw();
		
		
	}

}
