class UserManual {

    private int manualId;
    private String title;
    private String version;
    private String author;
    private String description;
    private String releaseDate;
    private String supportedPlatform;

   
    public void setManualId(int manualId){
		this.manualId = manualId; 
		}
    public void setTitle(String title){
		this.title = title; 
		}
    public void setVersion(String version){
		this.version = version; 
		}
    public void setAuthor(String author){
		this.author = author; 
		}
    public void setDescription(String description){ 
	this.description = description;
	}
    public void setReleaseDate(String releaseDate){
		this.releaseDate = releaseDate; 
		}
    public void setSupportedPlatform(String supportedPlatform){
		this.supportedPlatform = supportedPlatform;
		}

  
    public int getManualId(){ 
	return manualId; 
	}
    public String getTitle(){
		return title;
		}
    public String getVersion(){
		return version; 
		}
    public String getAuthor(){
		return author; 
		}
    public String getDescription(){
		return description; 
		}
    public String getReleaseDate(){
		return releaseDate; 
		}
    public String getSupportedPlatform(){
		return supportedPlatform;
		}
}