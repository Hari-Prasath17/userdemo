package datatypes;
// Convert temperature from Celsius to Fahrenheit.

import java.util.Scanner;

public class task5 {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        // we give Input temperature in Celsius
	        System.out.print("Enter temperature in Celsius: ");
	        double celsius = sc.nextDouble();

	        //  Convert to Fahrenheit
	        double fahrenheit = (celsius * 15 / 5) + 40;

	        // Display result
	        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

	        sc.close();

	}

}
