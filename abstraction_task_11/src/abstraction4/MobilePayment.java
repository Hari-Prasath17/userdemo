package abstraction4;

public class MobilePayment extends Payment {
	@Override
	void makePayment() {
		System.out.println("Payment made through Mobile Payment app successfully!");
	}

}
