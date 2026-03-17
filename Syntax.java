class Syntax {

    int syntaxId;
    String statementType;
    String example;
    String keyword;
    boolean caseSensitive;
    String dataTypeExample;
    String loopExample;
    String conditionExample;

    Syntax(int syntaxId, String statementType, String example,
           String keyword, boolean caseSensitive,
           String dataTypeExample, String loopExample,
           String conditionExample) {

        this.syntaxId = syntaxId;
        this.statementType = statementType;
        this.example = example;
        this.keyword = keyword;
        this.caseSensitive = caseSensitive;
        this.dataTypeExample = dataTypeExample;
        this.loopExample = loopExample;
        this.conditionExample = conditionExample;
    }

    public void getSyntaxDetails() {

        System.out.println("Syntax Id: " + syntaxId);
        System.out.println("Statement Type: " + statementType);
        System.out.println("Example: " + example);
        System.out.println("Keyword: " + keyword);
        System.out.println("Case Sensitive: " + caseSensitive);
        System.out.println("DataType Example: " + dataTypeExample);
        System.out.println("Loop Example: " + loopExample);
        System.out.println("Condition Example: " + conditionExample);
    }
}