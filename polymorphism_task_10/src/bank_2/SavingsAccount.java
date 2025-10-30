package bank_2;

public class SavingsAccount extends BankAccount {
	 SavingsAccount(double balance) {
	        super(balance);
	    }

	    @Override
	    double calculateInterest() {
	        return balance * 0.04; // 4% interest
	    }

}
