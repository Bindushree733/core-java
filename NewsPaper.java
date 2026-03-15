class NewsPaper{

	int newsPaperId;
	String newsPaperName;
	String language;
	String editor;
	int establishedYear;
	String headquarters;
	int circulation;
	int rating;

	Article article;

	public void getArticleDetails(){

		System.out.println("NewsPaper Id: "+this.newsPaperId);
		System.out.println("NewsPaper Name: "+this.newsPaperName);
		System.out.println("Language: "+this.language);
		System.out.println("Editor: "+this.editor);
		System.out.println("Established Year: "+this.establishedYear);
		System.out.println("Headquarters: "+this.headquarters);
		System.out.println("Circulation: "+this.circulation);
		System.out.println("Rating: "+this.rating);

		this.article.getArticleDetails();

		System.out.println("------------------------------------");
	}
}