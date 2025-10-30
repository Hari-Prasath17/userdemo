package Encapsulation;

public class MainClass {
	public static void main(String[] args) {
		// Creating BankAccount object
        BankAccount account = new BankAccount("ACC5821", 35000);

        // Using public methods to access balance
        System.out.println("Current Balance: " + account.getBalance());

        // Deposit Money
        account.deposit(3700);
        System.out.println("Balance after deposit: " + account.getBalance());

        // Withdraw Money
        account.withdraw(1500);
        System.out.println("Balance after withdrawal: " + account.getBalance());
	}

}
