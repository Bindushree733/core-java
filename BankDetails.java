class BankDetails {

    private int accountNumber;
    private String accountHolderName;
    private String bankName;
    private String branchName;
    private String ifscCode;
    private double balance;
    private String accountType;

    
    public void setAccountNumber(int accountNumber){
	this.accountNumber = accountNumber; 
	}
    public void setAccountHolderName(String accountHolderName){ 
	this.accountHolderName = accountHolderName; 
	}
    public void setBankName(String bankName){
	this.bankName = bankName;
	}
    public void setBranchName(String branchName){
	this.branchName = branchName; 
	}
    public void setIfscCode(String ifscCode){
	this.ifscCode = ifscCode; 
	}
    public void setBalance(double balance){
	this.balance = balance; 
	}
    public void setAccountType(String accountType){
	this.accountType = accountType; 
	}

   
    public int getAccountNumber(){
	return accountNumber; 
	}
    public String getAccountHolderName(){
	return accountHolderName; 
	}
    public String getBankName(){
	return bankName; 
	}
    public String getBranchName(){
	return branchName; 
	}
    public String getIfscCode(){
	return ifscCode; 
	}
    public double getBalance(){
	return balance; 
	}
    public String getAccountType(){
	return accountType; 
	}
}