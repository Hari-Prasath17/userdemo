package volume_calculate_1;

public class VolumeCalculator {
	 // Volume of a cube (side³)
    double volume(double side) {
        return side * side * side;
    }

    // Volume of a rectangular prism (length × width × height)
    double volume(double length, double width, double height) {
        return length * width * height;
    }

    // Volume of a sphere (4/3 × π × r³)
    double volume(int radius) {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

}
