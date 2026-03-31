class PassportUser {

    private int passportId;
    private String userName;
    private String nationality;
    private String passportNumber;
    private String dateOfIssue;
    private String expiryDate;
    private String placeOfIssue;

 
    public void setPassportId(int passportId){ 
	this.passportId = passportId;
	}
    public void setUserName(String userName){
	this.userName = userName; 
	}
    public void setNationality(String nationality){
	this.nationality = nationality; 
	}
    public void setPassportNumber(String passportNumber){ 
	this.passportNumber = passportNumber; 
	}
    public void setDateOfIssue(String dateOfIssue){ 
	this.dateOfIssue = dateOfIssue; 
	}
    public void setExpiryDate(String expiryDate){ 
	this.expiryDate = expiryDate; 
	}
    public void setPlaceOfIssue(String placeOfIssue){
	this.placeOfIssue = placeOfIssue; 
	}

   
    public int getPassportId(){
	return passportId; 
	}
    public String getUserName(){ 
	return userName; 
	}
    public String getNationality(){
	return nationality; 
	}
    public String getPassportNumber(){
	return passportNumber; 
	}
    public String getDateOfIssue(){
	return dateOfIssue; 
	}
    public String getExpiryDate(){
	return expiryDate; 
	}
    public String getPlaceOfIssue(){ 
	return placeOfIssue; 
	}
}