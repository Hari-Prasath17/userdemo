package str_array;

import java.util.Scanner;

public class Count_characters_string {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a string:");
		String input = scanner.nextLine();
		
		int count = input.length();
		
		System.out.println("the number of characters in the string is:"+count);
		scanner.close();
			
	}

}
