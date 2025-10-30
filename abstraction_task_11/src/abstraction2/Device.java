package abstraction2;

public abstract class Device {
	
	abstract void turnOn();

}
// Smartphone subclass
class Smartphone extends Device {
    @Override
    void turnOn() {
        System.out.println("Smartphone is turning on with a welcome screen!");
    }
}

// Laptop subclass
class Laptop extends Device {
    @Override
    void turnOn() {
        System.out.println("Laptop is booting up with the operating system!");
    }
}