package multilevel_inheritance;

public class Car2 extends Vehicle1 {
	String model;

    Car2(String brand, String model) {
        super(brand);
        this.model = model;
    }

    void displayModel() {
        displayBrand(); // calling parent class method
        System.out.println("Model: " + model);
    }

}
