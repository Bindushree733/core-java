class ProgrammingLanguage{

	int languageId;
	String languageName;
	String creator;
	int releaseYear;
	String type;
	String platform;
	int popularityRank;
	boolean openSource;

	Syntax syntax;

	public void getSyntaxDetails(){

		System.out.println("Language Id: "+this.languageId);
		System.out.println("Language Name: "+this.languageName);
		System.out.println("Creator: "+this.creator);
		System.out.println("Release Year: "+this.releaseYear);
		System.out.println("Type: "+this.type);
		System.out.println("Platform: "+this.platform);
		System.out.println("Popularity Rank: "+this.popularityRank);
		System.out.println("Open Source: "+this.openSource);

		this.syntax.getSyntaxDetails();

		System.out.println("------------------------------------");
	}
}