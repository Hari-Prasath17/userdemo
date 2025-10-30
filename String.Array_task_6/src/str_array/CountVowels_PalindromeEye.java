package str_array;

import java.util.Scanner;

public class CountVowels_PalindromeEye {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
//vowels		
       System.out.println("Enter a string: ");
        String input = scanner.nextLine().toLowerCase(); // Convert to lowercase for easy checking

        int vowels = 0, consonants = 0;

        for(int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // Check if character is a letter
            if((ch >= 'a' && ch <= 'z')) {
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
		
//palindrome tests		
		
        System.out.println("Enter a string: ");
        
        String reverse = "";

        // Reverse the string
        for(int i = input.length() - 1; i >= 0; i--) {
            reverse += input.charAt(i);
        }

        // Check palindrome
        if(input.equals(reverse)) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }

		scanner.close();
			
	}

}
