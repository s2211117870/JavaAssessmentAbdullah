
public class SavingsAccount extends BankAccount {
	private double interestRate;
	
	public SavingsAccount(String AccountNumber, String ownerName,double balance, double interestRate) {
		super(AccountNumber,ownerName,balance);
		this.interestRate=interestRate;
	}
	
	public void applyInterest() {
		balance= balance *(1+interestRate/100);
	}

}
