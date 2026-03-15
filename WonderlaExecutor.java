class WonderlaExecutor{

	public static void main(String[] args){

	Wonderla park1=new Wonderla();
	park1.wonderlaId=1;
	park1.parkName="Wonderla Bangalore";
	park1.location="Bangalore";
	park1.totalRides=60;
	park1.owner="V-Guard Group";
	park1.openingYear="2005";
	park1.ticketPrice=1200;
	park1.rating=5;

	LazyPool pool1=new LazyPool();
	pool1.poolId=101;
	pool1.poolName="Blue River";
	pool1.waterType="Fresh";
	pool1.depth=4.5;
	pool1.capacity=200;
	pool1.safetyLevel="High";
	pool1.section="Water Park";
	pool1.waveSystem=true;

	park1.lazyPool=pool1;


	Wonderla park2=new Wonderla();
	park2.wonderlaId=2;
	park2.parkName="Wonderla Kochi";
	park2.location="Kochi";
	park2.totalRides=55;
	park2.owner="V-Guard Group";
	park2.openingYear="2000";
	park2.ticketPrice=1100;
	park2.rating=5;

	LazyPool pool2=new LazyPool();
	pool2.poolId=102;
	pool2.poolName="Aqua Flow";
	pool2.waterType="Fresh";
	pool2.depth=4.0;
	pool2.capacity=180;
	pool2.safetyLevel="High";
	pool2.section="Water Zone";
	pool2.waveSystem=true;

	park2.lazyPool=pool2;


	Wonderla park3=new Wonderla();
	park3.wonderlaId=3;
	park3.parkName="Wonderla Hyderabad";
	park3.location="Hyderabad";
	park3.totalRides=50;
	park3.owner="V-Guard Group";
	park3.openingYear="2016";
	park3.ticketPrice=1150;
	park3.rating=4;

	LazyPool pool3=new LazyPool();
	pool3.poolId=103;
	pool3.poolName="River Glide";
	pool3.waterType="Fresh";
	pool3.depth=4.2;
	pool3.capacity=170;
	pool3.safetyLevel="High";
	pool3.section="Wave Zone";
	pool3.waveSystem=true;

	park3.lazyPool=pool3;


	Wonderla park4=new Wonderla();
	park4.wonderlaId=4;
	park4.parkName="Wonderla Chennai";
	park4.location="Chennai";
	park4.totalRides=48;
	park4.owner="V-Guard Group";
	park4.openingYear="2023";
	park4.ticketPrice=1250;
	park4.rating=4;

	LazyPool pool4=new LazyPool();
	pool4.poolId=104;
	pool4.poolName="Crystal Pool";
	pool4.waterType="Fresh";
	pool4.depth=3.8;
	pool4.capacity=160;
	pool4.safetyLevel="High";
	pool4.section="Water Section";
	pool4.waveSystem=true;

	park4.lazyPool=pool4;


	Wonderla park5=new Wonderla();
	park5.wonderlaId=5;
	park5.parkName="Wonderla Mysore";
	park5.location="Mysore";
	park5.totalRides=40;
	park5.owner="V-Guard Group";
	park5.openingYear="2022";
	park5.ticketPrice=1000;
	park5.rating=4;

	LazyPool pool5=new LazyPool();
	pool5.poolId=105;
	pool5.poolName="Wave River";
	pool5.waterType="Fresh";
	pool5.depth=3.5;
	pool5.capacity=150;
	pool5.safetyLevel="Medium";
	pool5.section="Kids Zone";
	pool5.waveSystem=true;

	park5.lazyPool=pool5;
	
		Wonderla park6=new Wonderla();
	park6.wonderlaId=6;
	park6.parkName="Wonderla Pune";
	park6.location="Pune";
	park6.totalRides=45;
	park6.owner="V-Guard Group";
	park6.openingYear="2021";
	park6.ticketPrice=1100;
	park6.rating=4;

	LazyPool pool6=new LazyPool();
	pool6.poolId=106;
	pool6.poolName="Aqua Drift";
	pool6.waterType="Fresh";
	pool6.depth=3.7;
	pool6.capacity=140;
	pool6.safetyLevel="High";
	pool6.section="Water Zone";
	pool6.waveSystem=true;

	park6.lazyPool=pool6;


	Wonderla park7=new Wonderla();
	park7.wonderlaId=7;
	park7.parkName="Wonderla Delhi";
	park7.location="Delhi";
	park7.totalRides=50;
	park7.owner="V-Guard Group";
	park7.openingYear="2022";
	park7.ticketPrice=1200;
	park7.rating=4;

	LazyPool pool7=new LazyPool();
	pool7.poolId=107;
	pool7.poolName="Blue Lagoon";
	pool7.waterType="Fresh";
	pool7.depth=3.9;
	pool7.capacity=160;
	pool7.safetyLevel="High";
	pool7.section="Wave Zone";
	pool7.waveSystem=true;

	park7.lazyPool=pool7;


	Wonderla park8=new Wonderla();
	park8.wonderlaId=8;
	park8.parkName="Wonderla Mumbai";
	park8.location="Mumbai";
	park8.totalRides=55;
	park8.owner="V-Guard Group";
	park8.openingYear="2023";
	park8.ticketPrice=1300;
	park8.rating=5;

	LazyPool pool8=new LazyPool();
	pool8.poolId=108;
	pool8.poolName="Ocean Drift";
	pool8.waterType="Fresh";
	pool8.depth=4.1;
	pool8.capacity=170;
	pool8.safetyLevel="High";
	pool8.section="Main Pool";
	pool8.waveSystem=true;

	park8.lazyPool=pool8;


	Wonderla park9=new Wonderla();
	park9.wonderlaId=9;
	park9.parkName="Wonderla Goa";
	park9.location="Goa";
	park9.totalRides=42;
	park9.owner="V-Guard Group";
	park9.openingYear="2021";
	park9.ticketPrice=1250;
	park9.rating=4;

	LazyPool pool9=new LazyPool();
	pool9.poolId=109;
	pool9.poolName="River Splash";
	pool9.waterType="Fresh";
	pool9.depth=3.6;
	pool9.capacity=150;
	pool9.safetyLevel="High";
	pool9.section="Water Area";
	pool9.waveSystem=true;

	park9.lazyPool=pool9;


	Wonderla park10=new Wonderla();
	park10.wonderlaId=10;
	park10.parkName="Wonderla Kolkata";
	park10.location="Kolkata";
	park10.totalRides=38;
	park10.owner="V-Guard Group";
	park10.openingYear="2020";
	park10.ticketPrice=1050;
	park10.rating=4;

	LazyPool pool10=new LazyPool();
	pool10.poolId=110;
	pool10.poolName="Crystal River";
	pool10.waterType="Fresh";
	pool10.depth=3.4;
	pool10.capacity=140;
	pool10.safetyLevel="Medium";
	pool10.section="Kids Zone";
	pool10.waveSystem=true;

	park10.lazyPool=pool10;


	Wonderla park11=new Wonderla();
	park11.wonderlaId=11;
	park11.parkName="Wonderla Ahmedabad";
	park11.location="Ahmedabad";
	park11.totalRides=40;
	park11.owner="V-Guard Group";
	park11.openingYear="2021";
	park11.ticketPrice=1080;
	park11.rating=4;

	LazyPool pool11=new LazyPool();
	pool11.poolId=111;
	pool11.poolName="Aqua Wave";
	pool11.waterType="Fresh";
	pool11.depth=3.8;
	pool11.capacity=145;
	pool11.safetyLevel="High";
	pool11.section="Wave Area";
	pool11.waveSystem=true;

	park11.lazyPool=pool11;


	Wonderla park12=new Wonderla();
	park12.wonderlaId=12;
	park12.parkName="Wonderla Jaipur";
	park12.location="Jaipur";
	park12.totalRides=36;
	park12.owner="V-Guard Group";
	park12.openingYear="2020";
	park12.ticketPrice=1000;
	park12.rating=4;

	LazyPool pool12=new LazyPool();
	pool12.poolId=112;
	pool12.poolName="Blue Stream";
	pool12.waterType="Fresh";
	pool12.depth=3.5;
	pool12.capacity=130;
	pool12.safetyLevel="Medium";
	pool12.section="Kids Zone";
	pool12.waveSystem=true;

	park12.lazyPool=pool12;


	Wonderla park13=new Wonderla();
	park13.wonderlaId=13;
	park13.parkName="Wonderla Indore";
	park13.location="Indore";
	park13.totalRides=37;
	park13.owner="V-Guard Group";
	park13.openingYear="2021";
	park13.ticketPrice=1040;
	park13.rating=4;

	LazyPool pool13=new LazyPool();
	pool13.poolId=113;
	pool13.poolName="Aqua Lake";
	pool13.waterType="Fresh";
	pool13.depth=3.6;
	pool13.capacity=135;
	pool13.safetyLevel="High";
	pool13.section="Water Park";
	pool13.waveSystem=true;

	park13.lazyPool=pool13;


	Wonderla park14=new Wonderla();
	park14.wonderlaId=14;
	park14.parkName="Wonderla Nagpur";
	park14.location="Nagpur";
	park14.totalRides=34;
	park14.owner="V-Guard Group";
	park14.openingYear="2019";
	park14.ticketPrice=980;
	park14.rating=3;

	LazyPool pool14=new LazyPool();
	pool14.poolId=114;
	pool14.poolName="River Drift";
	pool14.waterType="Fresh";
	pool14.depth=3.3;
	pool14.capacity=120;
	pool14.safetyLevel="Medium";
	pool14.section="Kids Zone";
	pool14.waveSystem=true;

	park14.lazyPool=pool14;


	Wonderla park15=new Wonderla();
	park15.wonderlaId=15;
	park15.parkName="Wonderla Surat";
	park15.location="Surat";
	park15.totalRides=39;
	park15.owner="V-Guard Group";
	park15.openingYear="2022";
	park15.ticketPrice=1070;
	park15.rating=4;

	LazyPool pool15=new LazyPool();
	pool15.poolId=115;
	pool15.poolName="Ocean Flow";
	pool15.waterType="Fresh";
	pool15.depth=3.7;
	pool15.capacity=140;
	pool15.safetyLevel="High";
	pool15.section="Main Pool";
	pool15.waveSystem=true;

	park15.lazyPool=pool15;
	
		Wonderla park16=new Wonderla();
	park16.wonderlaId=16;
	park16.parkName="Wonderla Bhopal";
	park16.location="Bhopal";
	park16.totalRides=35;
	park16.owner="V-Guard Group";
	park16.openingYear="2020";
	park16.ticketPrice=990;
	park16.rating=3;

	LazyPool pool16=new LazyPool();
	pool16.poolId=116;
	pool16.poolName="Crystal Flow";
	pool16.waterType="Fresh";
	pool16.depth=3.4;
	pool16.capacity=125;
	pool16.safetyLevel="Medium";
	pool16.section="Water Zone";
	pool16.waveSystem=true;

	park16.lazyPool=pool16;


	Wonderla park17=new Wonderla();
	park17.wonderlaId=17;
	park17.parkName="Wonderla Lucknow";
	park17.location="Lucknow";
	park17.totalRides=36;
	park17.owner="V-Guard Group";
	park17.openingYear="2021";
	park17.ticketPrice=1020;
	park17.rating=4;

	LazyPool pool17=new LazyPool();
	pool17.poolId=117;
	pool17.poolName="Aqua Drift";
	pool17.waterType="Fresh";
	pool17.depth=3.6;
	pool17.capacity=135;
	pool17.safetyLevel="High";
	pool17.section="Wave Zone";
	pool17.waveSystem=true;

	park17.lazyPool=pool17;


	Wonderla park18=new Wonderla();
	park18.wonderlaId=18;
	park18.parkName="Wonderla Chandigarh";
	park18.location="Chandigarh";
	park18.totalRides=38;
	park18.owner="V-Guard Group";
	park18.openingYear="2022";
	park18.ticketPrice=1080;
	park18.rating=4;

	LazyPool pool18=new LazyPool();
	pool18.poolId=118;
	pool18.poolName="Blue River";
	pool18.waterType="Fresh";
	pool18.depth=3.8;
	pool18.capacity=145;
	pool18.safetyLevel="High";
	pool18.section="Main Pool";
	pool18.waveSystem=true;

	park18.lazyPool=pool18;


	Wonderla park19=new Wonderla();
	park19.wonderlaId=19;
	park19.parkName="Wonderla Patna";
	park19.location="Patna";
	park19.totalRides=33;
	park19.owner="V-Guard Group";
	park19.openingYear="2019";
	park19.ticketPrice=950;
	park19.rating=3;

	LazyPool pool19=new LazyPool();
	pool19.poolId=119;
	pool19.poolName="Wave Drift";
	pool19.waterType="Fresh";
	pool19.depth=3.2;
	pool19.capacity=115;
	pool19.safetyLevel="Medium";
	pool19.section="Kids Zone";
	pool19.waveSystem=true;

	park19.lazyPool=pool19;


	Wonderla park20=new Wonderla();
	park20.wonderlaId=20;
	park20.parkName="Wonderla Guwahati";
	park20.location="Guwahati";
	park20.totalRides=34;
	park20.owner="V-Guard Group";
	park20.openingYear="2021";
	park20.ticketPrice=1000;
	park20.rating=4;

	LazyPool pool20=new LazyPool();
	pool20.poolId=120;
	pool20.poolName="Ocean Drift";
	pool20.waterType="Fresh";
	pool20.depth=3.5;
	pool20.capacity=130;
	pool20.safetyLevel="High";
	pool20.section="Water Park";
	pool20.waveSystem=true;

	park20.lazyPool=pool20;
	
	park1.getLazyPoolDetails();
park2.getLazyPoolDetails();
park3.getLazyPoolDetails();
park4.getLazyPoolDetails();
park5.getLazyPoolDetails();
park6.getLazyPoolDetails();
park7.getLazyPoolDetails();
park8.getLazyPoolDetails();
park9.getLazyPoolDetails();
park10.getLazyPoolDetails();
park11.getLazyPoolDetails();
park12.getLazyPoolDetails();
park13.getLazyPoolDetails();
park14.getLazyPoolDetails();
park15.getLazyPoolDetails();
park16.getLazyPoolDetails();
park17.getLazyPoolDetails();
park18.getLazyPoolDetails();
park19.getLazyPoolDetails();
park20.getLazyPoolDetails();
	}
}

	
	