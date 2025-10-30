package method;

public class Prime_method {
	 public static boolean isPrime(int num) {
	        if (num <= 1) {
	            return false; // 0, 1 and negative numbers are not prime
	        }

	        for (int i = 2; i <= num / 2; i++) {
	            if (num % i == 0) {
	                return false; // Not prime if divisible
	            }
	        }

	        return true; // Prime number
	    }

	    public static void main(String[] args) {
	        int number = 29;

	        if (isPrime(number)) {
	            System.out.println(number + " is Prime.");
	        } else {
	            System.out.println(number + " is Not Prime.");
	        }
	    }

}
