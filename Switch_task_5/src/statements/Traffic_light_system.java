package statements;

import java.util.Scanner;

public class Traffic_light_system {
         public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      System.out.println("Traffic Light Simulation");
      System.out.println("Enter a color (red,yellow,green): ");
     
    String color = sc.nextLine().toLowerCase();

     switch(color) {
     case "red":
         System.out.println("STOP! Wait for green light.");
         break;
     case "yellow":
         System.out.println("CAUTION! Prepare to stop.");
         break;
     case "green":
         System.out.println("GO! You can move.");
         break;
     default:
         System.out.println("Invalid color! Please enter red, yellow, or green.");
       }

         sc.close();
         
         
  }
        
}
