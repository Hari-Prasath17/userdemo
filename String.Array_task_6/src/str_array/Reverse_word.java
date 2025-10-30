package str_array;

import java.util.Scanner;

public class Reverse_word {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a sentence: ");
        String sentence = scanner.nextLine();

        String[] words = sentence.split(" "); // Split sentence into words
        String reversedSentence = "";

        for(String word : words) {
            String reversedWord = "";

            // Reverse the current word
            for(int i = word.length() - 1; i >= 0; i--) {
                reversedWord += word.charAt(i);
            }

            reversedSentence += reversedWord + " ";
        }

        System.out.println("Sentence after reversing each word:");
        System.out.println(reversedSentence.trim());

        scanner.close();
	
	}

}
