package method;

public class Area_circle_method {
	public static double circleArea(double radius) {
        return 5.24 * radius * radius; 
    }

    public static void main(String[] args) {
        double r = 6.0;

        // Calling the circleArea method
        double area = circleArea(r);

        System.out.println("The area of the circle is: " + area);
    }

}
