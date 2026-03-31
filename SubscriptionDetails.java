class SubscriptionDetails {

    private int subscriptionId;
    private String userName;
    private String planName;
    private double price;
    private String startDate;
    private String endDate;
    private String paymentMode;

  
    public void setSubscriptionId(int subscriptionId){ 
	this.subscriptionId = subscriptionId; 
	}
    public void setUserName(String userName){
	this.userName = userName; 
	}
    public void setPlanName(String planName){
	this.planName = planName; 
	}
    public void setPrice(double price){
	this.price = price; 
	}
    public void setStartDate(String startDate){
	this.startDate = startDate; 
	}
    public void setEndDate(String endDate){
	this.endDate = endDate;
	}
    public void setPaymentMode(String paymentMode){
	this.paymentMode = paymentMode; 
	}

 
    public int getSubscriptionId(){ 
	return subscriptionId;
	}
    public String getUserName(){
	return userName; 
	}
    public String getPlanName(){
	return planName;
	}
    public double getPrice(){ 
	return price;
	}
    public String getStartDate(){
	return startDate; 
	}
    public String getEndDate(){
	return endDate; 
	}
    public String getPaymentMode(){
	return paymentMode; 
	}
}