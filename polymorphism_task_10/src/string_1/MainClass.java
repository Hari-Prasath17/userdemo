package string_1;

public class MainClass {
public static void main(String[] args) {
	
	
	StringConcatenator sc = new StringConcatenator();

    String result1 = sc.concat("Breaking", "Bad");
    String result2 = sc.concat("Age: ", 25);
    String result3 = sc.concat("Price: ₹", 499.99);
    String result4 = sc.concat("Say ", "My ", "Name");

    System.out.println(result1);
    System.out.println(result2);
    System.out.println(result3);
    System.out.println(result4);
	
}
}
