
public class BankAccount {

	private String accountNumber;
	private String ownerName;
	protected double balance;
	
	public BankAccount (String accountNumber,String ownerName,double balance) {
		this.accountNumber=accountNumber;
		this.ownerName=ownerName;
		this.balance=balance; 
	}
	
	public void deposit(double amount) {
		if (amount > 0) {
			balance+=amount;
		}
		else
			System.out.println("invalid deposit amount");
	}
	
	public void withdraw(double amount) {
		if (amount>0) {
			if (amount<balance)
				balance-=amount;
			else
				System.out.println("not enough balance");
		}
		else
			System.out.println("invalid withdrawal amount");
	}
	
	public double getBalance() {
		return this.balance;
	}
	
}
