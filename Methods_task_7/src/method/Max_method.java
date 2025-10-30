package method;

public class Max_method {
	public static int max(int a, int b) {
		if(a > b) {
			return a;
		}
		else {
			return b;
		}
	}
public static void main(String[] args) {
	int num1 = 20;
	int num2 = 55;
	int result = max(num1, num2);
	System.out.println("The maximum number is: " + result);
	
   }

}
