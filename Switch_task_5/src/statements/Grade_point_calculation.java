package statements;

import java.util.Scanner;

public class Grade_point_calculation {
     public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your letter grade(A,B,C,D,F): ");
		char grade = sc.next().toUpperCase().charAt(0);
		
		double gradePoint;
		
		switch(grade) {
        case 'A':
            gradePoint = 4.0;
            break;
        case 'B':
            gradePoint = 3.0;
            break;
        case 'C':
            gradePoint = 2.0;
            break;
        case 'D':
            gradePoint = 1.0;
            break;
        case 'F':
            gradePoint = 0.0;
            break;
        default:
            gradePoint = -1; // Invalid grade
    }

		  if(gradePoint != -1) {
	            System.out.println("The grade point for " + grade + " is: " + gradePoint);
	        } else {
	            System.out.println("Invalid grade entered! Please enter A, B, C, D, or F.");
	        }

	        sc.close();			
	}
}
