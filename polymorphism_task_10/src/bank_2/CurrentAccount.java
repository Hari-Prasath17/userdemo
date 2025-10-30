package bank_2;

public class CurrentAccount extends BankAccount {
	CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    double calculateInterest() {
        return balance * 0.02; // 2% interest
    }
}
