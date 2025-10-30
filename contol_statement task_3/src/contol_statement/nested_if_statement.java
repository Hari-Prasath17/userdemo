package contol_statement;

public class nested_if_statement {
	public static void main(String[] args) {
		
		int number = 85;
        
		if (number >= 0) {
			
            if (number == 0) {
            	
                System.out.println("The number is zero.");
            }
            else {
                System.out.println("The number is positive.");
            }
        }
		else {
            System.out.println("The number is negative.");
        }
	}

}
