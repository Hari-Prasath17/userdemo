package str_array;

import java.util.Scanner;

public class Maximum_minimun {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
	
// Minimum Element in an Array
		
		System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter " + size + " elements: ");
        for(int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int min = arr[0]; // Assume first element is smallest

        for(int i = 1; i < size; i++) {
            if(arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("The minimum element in the array is: " + min);

		
 //Maximum Element in an array
		
        System.out.print("Enter the size of the array: ");

        System.out.println("Enter " + size + " elements: ");
        for(int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        int max = arr[0]; // Assume first element is largest

        for(int i = 1; i < size; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("The maximum element in the array is: " + max);

		scanner.close();	
	}

}
