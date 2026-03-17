class ProgrammingLanguage {

    int languageId;
    String languageName;
    String creator;
    int releaseYear;
    String type;
    String platform;
    int popularityRank;
    boolean openSource;

    Syntax syntax;

    ProgrammingLanguage(int languageId, String languageName, String creator,
                        int releaseYear, String type, String platform,
                        int popularityRank, boolean openSource,
                        Syntax syntax) {

        this.languageId = languageId;
        this.languageName = languageName;
        this.creator = creator;
        this.releaseYear = releaseYear;
        this.type = type;
        this.platform = platform;
        this.popularityRank = popularityRank;
        this.openSource = openSource;
        this.syntax = syntax;
    }

    public void getSyntaxDetails() {

        System.out.println("Language Id: " + languageId);
        System.out.println("Language Name: " + languageName);
        System.out.println("Creator: " + creator);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Type: " + type);
        System.out.println("Platform: " + platform);
        System.out.println("Popularity Rank: " + popularityRank);
        System.out.println("Open Source: " + openSource);

        syntax.getSyntaxDetails();

        System.out.println("------------------------------------");
    }
}