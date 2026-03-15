class CompanyExecutor{

	public static void main(String[] args){

	Company c1=new Company();
	c1.companyId=1;
	c1.companyName="Infosys";
	c1.location="Bangalore";
	c1.establishedYear=1981;
	c1.founder="Narayana Murthy";
	c1.employees=350000;
	c1.revenue=180000000;
	c1.rating=5;

	Project p1=new Project();
	p1.projectId=101;
	p1.projectName="Banking System";
	p1.client="HDFC";
	p1.technology="Java";
	p1.durationMonths=12;
	p1.budget=2000000;
	p1.manager="Arjun";
	p1.completed=true;

	c1.project=p1;


	Company c2=new Company();
	c2.companyId=2;
	c2.companyName="TCS";
	c2.location="Mumbai";
	c2.establishedYear=1968;
	c2.founder="JRD Tata";
	c2.employees=600000;
	c2.revenue=220000000;
	c2.rating=5;

	Project p2=new Project();
	p2.projectId=102;
	p2.projectName="Healthcare App";
	p2.client="Apollo";
	p2.technology="Python";
	p2.durationMonths=10;
	p2.budget=1500000;
	p2.manager="Ravi";
	p2.completed=false;

	c2.project=p2;


	Company c3=new Company();
	c3.companyId=3;
	c3.companyName="Wipro";
	c3.location="Bangalore";
	c3.establishedYear=1945;
	c3.founder="Azim Premji";
	c3.employees=250000;
	c3.revenue=120000000;
	c3.rating=4;

	Project p3=new Project();
	p3.projectId=103;
	p3.projectName="Retail Management";
	p3.client="Reliance";
	p3.technology="Spring Boot";
	p3.durationMonths=8;
	p3.budget=1000000;
	p3.manager="Sneha";
	p3.completed=true;

	c3.project=p3;


	Company c4=new Company();
	c4.companyId=4;
	c4.companyName="Google";
	c4.location="California";
	c4.establishedYear=1998;
	c4.founder="Larry Page";
	c4.employees=180000;
	c4.revenue=300000000;
	c4.rating=5;

	Project p4=new Project();
	p4.projectId=104;
	p4.projectName="Search Engine AI";
	p4.client="Internal";
	p4.technology="Machine Learning";
	p4.durationMonths=18;
	p4.budget=5000000;
	p4.manager="John";
	p4.completed=false;

	c4.project=p4;


	Company c5=new Company();
	c5.companyId=5;
	c5.companyName="Microsoft";
	c5.location="Washington";
	c5.establishedYear=1975;
	c5.founder="Bill Gates";
	c5.employees=220000;
	c5.revenue=280000000;
	c5.rating=5;

	Project p5=new Project();
	p5.projectId=105;
	p5.projectName="Cloud Platform";
	p5.client="Azure";
	p5.technology=".NET";
	p5.durationMonths=14;
	p5.budget=4500000;
	p5.manager="David";
	p5.completed=false;

	c5.project=p5;
	
		Company c6=new Company();
	c6.companyId=6;
	c6.companyName="Amazon";
	c6.location="Seattle";
	c6.establishedYear=1994;
	c6.founder="Jeff Bezos";
	c6.employees=1600000;
	c6.revenue=500000000;
	c6.rating=5;

	Project p6=new Project();
	p6.projectId=106;
	p6.projectName="Ecommerce Platform";
	p6.client="Amazon";
	p6.technology="AWS";
	p6.durationMonths=16;
	p6.budget=6000000;
	p6.manager="Michael";
	p6.completed=false;

	c6.project=p6;


	Company c7=new Company();
	c7.companyId=7;
	c7.companyName="Facebook";
	c7.location="California";
	c7.establishedYear=2004;
	c7.founder="Mark Zuckerberg";
	c7.employees=80000;
	c7.revenue=120000000;
	c7.rating=4;

	Project p7=new Project();
	p7.projectId=107;
	p7.projectName="Social Network AI";
	p7.client="Meta";
	p7.technology="AI";
	p7.durationMonths=15;
	p7.budget=3500000;
	p7.manager="Sophia";
	p7.completed=false;

	c7.project=p7;


	Company c8=new Company();
	c8.companyId=8;
	c8.companyName="IBM";
	c8.location="New York";
	c8.establishedYear=1911;
	c8.founder="Charles Flint";
	c8.employees=280000;
	c8.revenue=140000000;
	c8.rating=4;

	Project p8=new Project();
	p8.projectId=108;
	p8.projectName="Quantum Computing";
	p8.client="Research";
	p8.technology="Quantum Tech";
	p8.durationMonths=24;
	p8.budget=7000000;
	p8.manager="Robert";
	p8.completed=false;

	c8.project=p8;


	Company c9=new Company();
	c9.companyId=9;
	c9.companyName="Oracle";
	c9.location="Texas";
	c9.establishedYear=1977;
	c9.founder="Larry Ellison";
	c9.employees=143000;
	c9.revenue=160000000;
	c9.rating=4;

	Project p9=new Project();
	p9.projectId=109;
	p9.projectName="Database System";
	p9.client="Global Clients";
	p9.technology="SQL";
	p9.durationMonths=12;
	p9.budget=2500000;
	p9.manager="Kevin";
	p9.completed=true;

	c9.project=p9;


	Company c10=new Company();
	c10.companyId=10;
	c10.companyName="Intel";
	c10.location="California";
	c10.establishedYear=1968;
	c10.founder="Gordon Moore";
	c10.employees=120000;
	c10.revenue=200000000;
	c10.rating=5;

	Project p10=new Project();
	p10.projectId=110;
	p10.projectName="Processor Development";
	p10.client="Tech Industry";
	p10.technology="Semiconductors";
	p10.durationMonths=20;
	p10.budget=8000000;
	p10.manager="Daniel";
	p10.completed=false;

	c10.project=p10;


	Company c11=new Company();
	c11.companyId=11;
	c11.companyName="Adobe";
	c11.location="California";
	c11.establishedYear=1982;
	c11.founder="John Warnock";
	c11.employees=30000;
	c11.revenue=60000000;
	c11.rating=4;

	Project p11=new Project();
	p11.projectId=111;
	p11.projectName="Creative Cloud";
	p11.client="Global Users";
	p11.technology="Cloud";
	p11.durationMonths=10;
	p11.budget=1500000;
	p11.manager="Emma";
	p11.completed=true;

	c11.project=p11;


	Company c12=new Company();
	c12.companyId=12;
	c12.companyName="SAP";
	c12.location="Germany";
	c12.establishedYear=1972;
	c12.founder="Hasso Plattner";
	c12.employees=110000;
	c12.revenue=90000000;
	c12.rating=4;

	Project p12=new Project();
	p12.projectId=112;
	p12.projectName="ERP System";
	p12.client="Enterprises";
	p12.technology="SAP";
	p12.durationMonths=14;
	p12.budget=3000000;
	p12.manager="Lucas";
	p12.completed=true;

	c12.project=p12;


	Company c13=new Company();
	c13.companyId=13;
	c13.companyName="Tesla";
	c13.location="Texas";
	c13.establishedYear=2003;
	c13.founder="Elon Musk";
	c13.employees=130000;
	c13.revenue=210000000;
	c13.rating=5;

	Project p13=new Project();
	p13.projectId=113;
	p13.projectName="Autonomous Driving";
	p13.client="Tesla";
	p13.technology="AI";
	p13.durationMonths=22;
	p13.budget=9000000;
	p13.manager="Chris";
	p13.completed=false;

	c13.project=p13;


	Company c14=new Company();
	c14.companyId=14;
	c14.companyName="SpaceX";
	c14.location="California";
	c14.establishedYear=2002;
	c14.founder="Elon Musk";
	c14.employees=12000;
	c14.revenue=100000000;
	c14.rating=5;

	Project p14=new Project();
	p14.projectId=114;
	p14.projectName="Mars Mission";
	p14.client="NASA";
	p14.technology="Rocket Science";
	p14.durationMonths=36;
	p14.budget=12000000;
	p14.manager="Neil";
	p14.completed=false;

	c14.project=p14;


	Company c15=new Company();
	c15.companyId=15;
	c15.companyName="Netflix";
	c15.location="California";
	c15.establishedYear=1997;
	c15.founder="Reed Hastings";
	c15.employees=12000;
	c15.revenue=300000000;
	c15.rating=5;

	Project p15=new Project();
	p15.projectId=115;
	p15.projectName="Streaming Platform";
	p15.client="Global Users";
	p15.technology="Cloud";
	p15.durationMonths=18;
	p15.budget=5000000;
	p15.manager="Ryan";
	p15.completed=true;

	c15.project=p15;
	
		Company c16=new Company();
	c16.companyId=16;
	c16.companyName="Uber";
	c16.location="San Francisco";
	c16.establishedYear=2009;
	c16.founder="Travis Kalanick";
	c16.employees=32000;
	c16.revenue=90000000;
	c16.rating=4;

	Project p16=new Project();
	p16.projectId=116;
	p16.projectName="Ride Sharing Platform";
	p16.client="Global Users";
	p16.technology="Mobile App";
	p16.durationMonths=12;
	p16.budget=2000000;
	p16.manager="Kevin";
	p16.completed=true;

	c16.project=p16;


	Company c17=new Company();
	c17.companyId=17;
	c17.companyName="PayPal";
	c17.location="California";
	c17.establishedYear=1998;
	c17.founder="Peter Thiel";
	c17.employees=29000;
	c17.revenue=80000000;
	c17.rating=4;

	Project p17=new Project();
	p17.projectId=117;
	p17.projectName="Online Payment Gateway";
	p17.client="Ecommerce Sites";
	p17.technology="FinTech";
	p17.durationMonths=14;
	p17.budget=3500000;
	p17.manager="Lucas";
	p17.completed=true;

	c17.project=p17;


	Company c18=new Company();
	c18.companyId=18;
	c18.companyName="Spotify";
	c18.location="Sweden";
	c18.establishedYear=2006;
	c18.founder="Daniel Ek";
	c18.employees=9000;
	c18.revenue=70000000;
	c18.rating=4;

	Project p18=new Project();
	p18.projectId=118;
	p18.projectName="Music Streaming App";
	p18.client="Global Users";
	p18.technology="Cloud";
	p18.durationMonths=10;
	p18.budget=1500000;
	p18.manager="Anna";
	p18.completed=true;

	c18.project=p18;


	Company c19=new Company();
	c19.companyId=19;
	c19.companyName="Samsung";
	c19.location="South Korea";
	c19.establishedYear=1938;
	c19.founder="Lee Byung Chul";
	c19.employees=270000;
	c19.revenue=400000000;
	c19.rating=5;

	Project p19=new Project();
	p19.projectId=119;
	p19.projectName="Smartphone Development";
	p19.client="Global Market";
	p19.technology="Android";
	p19.durationMonths=20;
	p19.budget=7000000;
	p19.manager="Kim";
	p19.completed=false;

	c19.project=p19;


	Company c20=new Company();
	c20.companyId=20;
	c20.companyName="Apple";
	c20.location="California";
	c20.establishedYear=1976;
	c20.founder="Steve Jobs";
	c20.employees=160000;
	c20.revenue=500000000;
	c20.rating=5;

	Project p20=new Project();
	p20.projectId=120;
	p20.projectName="iPhone Development";
	p20.client="Apple";
	p20.technology="iOS";
	p20.durationMonths=24;
	p20.budget=10000000;
	p20.manager="Tim";
	p20.completed=false;

	c20.project=p20;
	
	c1.getProjectDetails();
c2.getProjectDetails();
c3.getProjectDetails();
c4.getProjectDetails();
c5.getProjectDetails();
c6.getProjectDetails();
c7.getProjectDetails();
c8.getProjectDetails();
c9.getProjectDetails();
c10.getProjectDetails();
c11.getProjectDetails();
c12.getProjectDetails();
c13.getProjectDetails();
c14.getProjectDetails();
c15.getProjectDetails();
c16.getProjectDetails();
c17.getProjectDetails();
c18.getProjectDetails();
c19.getProjectDetails();
c20.getProjectDetails();
	}
}
