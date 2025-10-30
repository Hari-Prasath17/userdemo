package interface_1;

public class PaypalPayment implements Payment {
	@Override
	public void processPayment() {
		System.out.println("Processing Paypal payment...!");
	}

}
