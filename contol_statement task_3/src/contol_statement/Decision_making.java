package contol_statement;

import java.util.Scanner;

public class Decision_making {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		// user to give a input
		System.out.println(17);
		int number = input.nextInt();
		//check if the number is positive using if statement
		if ( 17 > 0) {
			System.out.println("the number is positive.");
		}
		input.close();	
	}

}
