package datatypes;
//Write a program to swap two numbers using a temporary variable.

public class task2 {
	public static void main(String[] args) {
		// we take two number values 
		int num1=3417;
		int num2=5821;
		int temp = num1;
		num1 = num2;
		num2 = temp;
		
		System.out.println("Before swapping");
		System.out.println("num1="+num2);
		System.out.println("num2="+num1);

		System.out.println("After swapping");
		System.out.println("num1= "+num1);
		System.out.println("num2="+num2);
	}

}
