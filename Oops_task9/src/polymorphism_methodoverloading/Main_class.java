package polymorphism_methodoverloading;

  public class Main_class {
     public static void main(String[] args) {
	
    	 // Creating object of Calculator class
         Calculator calc = new Calculator();

         // Calling overloaded methods
         System.out.println("Addition of two integers: " + calc.add(25, 50));
         System.out.println("Addition of three integers: " + calc.add(37, 102, 150));
         System.out.println("Addition of two double values: " + calc.add(12.5, 3.5));
    	
  }
}
