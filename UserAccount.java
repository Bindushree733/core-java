class UserAccount {

    private int userId;
    private String userName;
    private String email;
    private String password;
    private String phoneNumber;
    private String accountType;
    private String createdDate;

   
    public void setUserId(int userId){ 
	this.userId = userId;
	}
    public void setUserName(String userName){ 
	this.userName = userName;
	}
    public void setEmail(String email){ 
	this.email = email; 
	}
    public void setPassword(String password){ 
	this.password = password;
	}
    public void setPhoneNumber(String phoneNumber){
	this.phoneNumber = phoneNumber;
	}
    public void setAccountType(String accountType){
	this.accountType = accountType;
	}
    public void setCreatedDate(String createdDate){
	this.createdDate = createdDate;
	}

    
    public int getUserId(){
	return userId; 
	}
    public String getUserName(){ 
	return userName; 
	}
    public String getEmail(){
	return email; 
	}
    public String getPassword(){
	return password;
	}
    public String getPhoneNumber(){
	return phoneNumber; 
	}
    public String getAccountType(){
	return accountType; 
	}
    public String getCreatedDate(){ 
	return createdDate; 
	}
}
