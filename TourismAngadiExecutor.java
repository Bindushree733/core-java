class TourismAngadiExecutor{

	public static void main(String[] args){

	TourismAngadi t1=new TourismAngadi();
	t1.tourismId=1;
	t1.agencyName="Tourism Angadi";
	t1.location="Bangalore";
	t1.owner="Ramesh";
	t1.establishedYear=2015;
	t1.totalPackages=25;
	t1.contactNumber="9876543210";
	t1.rating=5;

	Package p1=new Package();
	p1.packageId=101;
	p1.packageName="Goa Beach Trip";
	p1.destination="Goa";
	p1.durationDays=4;
	p1.price=15000;
	p1.transport="Bus";
	p1.hotelType="3 Star";
	p1.guideIncluded=true;

	t1.pack=p1;


	TourismAngadi t2=new TourismAngadi();
	t2.tourismId=2;
	t2.agencyName="Tourism Angadi";
	t2.location="Mysore";
	t2.owner="Mahesh";
	t2.establishedYear=2016;
	t2.totalPackages=20;
	t2.contactNumber="9123456780";
	t2.rating=4;

	Package p2=new Package();
	p2.packageId=102;
	p2.packageName="Kerala Backwaters";
	p2.destination="Kerala";
	p2.durationDays=5;
	p2.price=20000;
	p2.transport="Train";
	p2.hotelType="4 Star";
	p2.guideIncluded=true;

	t2.pack=p2;


	TourismAngadi t3=new TourismAngadi();
	t3.tourismId=3;
	t3.agencyName="Tourism Angadi";
	t3.location="Hyderabad";
	t3.owner="Suresh";
	t3.establishedYear=2014;
	t3.totalPackages=30;
	t3.contactNumber="9988776655";
	t3.rating=5;

	Package p3=new Package();
	p3.packageId=103;
	p3.packageName="Manali Snow Tour";
	p3.destination="Manali";
	p3.durationDays=6;
	p3.price=25000;
	p3.transport="Flight";
	p3.hotelType="4 Star";
	p3.guideIncluded=true;

	t3.pack=p3;


	TourismAngadi t4=new TourismAngadi();
	t4.tourismId=4;
	t4.agencyName="Tourism Angadi";
	t4.location="Chennai";
	t4.owner="Karthik";
	t4.establishedYear=2017;
	t4.totalPackages=18;
	t4.contactNumber="9012345678";
	t4.rating=4;

	Package p4=new Package();
	p4.packageId=104;
	p4.packageName="Ooty Hill Station";
	p4.destination="Ooty";
	p4.durationDays=3;
	p4.price=12000;
	p4.transport="Bus";
	p4.hotelType="3 Star";
	p4.guideIncluded=false;

	t4.pack=p4;


	TourismAngadi t5=new TourismAngadi();
	t5.tourismId=5;
	t5.agencyName="Tourism Angadi";
	t5.location="Delhi";
	t5.owner="Amit";
	t5.establishedYear=2013;
	t5.totalPackages=35;
	t5.contactNumber="9090909090";
	t5.rating=5;

	Package p5=new Package();
	p5.packageId=105;
	p5.packageName="Golden Triangle";
	p5.destination="Delhi-Agra-Jaipur";
	p5.durationDays=5;
	p5.price=22000;
	p5.transport="Bus";
	p5.hotelType="4 Star";
	p5.guideIncluded=true;

	t5.pack=p5;
	
		TourismAngadi t6=new TourismAngadi();
	t6.tourismId=6;
	t6.agencyName="Tourism Angadi";
	t6.location="Pune";
	t6.owner="Rajesh";
	t6.establishedYear=2016;
	t6.totalPackages=22;
	t6.contactNumber="9876501234";
	t6.rating=4;

	Package p6=new Package();
	p6.packageId=106;
	p6.packageName="Shimla Tour";
	p6.destination="Shimla";
	p6.durationDays=5;
	p6.price=21000;
	p6.transport="Train";
	p6.hotelType="3 Star";
	p6.guideIncluded=true;

	t6.pack=p6;


	TourismAngadi t7=new TourismAngadi();
	t7.tourismId=7;
	t7.agencyName="Tourism Angadi";
	t7.location="Mumbai";
	t7.owner="Deepak";
	t7.establishedYear=2012;
	t7.totalPackages=28;
	t7.contactNumber="9123409876";
	t7.rating=5;

	Package p7=new Package();
	p7.packageId=107;
	p7.packageName="Ladakh Adventure";
	p7.destination="Ladakh";
	p7.durationDays=7;
	p7.price=35000;
	p7.transport="Flight";
	p7.hotelType="4 Star";
	p7.guideIncluded=true;

	t7.pack=p7;


	TourismAngadi t8=new TourismAngadi();
	t8.tourismId=8;
	t8.agencyName="Tourism Angadi";
	t8.location="Kolkata";
	t8.owner="Subhash";
	t8.establishedYear=2014;
	t8.totalPackages=18;
	t8.contactNumber="9988123456";
	t8.rating=4;

	Package p8=new Package();
	p8.packageId=108;
	p8.packageName="Darjeeling Trip";
	p8.destination="Darjeeling";
	p8.durationDays=4;
	p8.price=18000;
	p8.transport="Train";
	p8.hotelType="3 Star";
	p8.guideIncluded=false;

	t8.pack=p8;


	TourismAngadi t9=new TourismAngadi();
	t9.tourismId=9;
	t9.agencyName="Tourism Angadi";
	t9.location="Jaipur";
	t9.owner="Ravi";
	t9.establishedYear=2013;
	t9.totalPackages=20;
	t9.contactNumber="9098765432";
	t9.rating=4;

	Package p9=new Package();
	p9.packageId=109;
	p9.packageName="Rajasthan Heritage";
	p9.destination="Jaipur-Udaipur";
	p9.durationDays=6;
	p9.price=24000;
	p9.transport="Bus";
	p9.hotelType="4 Star";
	p9.guideIncluded=true;

	t9.pack=p9;


	TourismAngadi t10=new TourismAngadi();
	t10.tourismId=10;
	t10.agencyName="Tourism Angadi";
	t10.location="Ahmedabad";
	t10.owner="Mahendra";
	t10.establishedYear=2015;
	t10.totalPackages=19;
	t10.contactNumber="9345612789";
	t10.rating=4;

	Package p10=new Package();
	p10.packageId=110;
	p10.packageName="Kutch Desert Festival";
	p10.destination="Kutch";
	p10.durationDays=3;
	p10.price=14000;
	p10.transport="Bus";
	p10.hotelType="3 Star";
	p10.guideIncluded=false;

	t10.pack=p10;


	TourismAngadi t11=new TourismAngadi();
	t11.tourismId=11;
	t11.agencyName="Tourism Angadi";
	t11.location="Bhopal";
	t11.owner="Arvind";
	t11.establishedYear=2011;
	t11.totalPackages=16;
	t11.contactNumber="9871234560";
	t11.rating=3;

	Package p11=new Package();
	p11.packageId=111;
	p11.packageName="Khajuraho Tour";
	p11.destination="Khajuraho";
	p11.durationDays=3;
	p11.price=13000;
	p11.transport="Train";
	p11.hotelType="3 Star";
	p11.guideIncluded=true;

	t11.pack=p11;


	TourismAngadi t12=new TourismAngadi();
	t12.tourismId=12;
	t12.agencyName="Tourism Angadi";
	t12.location="Patna";
	t12.owner="Sanjay";
	t12.establishedYear=2016;
	t12.totalPackages=14;
	t12.contactNumber="9456123789";
	t12.rating=3;

	Package p12=new Package();
	p12.packageId=112;
	p12.packageName="Bodh Gaya Tour";
	p12.destination="Bodh Gaya";
	p12.durationDays=2;
	p12.price=9000;
	p12.transport="Bus";
	p12.hotelType="2 Star";
	p12.guideIncluded=true;

	t12.pack=p12;


	TourismAngadi t13=new TourismAngadi();
	t13.tourismId=13;
	t13.agencyName="Tourism Angadi";
	t13.location="Lucknow";
	t13.owner="Imran";
	t13.establishedYear=2014;
	t13.totalPackages=21;
	t13.contactNumber="9988456123";
	t13.rating=4;

	Package p13=new Package();
	p13.packageId=113;
	p13.packageName="Varanasi Pilgrimage";
	p13.destination="Varanasi";
	p13.durationDays=3;
	p13.price=11000;
	p13.transport="Train";
	p13.hotelType="3 Star";
	p13.guideIncluded=true;

	t13.pack=p13;


	TourismAngadi t14=new TourismAngadi();
	t14.tourismId=14;
	t14.agencyName="Tourism Angadi";
	t14.location="Trivandrum";
	t14.owner="Joseph";
	t14.establishedYear=2013;
	t14.totalPackages=23;
	t14.contactNumber="9001122334";
	t14.rating=5;

	Package p14=new Package();
	p14.packageId=114;
	p14.packageName="Kanyakumari Sunset";
	p14.destination="Kanyakumari";
	p14.durationDays=2;
	p14.price=8000;
	p14.transport="Bus";
	p14.hotelType="3 Star";
	p14.guideIncluded=false;

	t14.pack=p14;


	TourismAngadi t15=new TourismAngadi();
	t15.tourismId=15;
	t15.agencyName="Tourism Angadi";
	t15.location="Mangalore";
	t15.owner="Prakash";
	t15.establishedYear=2017;
	t15.totalPackages=17;
	t15.contactNumber="9887766554";
	t15.rating=4;

	Package p15=new Package();
	p15.packageId=115;
	p15.packageName="Coorg Coffee Tour";
	p15.destination="Coorg";
	p15.durationDays=3;
	p15.price=12000;
	p15.transport="Bus";
	p15.hotelType="3 Star";
	p15.guideIncluded=true;

	t15.pack=p15;
	
		TourismAngadi t16=new TourismAngadi();
	t16.tourismId=16;
	t16.agencyName="Tourism Angadi";
	t16.location="Goa";
	t16.owner="Anthony";
	t16.establishedYear=2012;
	t16.totalPackages=24;
	t16.contactNumber="9011223344";
	t16.rating=5;

	Package p16=new Package();
	p16.packageId=116;
	p16.packageName="Goa Beach Festival";
	p16.destination="Goa";
	p16.durationDays=4;
	p16.price=16000;
	p16.transport="Bus";
	p16.hotelType="4 Star";
	p16.guideIncluded=true;

	t16.pack=p16;


	TourismAngadi t17=new TourismAngadi();
	t17.tourismId=17;
	t17.agencyName="Tourism Angadi";
	t17.location="Nagpur";
	t17.owner="Sanjay";
	t17.establishedYear=2015;
	t17.totalPackages=19;
	t17.contactNumber="9871234500";
	t17.rating=4;

	Package p17=new Package();
	p17.packageId=117;
	p17.packageName="Tadoba Jungle Safari";
	p17.destination="Tadoba";
	p17.durationDays=3;
	p17.price=14000;
	p17.transport="Bus";
	p17.hotelType="3 Star";
	p17.guideIncluded=true;

	t17.pack=p17;


	TourismAngadi t18=new TourismAngadi();
	t18.tourismId=18;
	t18.agencyName="Tourism Angadi";
	t18.location="Srinagar";
	t18.owner="Yusuf";
	t18.establishedYear=2013;
	t18.totalPackages=26;
	t18.contactNumber="9988770011";
	t18.rating=5;

	Package p18=new Package();
	p18.packageId=118;
	p18.packageName="Kashmir Valley";
	p18.destination="Srinagar-Gulmarg";
	p18.durationDays=5;
	p18.price=28000;
	p18.transport="Flight";
	p18.hotelType="4 Star";
	p18.guideIncluded=true;

	t18.pack=p18;


	TourismAngadi t19=new TourismAngadi();
	t19.tourismId=19;
	t19.agencyName="Tourism Angadi";
	t19.location="Rishikesh";
	t19.owner="Harish";
	t19.establishedYear=2016;
	t19.totalPackages=15;
	t19.contactNumber="9876541122";
	t19.rating=4;

	Package p19=new Package();
	p19.packageId=119;
	p19.packageName="River Rafting Adventure";
	p19.destination="Rishikesh";
	p19.durationDays=2;
	p19.price=9000;
	p19.transport="Bus";
	p19.hotelType="2 Star";
	p19.guideIncluded=true;

	t19.pack=p19;


	TourismAngadi t20=new TourismAngadi();
	t20.tourismId=20;
	t20.agencyName="Tourism Angadi";
	t20.location="Gangtok";
	t20.owner="Sonam";
	t20.establishedYear=2014;
	t20.totalPackages=21;
	t20.contactNumber="9900112233";
	t20.rating=5;

	Package p20=new Package();
	p20.packageId=120;
	p20.packageName="Sikkim Mountain Tour";
	p20.destination="Gangtok";
	p20.durationDays=4;
	p20.price=19000;
	p20.transport="Flight";
	p20.hotelType="3 Star";
	p20.guideIncluded=true;

	t20.pack=p20;
	
	t1.getPackageDetails();
t2.getPackageDetails();
t3.getPackageDetails();
t4.getPackageDetails();
t5.getPackageDetails();
t6.getPackageDetails();
t7.getPackageDetails();
t8.getPackageDetails();
t9.getPackageDetails();
t10.getPackageDetails();
t11.getPackageDetails();
t12.getPackageDetails();
t13.getPackageDetails();
t14.getPackageDetails();
t15.getPackageDetails();
t16.getPackageDetails();
t17.getPackageDetails();
t18.getPackageDetails();
t19.getPackageDetails();
t20.getPackageDetails();
	}
}
