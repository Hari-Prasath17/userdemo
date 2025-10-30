package multilevel_inheritance;

public class Electric_car3 extends Car2 {
	int batteryCapacity;

    Electric_car3(String brand, String model, int batteryCapacity) {
        super(brand, model);
        this.batteryCapacity = batteryCapacity;
    }

    void displayElectric_car3Info() {
        displayModel();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }

    public static void main(String[] args) {
        Electric_car3 ec = new Electric_car3("HYUNDAI", "IONIQ5 ", 100);
        ec.displayElectric_car3Info();
    }
} 
