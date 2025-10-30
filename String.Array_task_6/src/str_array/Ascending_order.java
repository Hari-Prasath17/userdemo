package str_array;

import java.util.Scanner;

public class Ascending_order {
    public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	
	
    System.out.print("Enter the size of the array: ");
    int size = scanner.nextInt();

    int[] arr = new int[size];

    System.out.println("Enter " + size + " elements: ");
    for(int i = 0; i < size; i++) {
        arr[i] = scanner.nextInt();
    }

    // Sorting the array in ascending order
    for(int i = 0; i < size; i++) {
        for(int j = i + 1; j < size; j++) {
            if(arr[i] > arr[j]) {
                // Swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }

    // Display sorted array
    System.out.println("Array in Ascending Order:");
    for(int i = 0; i < size; i++) {
        System.out.print(arr[i] + " ");
    }
    	scanner.close();
     	
  }
}
