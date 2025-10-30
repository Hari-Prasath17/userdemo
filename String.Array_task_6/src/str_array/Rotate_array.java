package str_array;
import java.util.Scanner;
public class Rotate_array {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
	

        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter " + size + " elements: ");
        for(int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.print("Enter number of positions to rotate to the right: ");
        int k = scanner.nextInt();

        // Adjust k if greater than array size
        k = k % size;

        // Rotate the array
        for(int i = 0; i < k; i++) {
            int last = arr[size - 1];

            for(int j = size - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }

            arr[0] = last;
        }

        System.out.println("Array after right rotation:");
        for(int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        scanner.close();
	
	}
}
