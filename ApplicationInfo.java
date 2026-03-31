class ApplicationInfo{
	private int appId;
	private String appName;
	private String version;
	private String offeredBy;
	private String requiredOs;
	private String dateofRelease;
	private String updatedDate;
	private String inApppurchase;
	
	public void setAppId(int appId){
		this.appId=appId;
	}
	
	public int getAppId(){
		return appId;
	}
	
	public void setVersion(String version){
		this.version=version;
	}
	
	public void setOfferedBy(String offeredBy){
		this.offeredBy=offeredBy;
	}
	
	public void setAppName(String appName){
		this.appName=appName;
	}
	
	public void setRequiredOs(String requiredOs){
		this.requiredOs=requiredOs;
	}
	
	public void SetDateOfRelease(String dateofRelease){
		this.dateofRelease=dateofRelease;
	}
	
	
	public void SetUpdatedDate(String updatedDate){
		this.updatedDate=updatedDate;
	}
	
	public void setInAppPurchase(String inApppurchase){
		this.inApppurchase=inApppurchase;
	}
	
	public String getAppName(){
		return appName;
	}
	
	public String getVersion(){
		return version;
	}
	
	public String getOfferedBy(){
		return offeredBy;
	}
	
	public String getRequiredOs(){
		return requiredOs;
	}
	
	public String getDateOfRelease(){
		return dateofRelease;
	}
	
	public String getUpdatedDate(){
		return updatedDate;
	}
	
	public String getInAppPurchase(){
		return inApppurchase;
	}
	
	
	
	
	
	
}
