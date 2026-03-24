class BankAccountExecutor{
	public static void main(String[] args){
		BankAccount bank=new Savingsaccount();
		
		double availableBalnce=bank.getBalance();
		System.out.println("the avialable balance is"+availableBalnce);
		
		bank.credit(5688.00);
		
		availableBalnce=bank.getBalance();
		System.out.println("the current balance is"+availableBalnce);
		
		bank.debit(200.00);
		 availableBalnce=bank.getBalance();
		System.out.println("the current balance is"+availableBalnce);
		
	}
}

