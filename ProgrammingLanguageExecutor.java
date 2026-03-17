class ProgrammingLanguageExecutor {

    public static void main(String[] args) {

        ProgrammingLanguage p1 = new ProgrammingLanguage(1, "Java", "James Gosling", 1995,
                "Object Oriented", "JVM", 2, true,
                new Syntax(101, "Print", "System.out.println()", "class", true,
                        "int a=10;", "for(int i=0;i<5;i++)", "if(a>10)"));

        ProgrammingLanguage p2 = new ProgrammingLanguage(2, "Python", "Guido van Rossum", 1991,
                "Interpreted", "Cross Platform", 1, true,
                new Syntax(102, "Print", "print()", "def", true,
                        "a=10", "for i in range(5)", "if a>10:"));

        ProgrammingLanguage p3 = new ProgrammingLanguage(3, "C", "Dennis Ritchie", 1972,
                "Procedural", "Unix", 5, true,
                new Syntax(103, "Print", "printf()", "int", true,
                        "int a=10;", "for(i=0;i<5;i++)", "if(a>10)"));

        ProgrammingLanguage p4 = new ProgrammingLanguage(4, "C++", "Bjarne Stroustrup", 1985,
                "Object Oriented", "Cross Platform", 4, true,
                new Syntax(104, "Print", "cout<<", "class", true,
                        "int a=10;", "for(int i=0;i<5;i++)", "if(a>10)"));

        ProgrammingLanguage p5 = new ProgrammingLanguage(5, "JavaScript", "Brendan Eich", 1995,
                "Scripting", "Browser", 3, true,
                new Syntax(105, "Print", "console.log()", "function", true,
                        "let a=10;", "for(let i=0;i<5;i++)", "if(a>10)"));

        p1.getSyntaxDetails();
        p2.getSyntaxDetails();
        p3.getSyntaxDetails();
        p4.getSyntaxDetails();
        p5.getSyntaxDetails();
    }
}