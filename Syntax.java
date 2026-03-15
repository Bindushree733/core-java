class Syntax{

	int syntaxId;
	String statementType;
	String example;
	String keyword;
	boolean caseSensitive;
	String dataTypeExample;
	String loopExample;
	String conditionExample;

	public void getSyntaxDetails(){

		System.out.println("Syntax Id: "+this.syntaxId);
		System.out.println("Statement Type: "+this.statementType);
		System.out.println("Example: "+this.example);
		System.out.println("Keyword: "+this.keyword);
		System.out.println("Case Sensitive: "+this.caseSensitive);
		System.out.println("DataType Example: "+this.dataTypeExample);
		System.out.println("Loop Example: "+this.loopExample);
		System.out.println("Condition Example: "+this.conditionExample);
	}
}