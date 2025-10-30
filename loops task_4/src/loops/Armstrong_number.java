package loops;

import java.util.Scanner;

public class Armstrong_number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number (n):");
		int N = sc.nextInt();
		System.out.println("Armstrong numbers up to " + N + "are:");
		
		for (int num =1; num<=N; num++) {
			int temp = num;
			int sum = 0;
			
			int digits = String.valueOf(num).length();
			
			while(temp > 0) {
				int digit = temp % 10;
				sum+=Math.pow(digit,digits);
				temp /=10;
			}
			if (sum == num) {
				System.out.println(num + " ");
			}
			
		}
		sc.close();
	}

}
