package interface_1;

public class PaymentTest {
	public static void main(String[] args) {
		 Payment creditCard = new CreditCardPayment();
	        Payment paypal = new PaypalPayment();

	        creditCard.processPayment();  // Output: Processing credit card payment...
	        paypal.processPayment();      // Output: Processing PayPal payment...
	}

}
