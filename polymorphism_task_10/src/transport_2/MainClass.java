package transport_2;

public class MainClass {
	public static void main(String[] args) {
		 TransportDemo demo = new TransportDemo();

	        Vehicle car = new Car();
	        Vehicle bike = new Bike();
	        Vehicle boat = new Boat();

	        // Calling separate method
	        demo.showMovement(car);
	        demo.showMovement(bike);
	        demo.showMovement(boat);
		
	}

}
