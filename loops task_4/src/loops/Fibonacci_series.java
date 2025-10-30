package loops;

public class Fibonacci_series {
	public static void main(String[] args) {
		int n1 = 0, n2 = 1, n3;
		System.out.println("first 10 fibonacci numbers:");
		
		for(int i=1; i<=17; i++) {
			System.out.println(n1 +" ");
			n3 = n1 + n2;
			n1 = n2;
			n2 = n3;
		}
	}

}
