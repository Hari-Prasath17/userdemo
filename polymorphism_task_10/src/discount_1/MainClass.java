package discount_1;

public class MainClass {
	public static void main(String[] args) {
		 DiscountCalculator dc = new DiscountCalculator();

	        double finalPrice1 = dc.discount(1000, 10);        // 10% discount
	        double finalPrice2 = dc.discount(800, 50);         // ₹50 fixed discount
	        double finalPrice3 = dc.discount(500, 5, 3);       // 5% discount for 3 items

	  System.out.println("Price after 10% discount: ₹" + finalPrice1);
	  System.out.println("Price after fixed discount: ₹" + finalPrice2);
	  System.out.println("Total price after qty discount: ₹" + finalPrice3);
	}

}
