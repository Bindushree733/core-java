class NewsPaperExecutor{

	public static void main(String[] args){

	NewsPaper n1=new NewsPaper();
	n1.newsPaperId=1;
	n1.newsPaperName="The Hindu";
	n1.language="English";
	n1.editor="Suresh Nambath";
	n1.establishedYear=1878;
	n1.headquarters="Chennai";
	n1.circulation=1500000;
	n1.rating=5;

	Article a1=new Article();
	a1.articleId=101;
	a1.title="Economic Growth in India";
	a1.author="Ravi Kumar";
	a1.category="Economy";
	a1.wordCount=1200;
	a1.publishDate="10-03-2026";
	a1.location="Delhi";
	a1.featured=true;

	n1.article=a1;


	NewsPaper n2=new NewsPaper();
	n2.newsPaperId=2;
	n2.newsPaperName="Times of India";
	n2.language="English";
	n2.editor="Jaideep Bose";
	n2.establishedYear=1838;
	n2.headquarters="Mumbai";
	n2.circulation=3000000;
	n2.rating=5;

	Article a2=new Article();
	a2.articleId=102;
	a2.title="Technology Trends";
	a2.author="Anita Sharma";
	a2.category="Technology";
	a2.wordCount=1000;
	a2.publishDate="11-03-2026";
	a2.location="Bangalore";
	a2.featured=true;

	n2.article=a2;


	NewsPaper n3=new NewsPaper();
	n3.newsPaperId=3;
	n3.newsPaperName="Indian Express";
	n3.language="English";
	n3.editor="Anant Goenka";
	n3.establishedYear=1932;
	n3.headquarters="Delhi";
	n3.circulation=800000;
	n3.rating=4;

	Article a3=new Article();
	a3.articleId=103;
	a3.title="Education Reforms";
	a3.author="Priya Singh";
	a3.category="Education";
	a3.wordCount=950;
	a3.publishDate="12-03-2026";
	a3.location="Mumbai";
	a3.featured=false;

	n3.article=a3;


	NewsPaper n4=new NewsPaper();
	n4.newsPaperId=4;
	n4.newsPaperName="Deccan Herald";
	n4.language="English";
	n4.editor="Shivanand B";
	n4.establishedYear=1948;
	n4.headquarters="Bangalore";
	n4.circulation=600000;
	n4.rating=4;

	Article a4=new Article();
	a4.articleId=104;
	a4.title="Startup Ecosystem";
	a4.author="Rahul Verma";
	a4.category="Business";
	a4.wordCount=1100;
	a4.publishDate="13-03-2026";
	a4.location="Hyderabad";
	a4.featured=true;

	n4.article=a4;


	NewsPaper n5=new NewsPaper();
	n5.newsPaperId=5;
	n5.newsPaperName="Hindustan Times";
	n5.language="English";
	n5.editor="R Sukumar";
	n5.establishedYear=1924;
	n5.headquarters="Delhi";
	n5.circulation=1200000;
	n5.rating=5;

	Article a5=new Article();
	a5.articleId=105;
	a5.title="Sports Championship";
	a5.author="Kiran Patel";
	a5.category="Sports";
	a5.wordCount=900;
	a5.publishDate="14-03-2026";
	a5.location="Ahmedabad";
	a5.featured=true;

	n5.article=a5;
	
		NewsPaper n6=new NewsPaper();
	n6.newsPaperId=6;
	n6.newsPaperName="Economic Times";
	n6.language="English";
	n6.editor="Bodhisattva Ganguli";
	n6.establishedYear=1961;
	n6.headquarters="Mumbai";
	n6.circulation=900000;
	n6.rating=5;

	Article a6=new Article();
	a6.articleId=106;
	a6.title="Stock Market Updates";
	a6.author="Rohit Sharma";
	a6.category="Finance";
	a6.wordCount=1050;
	a6.publishDate="15-03-2026";
	a6.location="Mumbai";
	a6.featured=true;
	n6.article=a6;


	NewsPaper n7=new NewsPaper();
	n7.newsPaperId=7;
	n7.newsPaperName="Business Standard";
	n7.language="English";
	n7.editor="Shyamal Majumdar";
	n7.establishedYear=1975;
	n7.headquarters="Delhi";
	n7.circulation=500000;
	n7.rating=4;

	Article a7=new Article();
	a7.articleId=107;
	a7.title="Startup Investments";
	a7.author="Anil Gupta";
	a7.category="Business";
	a7.wordCount=980;
	a7.publishDate="16-03-2026";
	a7.location="Bangalore";
	a7.featured=true;
	n7.article=a7;


	NewsPaper n8=new NewsPaper();
	n8.newsPaperId=8;
	n8.newsPaperName="The Telegraph";
	n8.language="English";
	n8.editor="Atideb Sarkar";
	n8.establishedYear=1982;
	n8.headquarters="Kolkata";
	n8.circulation=600000;
	n8.rating=4;

	Article a8=new Article();
	a8.articleId=108;
	a8.title="Political Debate";
	a8.author="Sanjay Roy";
	a8.category="Politics";
	a8.wordCount=1200;
	a8.publishDate="17-03-2026";
	a8.location="Kolkata";
	a8.featured=false;
	n8.article=a8;


	NewsPaper n9=new NewsPaper();
	n9.newsPaperId=9;
	n9.newsPaperName="The Tribune";
	n9.language="English";
	n9.editor="Jyoti Malhotra";
	n9.establishedYear=1881;
	n9.headquarters="Chandigarh";
	n9.circulation=450000;
	n9.rating=4;

	Article a9=new Article();
	a9.articleId=109;
	a9.title="Agriculture Policy";
	a9.author="Harpreet Singh";
	a9.category="Agriculture";
	a9.wordCount=950;
	a9.publishDate="18-03-2026";
	a9.location="Punjab";
	a9.featured=false;
	n9.article=a9;


	NewsPaper n10=new NewsPaper();
	n10.newsPaperId=10;
	n10.newsPaperName="The Pioneer";
	n10.language="English";
	n10.editor="Chandan Mitra";
	n10.establishedYear=1865;
	n10.headquarters="Delhi";
	n10.circulation=300000;
	n10.rating=3;

	Article a10=new Article();
	a10.articleId=110;
	a10.title="Healthcare Innovation";
	a10.author="Dr Mehta";
	a10.category="Health";
	a10.wordCount=890;
	a10.publishDate="19-03-2026";
	a10.location="Delhi";
	a10.featured=true;
	n10.article=a10;


	NewsPaper n11=new NewsPaper();
	n11.newsPaperId=11;
	n11.newsPaperName="Malayala Manorama";
	n11.language="Malayalam";
	n11.editor="Philip Mathew";
	n11.establishedYear=1888;
	n11.headquarters="Kottayam";
	n11.circulation=2300000;
	n11.rating=5;

	Article a11=new Article();
	a11.articleId=111;
	a11.title="Tourism Growth";
	a11.author="Joseph Mathew";
	a11.category="Travel";
	a11.wordCount=910;
	a11.publishDate="20-03-2026";
	a11.location="Kerala";
	a11.featured=true;
	n11.article=a11;


	NewsPaper n12=new NewsPaper();
	n12.newsPaperId=12;
	n12.newsPaperName="Dainik Jagran";
	n12.language="Hindi";
	n12.editor="Sanjay Gupta";
	n12.establishedYear=1942;
	n12.headquarters="Kanpur";
	n12.circulation=3500000;
	n12.rating=5;

	Article a12=new Article();
	a12.articleId=112;
	a12.title="Rural Development";
	a12.author="Amit Tiwari";
	a12.category="Development";
	a12.wordCount=870;
	a12.publishDate="21-03-2026";
	a12.location="Lucknow";
	a12.featured=false;
	n12.article=a12;


	NewsPaper n13=new NewsPaper();
	n13.newsPaperId=13;
	n13.newsPaperName="Amar Ujala";
	n13.language="Hindi";
	n13.editor="Atul Maheshwari";
	n13.establishedYear=1948;
	n13.headquarters="Noida";
	n13.circulation=2800000;
	n13.rating=4;

	Article a13=new Article();
	a13.articleId=113;
	a13.title="Education Policy";
	a13.author="Sunil Mishra";
	a13.category="Education";
	a13.wordCount=920;
	a13.publishDate="22-03-2026";
	a13.location="Delhi";
	a13.featured=true;
	n13.article=a13;


	NewsPaper n14=new NewsPaper();
	n14.newsPaperId=14;
	n14.newsPaperName="Eenadu";
	n14.language="Telugu";
	n14.editor="Ramoji Rao";
	n14.establishedYear=1974;
	n14.headquarters="Hyderabad";
	n14.circulation=1800000;
	n14.rating=5;

	Article a14=new Article();
	a14.articleId=114;
	a14.title="IT Industry Growth";
	a14.author="Srinivas Rao";
	a14.category="Technology";
	a14.wordCount=970;
	a14.publishDate="23-03-2026";
	a14.location="Hyderabad";
	a14.featured=true;
	n14.article=a14;


	NewsPaper n15=new NewsPaper();
	n15.newsPaperId=15;
	n15.newsPaperName="Sakshi";
	n15.language="Telugu";
	n15.editor="Y S Bharathi";
	n15.establishedYear=2008;
	n15.headquarters="Hyderabad";
	n15.circulation=1200000;
	n15.rating=4;

	Article a15=new Article();
	a15.articleId=115;
	a15.title="Sports League Update";
	a15.author="Ravi Teja";
	a15.category="Sports";
	a15.wordCount=880;
	a15.publishDate="24-03-2026";
	a15.location="Hyderabad";
	a15.featured=false;
	n15.article=a15;
	
		NewsPaper n16=new NewsPaper();
	n16.newsPaperId=16;
	n16.newsPaperName="The Statesman";
	n16.language="English";
	n16.editor="Ravindra Kumar";
	n16.establishedYear=1875;
	n16.headquarters="Kolkata";
	n16.circulation=250000;
	n16.rating=3;

	Article a16=new Article();
	a16.articleId=116;
	a16.title="Urban Development";
	a16.author="Rahul Banerjee";
	a16.category="Development";
	a16.wordCount=940;
	a16.publishDate="25-03-2026";
	a16.location="Kolkata";
	a16.featured=true;
	n16.article=a16;


	NewsPaper n17=new NewsPaper();
	n17.newsPaperId=17;
	n17.newsPaperName="Udayavani";
	n17.language="Kannada";
	n17.editor="Manohar Prasad";
	n17.establishedYear=1970;
	n17.headquarters="Manipal";
	n17.circulation=700000;
	n17.rating=4;

	Article a17=new Article();
	a17.articleId=117;
	a17.title="Coastal Tourism";
	a17.author="Pradeep Shetty";
	a17.category="Travel";
	a17.wordCount=910;
	a17.publishDate="26-03-2026";
	a17.location="Mangalore";
	a17.featured=false;
	n17.article=a17;


	NewsPaper n18=new NewsPaper();
	n18.newsPaperId=18;
	n18.newsPaperName="Vijaya Karnataka";
	n18.language="Kannada";
	n18.editor="Hariprakash Konemane";
	n18.establishedYear=1999;
	n18.headquarters="Bangalore";
	n18.circulation=1200000;
	n18.rating=5;

	Article a18=new Article();
	a18.articleId=118;
	a18.title="Metro Expansion";
	a18.author="Ramesh Gowda";
	a18.category="Infrastructure";
	a18.wordCount=890;
	a18.publishDate="27-03-2026";
	a18.location="Bangalore";
	a18.featured=true;
	n18.article=a18;


	NewsPaper n19=new NewsPaper();
	n19.newsPaperId=19;
	n19.newsPaperName="The Assam Tribune";
	n19.language="English";
	n19.editor="Pallav Saikia";
	n19.establishedYear=1939;
	n19.headquarters="Guwahati";
	n19.circulation=200000;
	n19.rating=3;

	Article a19=new Article();
	a19.articleId=119;
	a19.title="Tea Industry Update";
	a19.author="Anupam Das";
	a19.category="Business";
	a19.wordCount=860;
	a19.publishDate="28-03-2026";
	a19.location="Assam";
	a19.featured=false;
	n19.article=a19;


	NewsPaper n20=new NewsPaper();
	n20.newsPaperId=20;
	n20.newsPaperName="Daily Thanthi";
	n20.language="Tamil";
	n20.editor="Sivanthi Adithan";
	n20.establishedYear=1942;
	n20.headquarters="Chennai";
	n20.circulation=1600000;
	n20.rating=5;

	Article a20=new Article();
	a20.articleId=120;
	a20.title="Cinema Industry News";
	a20.author="Karthik Subramaniam";
	a20.category="Entertainment";
	a20.wordCount=870;
	a20.publishDate="29-03-2026";
	a20.location="Chennai";
	a20.featured=true;
	n20.article=a20;
	
	n1.getArticleDetails();
n2.getArticleDetails();
n3.getArticleDetails();
n4.getArticleDetails();
n5.getArticleDetails();
n6.getArticleDetails();
n7.getArticleDetails();
n8.getArticleDetails();
n9.getArticleDetails();
n10.getArticleDetails();
n11.getArticleDetails();
n12.getArticleDetails();
n13.getArticleDetails();
n14.getArticleDetails();
n15.getArticleDetails();
n16.getArticleDetails();
n17.getArticleDetails();
n18.getArticleDetails();
n19.getArticleDetails();
n20.getArticleDetails();
	}
}
