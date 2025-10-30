package bank_2;

public class MainClass {
	public static void main(String[] args) {
		 BankAccount savings = new SavingsAccount(10000);
	        BankAccount current = new CurrentAccount(10000);

	        System.out.println("Savings Account Interest: " + savings.calculateInterest());
	        System.out.println("Current Account Interest: " + current.calculateInterest());
	}

}
