package operators;

public class Ternary_Operator {
	public static void main(String[] args) {
		
		
		//  Minimum of Three Numbers
        int a = 10, b = 20, c = 5;
        int min = (a < b) ? ((a < c) ? a : c) : ((b < c) ? b : c);
        System.out.println("Minimum number is: " + min);

        //  Check Even or Odd
        int num = 7;
        String evenOdd = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println(num + " is " + evenOdd);

        //  Grade Assignment (Nested Ternary)
        int score = 82;
        String grade = (score >= 90) ? "A" :
                       (score >= 80) ? "B" :
                       (score >= 70) ? "C" :
                       (score >= 60) ? "D" : "F";
        System.out.println("Grade: " + grade);

        //  Positive or Negative
        int number = -15;
        String result = (number >= 0) ? "Positive" : "Negative";
        System.out.println(number + " is " + result);

        //  Absolute Value
        int value = -25;
        int abs = (value < 0) ? -value : value;
        System.out.println("Absolute value: " + abs);

        //  Leap Year Check
        int year = 2024;
        String leapYear = 
            ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) 
            ? "Leap Year" 
            : "Not a Leap Year";
        System.out.println(year + " is a " + leapYear);
		

	}

}
