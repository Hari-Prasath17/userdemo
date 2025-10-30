package volume_calculate_1;

public class MainClass {
	public static void main(String[] args) {
		VolumeCalculator vc = new VolumeCalculator();

        double cubeVolume = vc.volume(8.0);               // Cube
        double prismVolume = vc.volume(5.0, 7.0, 3.0);    // Rectangular Prism
        double sphereVolume = vc.volume(5);               // Sphere

        System.out.println("Volume of Cube: " + cubeVolume);
        System.out.println("Volume of Rectangular Prism: " + prismVolume);
        System.out.println("Volume of Sphere: " + sphereVolume);
	}

}
