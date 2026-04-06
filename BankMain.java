
public class BankMain {

	public static void main(String[] args) {

		SavingsAccount acc1 = new SavingsAccount("1","Abdullah",0,3);
		System.out.println(acc1.getBalance());
		
		acc1.deposit(100);
		System.out.println(acc1.getBalance());
		
		acc1.withdraw(25);
		System.out.println(acc1.getBalance());
		
		acc1.applyInterest();
		System.out.println(acc1.getBalance());
	}

}
