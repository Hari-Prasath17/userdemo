package Hybird_inheritance;

public class Car extends Vehicle implements Engine {
	@Override
    public void start() {
        System.out.println("Car engine started...");
    }

    void display() {
        start();  // calling interface method
        run();    // calling parent class method
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.display();
    }

}
