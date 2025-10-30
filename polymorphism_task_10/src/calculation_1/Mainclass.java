package calculation_1;

public class Mainclass {
	public static void main(String[] args) {
		
		SumCalculator calculator = new SumCalculator();

        int intSum = calculator.sum(10, 20);            // int + int
        double doubleSum = calculator.sum(5.5, 4.5);    // double + double
        double mixSum1 = calculator.sum(10, 5.5);       // int + double
        double mixSum2 = calculator.sum(7.5, 15);       // double + int

        System.out.println("Sum of two integers: " + intSum);
        System.out.println("Sum of two doubles: " + doubleSum);
        System.out.println("Sum of int and double: " + mixSum1);
        System.out.println("Sum of double and int: " + mixSum2);
		
	}

}
