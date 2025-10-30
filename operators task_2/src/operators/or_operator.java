package operators;

public class or_operator {
public static void main(String[] args) {
	 int age = 20;
     boolean hasPermission = false;

     // Using OR operator
     if (age >= 18 || hasPermission) {
         System.out.println("Access granted.");
     } 
     else {
         System.out.println("Access denied.");
     }

   }
}