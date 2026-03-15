class ProgrammingLanguageExecutor{

	public static void main(String[] args){

	ProgrammingLanguage p1=new ProgrammingLanguage();
	p1.languageId=1;
	p1.languageName="Java";
	p1.creator="James Gosling";
	p1.releaseYear=1995;
	p1.type="Object Oriented";
	p1.platform="JVM";
	p1.popularityRank=2;
	p1.openSource=true;

	Syntax s1=new Syntax();
	s1.syntaxId=101;
	s1.statementType="Print";
	s1.example="System.out.println()";
	s1.keyword="class";
	s1.caseSensitive=true;
	s1.dataTypeExample="int a=10";
	s1.loopExample="for(int i=0;i<5;i++)";
	s1.conditionExample="if(a>10)";

	p1.syntax=s1;


	ProgrammingLanguage p2=new ProgrammingLanguage();
	p2.languageId=2;
	p2.languageName="Python";
	p2.creator="Guido van Rossum";
	p2.releaseYear=1991;
	p2.type="Interpreted";
	p2.platform="Cross Platform";
	p2.popularityRank=1;
	p2.openSource=true;

	Syntax s2=new Syntax();
	s2.syntaxId=102;
	s2.statementType="Print";
	s2.example="print()";
	s2.keyword="def";
	s2.caseSensitive=true;
	s2.dataTypeExample="a=10";
	s2.loopExample="for i in range(5)";
	s2.conditionExample="if a>10:";

	p2.syntax=s2;


	ProgrammingLanguage p3=new ProgrammingLanguage();
	p3.languageId=3;
	p3.languageName="C";
	p3.creator="Dennis Ritchie";
	p3.releaseYear=1972;
	p3.type="Procedural";
	p3.platform="Unix";
	p3.popularityRank=5;
	p3.openSource=true;

	Syntax s3=new Syntax();
	s3.syntaxId=103;
	s3.statementType="Print";
	s3.example="printf()";
	s3.keyword="int";
	s3.caseSensitive=true;
	s3.dataTypeExample="int a=10;";
	s3.loopExample="for(i=0;i<5;i++)";
	s3.conditionExample="if(a>10)";

	p3.syntax=s3;


	ProgrammingLanguage p4=new ProgrammingLanguage();
	p4.languageId=4;
	p4.languageName="C++";
	p4.creator="Bjarne Stroustrup";
	p4.releaseYear=1985;
	p4.type="Object Oriented";
	p4.platform="Cross Platform";
	p4.popularityRank=4;
	p4.openSource=true;

	Syntax s4=new Syntax();
	s4.syntaxId=104;
	s4.statementType="Print";
	s4.example="cout<<";
	s4.keyword="class";
	s4.caseSensitive=true;
	s4.dataTypeExample="int a=10;";
	s4.loopExample="for(int i=0;i<5;i++)";
	s4.conditionExample="if(a>10)";

	p4.syntax=s4;


	ProgrammingLanguage p5=new ProgrammingLanguage();
	p5.languageId=5;
	p5.languageName="JavaScript";
	p5.creator="Brendan Eich";
	p5.releaseYear=1995;
	p5.type="Scripting";
	p5.platform="Browser";
	p5.popularityRank=3;
	p5.openSource=true;

	Syntax s5=new Syntax();
	s5.syntaxId=105;
	s5.statementType="Print";
	s5.example="console.log()";
	s5.keyword="function";
	s5.caseSensitive=true;
	s5.dataTypeExample="let a=10;";
	s5.loopExample="for(let i=0;i<5;i++)";
	s5.conditionExample="if(a>10)";

	p5.syntax=s5;
	
		ProgrammingLanguage p6=new ProgrammingLanguage();
	p6.languageId=6;
	p6.languageName="C#";
	p6.creator="Microsoft";
	p6.releaseYear=2000;
	p6.type="Object Oriented";
	p6.platform=".NET";
	p6.popularityRank=6;
	p6.openSource=true;

	Syntax s6=new Syntax();
	s6.syntaxId=106;
	s6.statementType="Print";
	s6.example="Console.WriteLine()";
	s6.keyword="class";
	s6.caseSensitive=true;
	s6.dataTypeExample="int a=10;";
	s6.loopExample="for(int i=0;i<5;i++)";
	s6.conditionExample="if(a>10)";
	p6.syntax=s6;


	ProgrammingLanguage p7=new ProgrammingLanguage();
	p7.languageId=7;
	p7.languageName="Go";
	p7.creator="Google";
	p7.releaseYear=2009;
	p7.type="Compiled";
	p7.platform="Cross Platform";
	p7.popularityRank=10;
	p7.openSource=true;

	Syntax s7=new Syntax();
	s7.syntaxId=107;
	s7.statementType="Print";
	s7.example="fmt.Println()";
	s7.keyword="func";
	s7.caseSensitive=true;
	s7.dataTypeExample="var a int=10";
	s7.loopExample="for i:=0;i<5;i++";
	s7.conditionExample="if a>10";
	p7.syntax=s7;


	ProgrammingLanguage p8=new ProgrammingLanguage();
	p8.languageId=8;
	p8.languageName="Rust";
	p8.creator="Graydon Hoare";
	p8.releaseYear=2010;
	p8.type="System";
	p8.platform="Cross Platform";
	p8.popularityRank=12;
	p8.openSource=true;

	Syntax s8=new Syntax();
	s8.syntaxId=108;
	s8.statementType="Print";
	s8.example="println!()";
	s8.keyword="let";
	s8.caseSensitive=true;
	s8.dataTypeExample="let a=10;";
	s8.loopExample="for i in 0..5";
	s8.conditionExample="if a>10";
	p8.syntax=s8;


	ProgrammingLanguage p9=new ProgrammingLanguage();
	p9.languageId=9;
	p9.languageName="Swift";
	p9.creator="Apple";
	p9.releaseYear=2014;
	p9.type="Object Oriented";
	p9.platform="iOS";
	p9.popularityRank=11;
	p9.openSource=true;

	Syntax s9=new Syntax();
	s9.syntaxId=109;
	s9.statementType="Print";
	s9.example="print()";
	s9.keyword="var";
	s9.caseSensitive=true;
	s9.dataTypeExample="var a=10";
	s9.loopExample="for i in 1...5";
	s9.conditionExample="if a>10";
	p9.syntax=s9;


	ProgrammingLanguage p10=new ProgrammingLanguage();
	p10.languageId=10;
	p10.languageName="Kotlin";
	p10.creator="JetBrains";
	p10.releaseYear=2011;
	p10.type="Object Oriented";
	p10.platform="JVM";
	p10.popularityRank=8;
	p10.openSource=true;

	Syntax s10=new Syntax();
	s10.syntaxId=110;
	s10.statementType="Print";
	s10.example="println()";
	s10.keyword="fun";
	s10.caseSensitive=true;
	s10.dataTypeExample="var a=10";
	s10.loopExample="for(i in 1..5)";
	s10.conditionExample="if(a>10)";
	p10.syntax=s10;


	ProgrammingLanguage p11=new ProgrammingLanguage();
	p11.languageId=11;
	p11.languageName="PHP";
	p11.creator="Rasmus Lerdorf";
	p11.releaseYear=1995;
	p11.type="Scripting";
	p11.platform="Web";
	p11.popularityRank=7;
	p11.openSource=true;

	Syntax s11=new Syntax();
	s11.syntaxId=111;
	s11.statementType="Print";
	s11.example="echo";
	s11.keyword="function";
	s11.caseSensitive=true;
	s11.dataTypeExample="$a=10;";
	s11.loopExample="for($i=0;$i<5;$i++)";
	s11.conditionExample="if($a>10)";
	p11.syntax=s11;


	ProgrammingLanguage p12=new ProgrammingLanguage();
	p12.languageId=12;
	p12.languageName="Ruby";
	p12.creator="Yukihiro Matsumoto";
	p12.releaseYear=1995;
	p12.type="Object Oriented";
	p12.platform="Web";
	p12.popularityRank=15;
	p12.openSource=true;

	Syntax s12=new Syntax();
	s12.syntaxId=112;
	s12.statementType="Print";
	s12.example="puts";
	s12.keyword="def";
	s12.caseSensitive=true;
	s12.dataTypeExample="a=10";
	s12.loopExample="5.times do";
	s12.conditionExample="if a>10";
	p12.syntax=s12;


	ProgrammingLanguage p13=new ProgrammingLanguage();
	p13.languageId=13;
	p13.languageName="Scala";
	p13.creator="Martin Odersky";
	p13.releaseYear=2004;
	p13.type="Functional";
	p13.platform="JVM";
	p13.popularityRank=18;
	p13.openSource=true;

	Syntax s13=new Syntax();
	s13.syntaxId=113;
	s13.statementType="Print";
	s13.example="println()";
	s13.keyword="object";
	s13.caseSensitive=true;
	s13.dataTypeExample="val a=10";
	s13.loopExample="for(i<-1 to 5)";
	s13.conditionExample="if(a>10)";
	p13.syntax=s13;


	ProgrammingLanguage p14=new ProgrammingLanguage();
	p14.languageId=14;
	p14.languageName="Dart";
	p14.creator="Google";
	p14.releaseYear=2011;
	p14.type="Object Oriented";
	p14.platform="Flutter";
	p14.popularityRank=9;
	p14.openSource=true;

	Syntax s14=new Syntax();
	s14.syntaxId=114;
	s14.statementType="Print";
	s14.example="print()";
	s14.keyword="void";
	s14.caseSensitive=true;
	s14.dataTypeExample="int a=10;";
	s14.loopExample="for(int i=0;i<5;i++)";
	s14.conditionExample="if(a>10)";
	p14.syntax=s14;


	ProgrammingLanguage p15=new ProgrammingLanguage();
	p15.languageId=15;
	p15.languageName="TypeScript";
	p15.creator="Microsoft";
	p15.releaseYear=2012;
	p15.type="Scripting";
	p15.platform="Web";
	p15.popularityRank=6;
	p15.openSource=true;

	Syntax s15=new Syntax();
	s15.syntaxId=115;
	s15.statementType="Print";
	s15.example="console.log()";
	s15.keyword="interface";
	s15.caseSensitive=true;
	s15.dataTypeExample="let a:number=10;";
	s15.loopExample="for(let i=0;i<5;i++)";
	s15.conditionExample="if(a>10)";
	p15.syntax=s15;
	
		ProgrammingLanguage p16=new ProgrammingLanguage();
	p16.languageId=16;
	p16.languageName="MATLAB";
	p16.creator="MathWorks";
	p16.releaseYear=1984;
	p16.type="Scientific";
	p16.platform="Cross Platform";
	p16.popularityRank=20;
	p16.openSource=false;

	Syntax s16=new Syntax();
	s16.syntaxId=116;
	s16.statementType="Print";
	s16.example="disp()";
	s16.keyword="function";
	s16.caseSensitive=true;
	s16.dataTypeExample="a=10;";
	s16.loopExample="for i=1:5";
	s16.conditionExample="if a>10";
	p16.syntax=s16;


	ProgrammingLanguage p17=new ProgrammingLanguage();
	p17.languageId=17;
	p17.languageName="Perl";
	p17.creator="Larry Wall";
	p17.releaseYear=1987;
	p17.type="Scripting";
	p17.platform="Unix";
	p17.popularityRank=22;
	p17.openSource=true;

	Syntax s17=new Syntax();
	s17.syntaxId=117;
	s17.statementType="Print";
	s17.example="print";
	s17.keyword="sub";
	s17.caseSensitive=true;
	s17.dataTypeExample="$a=10;";
	s17.loopExample="for($i=0;$i<5;$i++)";
	s17.conditionExample="if($a>10)";
	p17.syntax=s17;


	ProgrammingLanguage p18=new ProgrammingLanguage();
	p18.languageId=18;
	p18.languageName="Objective-C";
	p18.creator="Brad Cox";
	p18.releaseYear=1984;
	p18.type="Object Oriented";
	p18.platform="iOS";
	p18.popularityRank=25;
	p18.openSource=true;

	Syntax s18=new Syntax();
	s18.syntaxId=118;
	s18.statementType="Print";
	s18.example="NSLog";
	s18.keyword="@interface";
	s18.caseSensitive=true;
	s18.dataTypeExample="int a=10;";
	s18.loopExample="for(int i=0;i<5;i++)";
	s18.conditionExample="if(a>10)";
	p18.syntax=s18;


	ProgrammingLanguage p19=new ProgrammingLanguage();
	p19.languageId=19;
	p19.languageName="Assembly";
	p19.creator="Various";
	p19.releaseYear=1949;
	p19.type="Low Level";
	p19.platform="Hardware";
	p19.popularityRank=30;
	p19.openSource=true;

	Syntax s19=new Syntax();
	s19.syntaxId=119;
	s19.statementType="Instruction";
	s19.example="MOV AX,BX";
	s19.keyword="MOV";
	s19.caseSensitive=false;
	s19.dataTypeExample="DB 10";
	s19.loopExample="LOOP START";
	s19.conditionExample="CMP AX,BX";
	p19.syntax=s19;


	ProgrammingLanguage p20=new ProgrammingLanguage();
	p20.languageId=20;
	p20.languageName="Scratch";
	p20.creator="MIT";
	p20.releaseYear=2007;
	p20.type="Visual";
	p20.platform="Web";
	p20.popularityRank=15;
	p20.openSource=true;

	Syntax s20=new Syntax();
	s20.syntaxId=120;
	s20.statementType="Block";
	s20.example="move 10 steps";
	s20.keyword="when green flag clicked";
	s20.caseSensitive=false;
	s20.dataTypeExample="variable block";
	s20.loopExample="repeat 10";
	s20.conditionExample="if touching edge";
	p20.syntax=s20;
	
	p1.getSyntaxDetails();
p2.getSyntaxDetails();
p3.getSyntaxDetails();
p4.getSyntaxDetails();
p5.getSyntaxDetails();
p6.getSyntaxDetails();
p7.getSyntaxDetails();
p8.getSyntaxDetails();
p9.getSyntaxDetails();
p10.getSyntaxDetails();
p11.getSyntaxDetails();
p12.getSyntaxDetails();
p13.getSyntaxDetails();
p14.getSyntaxDetails();
p15.getSyntaxDetails();
p16.getSyntaxDetails();
p17.getSyntaxDetails();
p18.getSyntaxDetails();
p19.getSyntaxDetails();
p20.getSyntaxDetails();
	}
}
