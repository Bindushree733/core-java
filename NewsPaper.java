class NewsPaper {

    int newsPaperId;
    String newsPaperName;
    String language;
    String editor;
    int establishedYear;
    String headquarters;
    int circulation;
    int rating;

    Article article;

    NewsPaper(int newsPaperId, String newsPaperName, String language,
              String editor, int establishedYear, String headquarters,
              int circulation, int rating, Article article) {

        this.newsPaperId = newsPaperId;
        this.newsPaperName = newsPaperName;
        this.language = language;
        this.editor = editor;
        this.establishedYear = establishedYear;
        this.headquarters = headquarters;
        this.circulation = circulation;
        this.rating = rating;
        this.article = article;
    }

    public void getArticleDetails() {

        System.out.println("NewsPaper Id: " + newsPaperId);
        System.out.println("NewsPaper Name: " + newsPaperName);
        System.out.println("Language: " + language);
        System.out.println("Editor: " + editor);
        System.out.println("Established Year: " + establishedYear);
        System.out.println("Headquarters: " + headquarters);
        System.out.println("Circulation: " + circulation);
        System.out.println("Rating: " + rating);

        article.getArticleDetails();

        System.out.println("------------------------------------");
    }
}