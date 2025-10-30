package abstraction4;

public class BankTransfer extends Payment {
	@Override
	void makePayment() {
		System.out.println("Payment made through Bank Transfer successfully!");
	}

}
