package abstraction2;

public class MainClass {
	public static void main(String[] args) {
		 Device smartphone = new Smartphone();
	        Device laptop = new Laptop();

	        
	        System.out.println("=== Smartphone ===");
	        smartphone.turnOn();

	        System.out.println("\n=== Laptop ===");
	        laptop.turnOn();
	}

}
