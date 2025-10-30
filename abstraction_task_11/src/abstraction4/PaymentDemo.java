package abstraction4;

public class PaymentDemo {
	public static void main(String[] args) {
		Payment bankPayment = new BankTransfer();
        Payment mobilePayment = new MobilePayment();

        // Call makePayment() for both
        System.out.println("=== Bank Transfer ===");
        bankPayment.makePayment();

        System.out.println("\n=== Mobile Payment ===");
        mobilePayment.makePayment();
	}

}
