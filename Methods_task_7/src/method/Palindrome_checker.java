package method;

public class Palindrome_checker {
	 public static boolean isPalindrome(int num) {
	        int original = num;
	        int reversed = 0;

	        while (num > 0) {
	            int digit = num % 10;     
	            reversed = reversed * 10 + digit;
	            num = num / 10;            
	        }

	        return original == reversed; // Check if original equals reversed
	    }

	    public static void main(String[] args) {
	        int number = 777;

	        if (isPalindrome(number)) {
	            System.out.println(number + " is a Palindrome.");
	        } else {
	            System.out.println(number + " is not a Palindrome.");
	        }
	    }
}
