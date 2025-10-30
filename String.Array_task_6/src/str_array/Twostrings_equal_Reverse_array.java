package str_array;

import java.util.Scanner;

public class Twostrings_equal_Reverse_array {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
//check if two strings are equal
		  System.out.println("Enter first string: ");
	        String str1 = scanner.nextLine();

	        System.out.println("Enter second string: ");
	        String str2 = scanner.nextLine();

	        // Check equality using equals() method
	        if(str1.equals(str2)) {
	            System.out.println("Both strings are equal.");
	        } else {
	            System.out.println("Strings are not equal.");
	        }

// reverse a array
	        System.out.print("Enter the size of the array: ");
	        int size = scanner.nextInt();

	        int[] arr = new int[size];

	        System.out.println("Enter " + size + " elements: ");
	        for(int i = 0; i < size; i++) {
	            arr[i] = scanner.nextInt();
	        }

	        System.out.println("Reversed Array: ");
	        for(int i = size - 1; i >= 0; i--) {
	            System.out.print(arr[i] + " ");
	        }
	        
	        scanner.close();
	}

}
