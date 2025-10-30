package statements;

import java.util.Scanner;

public class Simple_vending_machine {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Welcome to the Vending Machine!");
        System.out.println("Select a product:");
        System.out.println("1. Chips");
        System.out.println("2. Soda");
        System.out.println("3. Candy");
        System.out.print("Enter your choice (1-3): ");
        
        
        int choice = sc.nextInt();
        
        switch(choice) {
        case 1:
        	System.out.println("you selected Chips.");
        	break;
        case 2:
        	System.out.println("you selected Soda.");
        	break;
        case 3:
        	System.out.println("you selected Candy.");
        	break;
        default:
        	System.out.println("Invalid selectional! please choose 1, 2, or 3.");
        }
       sc.close(); 
      
      }
      	
}
	

