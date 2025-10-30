package bank_2;

public class BankAccount {
	double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    // Method to be overridden
    double calculateInterest() {
        return 0;
    }

}
