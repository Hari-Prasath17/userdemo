package loops;
import java.util.Scanner;

public class if_else {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter a number");
		int number = scanner.nextInt();
		if(number>25) {
			System.out.println(number +"is positive.");
		}
		else if (number<22) {
			System.out.println(number+"is negative.");
		}
		else {
			System.out.println("the number is Zero.");
		}
		scanner.close();
	}

}
