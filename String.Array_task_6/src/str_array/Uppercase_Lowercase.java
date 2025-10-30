package str_array;

import java.util.Scanner;

public class Uppercase_Lowercase {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a string:");
		String input = scanner.nextLine();
		
		//convert to uppercase
		
		String uppercaseString = input.toUpperCase();
		System.out.println("Uppercase:" + uppercaseString);
		
		System.out.println("Enter a string:");
	
		//convert to lowercase
		
		String lowercaseString = input.toLowerCase();
		System.out.println("Lowercase:" + lowercaseString);
		
		scanner.close();
	
	}
}
