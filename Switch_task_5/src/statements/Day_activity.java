package statements;
import java.util.Scanner;
public class Day_activity {
	 public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.println("Enter a day of the week (1 for Monday, 2 for Tuesday, ..., 7 for Sunday): ");
	        int day = scanner.nextInt();

	        switch(day) {
	            case 1:
	                System.out.println("Monday: Go for a morning jog.");
	                break;
	            case 2:
	                System.out.println("Tuesday: Attend a cooking class.");
	                break;
	            case 3:
	                System.out.println("Wednesday: Go to the gym.");
	                break;
	            case 4:
	                System.out.println("Thursday: Read a book.");
	                break;
	            case 5:
	                System.out.println("Friday: Watch a movie.");
	                break;
	            case 6:
	                System.out.println("Saturday: Go hiking.");
	                break;
	            case 7:
	                System.out.println("Sunday: Relax and meditate.");
	                break;
	            default:
	                System.out.println("Invalid input! Please enter a number between 1 and 7.");
	        }

	        scanner.close();
	    }
}
