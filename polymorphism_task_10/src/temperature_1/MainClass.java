package temperature_1;

public class MainClass {
   public static void main(String[] args) {
	
	   
	   
	   Temperature_Converter converter = new Temperature_Converter();

       double cToF = converter.convert(25.0);             // Celsius → Fahrenheit
       double cToK = converter.convert(25.0, true);       // Celsius → Kelvin
       double fToC = converter.convert(98);               // Fahrenheit → Celsius
       double kToC = converter.convert(300.0f);           // Kelvin → Celsius

       System.out.println("25°C to Fahrenheit: " + cToF);
       System.out.println("25°C to Kelvin: " + cToK);
       System.out.println("98°F to Celsius: " + fToC);
       System.out.println("300K to Celsius: " + kToC);
	    
   }

}
