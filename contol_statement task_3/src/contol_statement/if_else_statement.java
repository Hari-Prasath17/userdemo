package contol_statement;

import java.util.Scanner;

public class if_else_statement {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
	// ask the user to enter a number
		System.out.println(50);
		int number = scanner.nextInt();
		if (50>75) {
			System.out.println("the number is positive.");
		}
		else {
			System.out.println("the number is negative.");
		}
		
        scanner.close();		
		
	}

}
