package str_array;
import java.util.Scanner;

public class Merge_Arrays {
public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	 System.out.print("Enter the size of the first array: ");
     int size1 = scanner.nextInt();
     int[] arr1 = new int[size1];

     System.out.println("Enter " + size1 + " elements for the first array:");
     for(int i = 0; i < size1; i++) {
         arr1[i] = scanner.nextInt();
     }

     // Input size of second array
     System.out.print("Enter the size of the second array: ");
     int size2 = scanner.nextInt();
     int[] arr2 = new int[size2];

     System.out.println("Enter " + size2 + " elements for the second array:");
     for(int i = 0; i < size2; i++) {
         arr2[i] = scanner.nextInt();
     }

     // Create merged array
     int[] merged = new int[size1 + size2];

     // Copy elements of first array
     for(int i = 0; i < size1; i++) {
         merged[i] = arr1[i];
     }

     // Copy elements of second array
     for(int i = 0; i < size2; i++) {
         merged[size1 + i] = arr2[i];
     }

     // Display merged array
     System.out.println("Merged Array:");
     for(int i = 0; i < merged.length; i++) {
         System.out.print(merged[i] + " ");
     }

     scanner.close();
	
   }
}
