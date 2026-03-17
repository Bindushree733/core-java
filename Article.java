class Article {

    int articleId;
    String title;
    String author;
    String category;
    int wordCount;
    String publishDate;
    String location;
    boolean featured;

    Article(int articleId, String title, String author, String category,
            int wordCount, String publishDate, String location, boolean featured) {

        this.articleId = articleId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.wordCount = wordCount;
        this.publishDate = publishDate;
        this.location = location;
        this.featured = featured;
    }

    public void getArticleDetails() {

        System.out.println("Article Id: " + articleId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Word Count: " + wordCount);
        System.out.println("Publish Date: " + publishDate);
        System.out.println("Location: " + location);
        System.out.println("Featured: " + featured);
    }
}