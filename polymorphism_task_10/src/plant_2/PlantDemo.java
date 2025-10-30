package plant_2;

public class PlantDemo {
	public static void main(String[] args) {
		Plant plant1 = new Flower();
        Plant plant2 = new Tree();
        Plant plant3 = new Cactus();

        plant1.grow();
        plant2.grow();
        plant3.grow();
	}

}
