class ProductionHouseExecutor{

	public static void main(String[] args){

	ProductionHouse ph1=new ProductionHouse();
	ph1.houseId=1;
	ph1.houseName="Dharma Productions";
	ph1.location="Mumbai";
	ph1.establishedYear=1979;
	ph1.founder="Yash Johar";
	ph1.totalMovies=50;
	ph1.revenue=500000000;
	ph1.rating=5;

	Movie mv1=new Movie();
	mv1.movieId=101;
	mv1.movieName="Kabhi Khushi Kabhi Gham";
	mv1.genre="Drama";
	mv1.director="Karan Johar";
	mv1.releaseYear=2001;
	mv1.budget=40000000;
	mv1.hero="Shah Rukh Khan";
	mv1.hit=true;

	ph1.movie=mv1;


	ProductionHouse ph2=new ProductionHouse();
	ph2.houseId=2;
	ph2.houseName="Red Chillies Entertainment";
	ph2.location="Mumbai";
	ph2.establishedYear=2002;
	ph2.founder="Shah Rukh Khan";
	ph2.totalMovies=30;
	ph2.revenue=300000000;
	ph2.rating=5;

	Movie mv2=new Movie();
	mv2.movieId=102;
	mv2.movieName="Chennai Express";
	mv2.genre="Action Comedy";
	mv2.director="Rohit Shetty";
	mv2.releaseYear=2013;
	mv2.budget=70000000;
	mv2.hero="Shah Rukh Khan";
	mv2.hit=true;

	ph2.movie=mv2;


	ProductionHouse ph3=new ProductionHouse();
	ph3.houseId=3;
	ph3.houseName="Yash Raj Films";
	ph3.location="Mumbai";
	ph3.establishedYear=1970;
	ph3.founder="Yash Chopra";
	ph3.totalMovies=80;
	ph3.revenue=800000000;
	ph3.rating=5;

	Movie mv3=new Movie();
	mv3.movieId=103;
	mv3.movieName="Pathaan";
	mv3.genre="Action";
	mv3.director="Siddharth Anand";
	mv3.releaseYear=2023;
	mv3.budget=250000000;
	mv3.hero="Shah Rukh Khan";
	mv3.hit=true;

	ph3.movie=mv3;


	ProductionHouse ph4=new ProductionHouse();
	ph4.houseId=4;
	ph4.houseName="Hombale Films";
	ph4.location="Bangalore";
	ph4.establishedYear=2012;
	ph4.founder="Vijay Kiragandur";
	ph4.totalMovies=15;
	ph4.revenue=600000000;
	ph4.rating=5;

	Movie mv4=new Movie();
	mv4.movieId=104;
	mv4.movieName="KGF Chapter 2";
	mv4.genre="Action";
	mv4.director="Prashanth Neel";
	mv4.releaseYear=2022;
	mv4.budget=100000000;
	mv4.hero="Yash";
	mv4.hit=true;

	ph4.movie=mv4;


	ProductionHouse ph5=new ProductionHouse();
	ph5.houseId=5;
	ph5.houseName="Mythri Movie Makers";
	ph5.location="Hyderabad";
	ph5.establishedYear=2015;
	ph5.founder="Naveen Yerneni";
	ph5.totalMovies=20;
	ph5.revenue=450000000;
	ph5.rating=4;

	Movie mv5=new Movie();
	mv5.movieId=105;
	mv5.movieName="Pushpa";
	mv5.genre="Action";
	mv5.director="Sukumar";
	mv5.releaseYear=2021;
	mv5.budget=80000000;
	mv5.hero="Allu Arjun";
	mv5.hit=true;

	ph5.movie=mv5;
	
		ProductionHouse ph6=new ProductionHouse();
	ph6.houseId=6;
	ph6.houseName="Geetha Arts";
	ph6.location="Hyderabad";
	ph6.establishedYear=1972;
	ph6.founder="Allu Aravind";
	ph6.totalMovies=40;
	ph6.revenue=300000000;
	ph6.rating=4;

	Movie mv6=new Movie();
	mv6.movieId=106;
	mv6.movieName="Ala Vaikunthapurramuloo";
	mv6.genre="Drama";
	mv6.director="Trivikram";
	mv6.releaseYear=2020;
	mv6.budget=70000000;
	mv6.hero="Allu Arjun";
	mv6.hit=true;

	ph6.movie=mv6;


	ProductionHouse ph7=new ProductionHouse();
	ph7.houseId=7;
	ph7.houseName="AVM Productions";
	ph7.location="Chennai";
	ph7.establishedYear=1945;
	ph7.founder="A V Meiyappan";
	ph7.totalMovies=100;
	ph7.revenue=400000000;
	ph7.rating=5;

	Movie mv7=new Movie();
	mv7.movieId=107;
	mv7.movieName="Sivaji";
	mv7.genre="Action";
	mv7.director="Shankar";
	mv7.releaseYear=2007;
	mv7.budget=90000000;
	mv7.hero="Rajinikanth";
	mv7.hit=true;

	ph7.movie=mv7;


	ProductionHouse ph8=new ProductionHouse();
	ph8.houseId=8;
	ph8.houseName="Sun Pictures";
	ph8.location="Chennai";
	ph8.establishedYear=2000;
	ph8.founder="Kalanithi Maran";
	ph8.totalMovies=30;
	ph8.revenue=350000000;
	ph8.rating=4;

	Movie mv8=new Movie();
	mv8.movieId=108;
	mv8.movieName="Jailer";
	mv8.genre="Action";
	mv8.director="Nelson";
	mv8.releaseYear=2023;
	mv8.budget=120000000;
	mv8.hero="Rajinikanth";
	mv8.hit=true;

	ph8.movie=mv8;


	ProductionHouse ph9=new ProductionHouse();
	ph9.houseId=9;
	ph9.houseName="Excel Entertainment";
	ph9.location="Mumbai";
	ph9.establishedYear=1999;
	ph9.founder="Farhan Akhtar";
	ph9.totalMovies=25;
	ph9.revenue=200000000;
	ph9.rating=4;

	Movie mv9=new Movie();
	mv9.movieId=109;
	mv9.movieName="Don";
	mv9.genre="Action";
	mv9.director="Farhan Akhtar";
	mv9.releaseYear=2006;
	mv9.budget=40000000;
	mv9.hero="Shah Rukh Khan";
	mv9.hit=true;

	ph9.movie=mv9;


	ProductionHouse ph10=new ProductionHouse();
	ph10.houseId=10;
	ph10.houseName="Balaji Motion Pictures";
	ph10.location="Mumbai";
	ph10.establishedYear=2001;
	ph10.founder="Ekta Kapoor";
	ph10.totalMovies=35;
	ph10.revenue=250000000;
	ph10.rating=4;

	Movie mv10=new Movie();
	mv10.movieId=110;
	mv10.movieName="The Dirty Picture";
	mv10.genre="Biography";
	mv10.director="Milan Luthria";
	mv10.releaseYear=2011;
	mv10.budget=30000000;
	mv10.hero="Vidya Balan";
	mv10.hit=true;

	ph10.movie=mv10;


	ProductionHouse ph11=new ProductionHouse();
	ph11.houseId=11;
	ph11.houseName="RSVP Movies";
	ph11.location="Mumbai";
	ph11.establishedYear=2017;
	ph11.founder="Ronnie Screwvala";
	ph11.totalMovies=15;
	ph11.revenue=150000000;
	ph11.rating=4;

	Movie mv11=new Movie();
	mv11.movieId=111;
	mv11.movieName="Uri";
	mv11.genre="War";
	mv11.director="Aditya Dhar";
	mv11.releaseYear=2019;
	mv11.budget=25000000;
	mv11.hero="Vicky Kaushal";
	mv11.hit=true;

	ph11.movie=mv11;


	ProductionHouse ph12=new ProductionHouse();
	ph12.houseId=12;
	ph12.houseName="Lyca Productions";
	ph12.location="Chennai";
	ph12.establishedYear=2014;
	ph12.founder="Subaskaran";
	ph12.totalMovies=20;
	ph12.revenue=450000000;
	ph12.rating=4;

	Movie mv12=new Movie();
	mv12.movieId=112;
	mv12.movieName="2.0";
	mv12.genre="Sci-Fi";
	mv12.director="Shankar";
	mv12.releaseYear=2018;
	mv12.budget=300000000;
	mv12.hero="Rajinikanth";
	mv12.hit=true;

	ph12.movie=mv12;


	ProductionHouse ph13=new ProductionHouse();
	ph13.houseId=13;
	ph13.houseName="PVP Cinema";
	ph13.location="Hyderabad";
	ph13.establishedYear=2011;
	ph13.founder="Prasad V Potluri";
	ph13.totalMovies=10;
	ph13.revenue=100000000;
	ph13.rating=3;

	Movie mv13=new Movie();
	mv13.movieId=113;
	mv13.movieName="Oopiri";
	mv13.genre="Drama";
	mv13.director="Vamsi Paidipally";
	mv13.releaseYear=2016;
	mv13.budget=35000000;
	mv13.hero="Nagarjuna";
	mv13.hit=true;

	ph13.movie=mv13;


	ProductionHouse ph14=new ProductionHouse();
	ph14.houseId=14;
	ph14.houseName="People Media Factory";
	ph14.location="Hyderabad";
	ph14.establishedYear=2013;
	ph14.founder="T G Vishwa Prasad";
	ph14.totalMovies=18;
	ph14.revenue=200000000;
	ph14.rating=4;

	Movie mv14=new Movie();
	mv14.movieId=114;
	mv14.movieName="Karthikeya 2";
	mv14.genre="Mystery";
	mv14.director="Chandoo Mondeti";
	mv14.releaseYear=2022;
	mv14.budget=30000000;
	mv14.hero="Nikhil";
	mv14.hit=true;

	ph14.movie=mv14;


	ProductionHouse ph15=new ProductionHouse();
	ph15.houseId=15;
	ph15.houseName="DVV Entertainment";
	ph15.location="Hyderabad";
	ph15.establishedYear=1993;
	ph15.founder="D V V Danayya";
	ph15.totalMovies=25;
	ph15.revenue=600000000;
	ph15.rating=5;

	Movie mv15=new Movie();
	mv15.movieId=115;
	mv15.movieName="RRR";
	mv15.genre="Action";
	mv15.director="S S Rajamouli";
	mv15.releaseYear=2022;
	mv15.budget=550000000;
	mv15.hero="Ram Charan";
	mv15.hit=true;

	ph15.movie=mv15;
	
		ProductionHouse ph16=new ProductionHouse();
	ph16.houseId=16;
	ph16.houseName="AGS Entertainment";
	ph16.location="Chennai";
	ph16.establishedYear=2006;
	ph16.founder="Kalpathi Agoram";
	ph16.totalMovies=20;
	ph16.revenue=200000000;
	ph16.rating=4;

	Movie mv16=new Movie();
	mv16.movieId=116;
	mv16.movieName="Bigil";
	mv16.genre="Sports Drama";
	mv16.director="Atlee";
	mv16.releaseYear=2019;
	mv16.budget=180000000;
	mv16.hero="Vijay";
	mv16.hit=true;

	ph16.movie=mv16;


	ProductionHouse ph17=new ProductionHouse();
	ph17.houseId=17;
	ph17.houseName="Sri Venkateswara Creations";
	ph17.location="Hyderabad";
	ph17.establishedYear=2003;
	ph17.founder="Dil Raju";
	ph17.totalMovies=35;
	ph17.revenue=350000000;
	ph17.rating=5;

	Movie mv17=new Movie();
	mv17.movieId=117;
	mv17.movieName="Fidaa";
	mv17.genre="Romance";
	mv17.director="Sekhar Kammula";
	mv17.releaseYear=2017;
	mv17.budget=20000000;
	mv17.hero="Varun Tej";
	mv17.hit=true;

	ph17.movie=mv17;


	ProductionHouse ph18=new ProductionHouse();
	ph18.houseId=18;
	ph18.houseName="Sitara Entertainments";
	ph18.location="Hyderabad";
	ph18.establishedYear=2013;
	ph18.founder="Suryadevara Naga Vamsi";
	ph18.totalMovies=22;
	ph18.revenue=250000000;
	ph18.rating=4;

	Movie mv18=new Movie();
	mv18.movieId=118;
	mv18.movieName="DJ Tillu";
	mv18.genre="Comedy";
	mv18.director="Vimal Krishna";
	mv18.releaseYear=2022;
	mv18.budget=15000000;
	mv18.hero="Siddu Jonnalagadda";
	mv18.hit=true;

	ph18.movie=mv18;


	ProductionHouse ph19=new ProductionHouse();
	ph19.houseId=19;
	ph19.houseName="Aashirvad Cinemas";
	ph19.location="Kerala";
	ph19.establishedYear=2000;
	ph19.founder="Antony Perumbavoor";
	ph19.totalMovies=30;
	ph19.revenue=180000000;
	ph19.rating=4;

	Movie mv19=new Movie();
	mv19.movieId=119;
	mv19.movieName="Drishyam";
	mv19.genre="Thriller";
	mv19.director="Jeethu Joseph";
	mv19.releaseYear=2013;
	mv19.budget=5000000;
	mv19.hero="Mohanlal";
	mv19.hit=true;

	ph19.movie=mv19;


	ProductionHouse ph20=new ProductionHouse();
	ph20.houseId=20;
	ph20.houseName="Prabhas Home Productions";
	ph20.location="Hyderabad";
	ph20.establishedYear=2015;
	ph20.founder="Prabhas";
	ph20.totalMovies=10;
	ph20.revenue=400000000;
	ph20.rating=5;

	Movie mv20=new Movie();
	mv20.movieId=120;
	mv20.movieName="Salaar";
	mv20.genre="Action";
	mv20.director="Prashanth Neel";
	mv20.releaseYear=2023;
	mv20.budget=400000000;
	mv20.hero="Prabhas";
	mv20.hit=true;

	ph20.movie=mv20;
	
	ph1.getMovieDetails();
ph2.getMovieDetails();
ph3.getMovieDetails();
ph4.getMovieDetails();
ph5.getMovieDetails();
ph6.getMovieDetails();
ph7.getMovieDetails();
ph8.getMovieDetails();
ph9.getMovieDetails();
ph10.getMovieDetails();
ph11.getMovieDetails();
ph12.getMovieDetails();
ph13.getMovieDetails();
ph14.getMovieDetails();
ph15.getMovieDetails();
ph16.getMovieDetails();
ph17.getMovieDetails();
ph18.getMovieDetails();
ph19.getMovieDetails();
ph20.getMovieDetails();
	}
}
