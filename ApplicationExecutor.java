class ApplicationExecutor{
	public static void main(String[] app){
		ApplicationInfo appInfo=new ApplicationInfo();
		
		appInfo.setAppId(1);
		appInfo.setAppName("Whatsapp");
		appInfo.setVersion("11.0.0082");
		appInfo.setRequiredOs("windows 11 onwards");
		appInfo.SetDateOfRelease("oct 2010");
		appInfo.SetUpdatedDate("2014");
		
		
		
	int appId=appInfo.getAppId();
		System.out.println("the app Id is"+appId);
	
	String appName=appInfo.getAppName();
		System.out.println("the app Name is"+appName);
		
	String appVersion=appInfo.getVersion();
		System.out.println("the app Version is"+appVersion);
	
	String appRequiredOs=appInfo.getRequiredOs();
	System.out.println("the required os is"+appRequiredOs);
	
	String appDate=appInfo.getDateOfRelease();
	System.out.println("the release date is"+appDate);
	
	String appUpdate=appInfo.getUpdatedDate();
	System.out.println("the updated date is"+appUpdate);
	
	}
}
