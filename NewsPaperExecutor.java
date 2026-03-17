class NewsPaperExecutor {

    public static void main(String[] args) {

        NewsPaper n1 = new NewsPaper(1, "The Hindu", "English", "Suresh Nambath",
                1878, "Chennai", 1500000, 5,
                new Article(101, "Economic Growth in India", "Ravi Kumar",
                        "Economy", 1200, "10-03-2026", "Delhi", true));

        NewsPaper n2 = new NewsPaper(2, "Times of India", "English", "Jaideep Bose",
                1838, "Mumbai", 3000000, 5,
                new Article(102, "Technology Trends", "Anita Sharma",
                        "Technology", 1000, "11-03-2026", "Bangalore", true));

        NewsPaper n3 = new NewsPaper(3, "Indian Express", "English", "Anant Goenka",
                1932, "Delhi", 800000, 4,
                new Article(103, "Education Reforms", "Priya Singh",
                        "Education", 950, "12-03-2026", "Mumbai", false));

        NewsPaper n4 = new NewsPaper(4, "Deccan Herald", "English", "Shivanand B",
                1948, "Bangalore", 600000, 4,
                new Article(104, "Startup Ecosystem", "Rahul Verma",
                        "Business", 1100, "13-03-2026", "Hyderabad", true));

        NewsPaper n5 = new NewsPaper(5, "Hindustan Times", "English", "R Sukumar",
                1924, "Delhi", 1200000, 5,
                new Article(105, "Sports Championship", "Kiran Patel",
                        "Sports", 900, "14-03-2026", "Ahmedabad", true));

        n1.getArticleDetails();
        n2.getArticleDetails();
        n3.getArticleDetails();
        n4.getArticleDetails();
        n5.getArticleDetails();
    }
}