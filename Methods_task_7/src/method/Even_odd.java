package method;

public class Even_odd {
	   public static void checkEvenOdd(int num) {
	        if (num % 2 == 0) {
	            System.out.println(num + " is Even.");
	        } else {
	            System.out.println(num + " is Odd.");
	        }
	    }

	    public static void main(String[] args) {
	        int number = 8;

	        
	        checkEvenOdd(number);
	    }

}
