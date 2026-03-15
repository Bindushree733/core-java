class TrainExecutor{

public static void main(String[] args){

Train t1=new Train();
t1.trainId=101;
t1.trainName="Shatabdi";
t1.source="Bangalore";
t1.destination="Chennai";
t1.boggyCount=12;
t1.ticketPrice=850;

Boggy b1=new Boggy();
b1.boggyId=1;
b1.boggyType="AC";
b1.seatCount=72;
b1.color="Blue";
b1.manufacturer="ICF";
b1.weight=40.5;
t1.boggy=b1;


Train t2=new Train();
t2.trainId=102;
t2.trainName="Rajdhani";
t2.source="Delhi";
t2.destination="Mumbai";
t2.boggyCount=15;
t2.ticketPrice=1200;

Boggy b2=new Boggy();
b2.boggyId=2;
b2.boggyType="Sleeper";
b2.seatCount=64;
b2.color="Red";
b2.manufacturer="BEML";
b2.weight=42.0;
t2.boggy=b2;


Train t3=new Train();
t3.trainId=103;
t3.trainName="Duronto";
t3.source="Kolkata";
t3.destination="Delhi";
t3.boggyCount=10;
t3.ticketPrice=1000;

Boggy b3=new Boggy();
b3.boggyId=3;
b3.boggyType="AC";
b3.seatCount=70;
b3.color="Green";
b3.manufacturer="ICF";
b3.weight=39.5;
t3.boggy=b3;


Train t4=new Train();
t4.trainId=104;
t4.trainName="GaribRath";
t4.source="Patna";
t4.destination="Delhi";
t4.boggyCount=14;
t4.ticketPrice=700;

Boggy b4=new Boggy();
b4.boggyId=4;
b4.boggyType="3AC";
b4.seatCount=72;
b4.color="Blue";
b4.manufacturer="RWF";
b4.weight=41.2;
t4.boggy=b4;


Train t5=new Train();
t5.trainId=105;
t5.trainName="VandeBharat";
t5.source="Chennai";
t5.destination="Mysore";
t5.boggyCount=8;
t5.ticketPrice=900;

Boggy b5=new Boggy();
b5.boggyId=5;
b5.boggyType="Executive";
b5.seatCount=52;
b5.color="White";
b5.manufacturer="ICF";
b5.weight=38.5;
t5.boggy=b5;


Train t6=new Train();
t6.trainId=106;
t6.trainName="Intercity";
t6.source="Bangalore";
t6.destination="Hubli";
t6.boggyCount=11;
t6.ticketPrice=600;

Boggy b6=new Boggy();
b6.boggyId=6;
b6.boggyType="ChairCar";
b6.seatCount=80;
b6.color="Grey";
b6.manufacturer="BEML";
b6.weight=40.3;
t6.boggy=b6;


Train t7=new Train();
t7.trainId=107;
t7.trainName="JanShatabdi";
t7.source="Hyderabad";
t7.destination="Vijayawada";
t7.boggyCount=9;
t7.ticketPrice=550;

Boggy b7=new Boggy();
b7.boggyId=7;
b7.boggyType="AC";
b7.seatCount=60;
b7.color="Blue";
b7.manufacturer="ICF";
b7.weight=39.0;
t7.boggy=b7;


Train t8=new Train();
t8.trainId=108;
t8.trainName="Humsafar";
t8.source="Delhi";
t8.destination="Lucknow";
t8.boggyCount=13;
t8.ticketPrice=750;

Boggy b8=new Boggy();
b8.boggyId=8;
b8.boggyType="Sleeper";
b8.seatCount=68;
b8.color="Purple";
b8.manufacturer="RWF";
b8.weight=41.8;
t8.boggy=b8;


Train t9=new Train();
t9.trainId=109;
t9.trainName="Tejas";
t9.source="Mumbai";
t9.destination="Goa";
t9.boggyCount=10;
t9.ticketPrice=950;

Boggy b9=new Boggy();
b9.boggyId=9;
b9.boggyType="Executive";
b9.seatCount=54;
b9.color="Yellow";
b9.manufacturer="ICF";
b9.weight=37.9;
t9.boggy=b9;


Train t10=new Train();
t10.trainId=110;
t10.trainName="Express";
t10.source="Mysore";
t10.destination="Bangalore";
t10.boggyCount=12;
t10.ticketPrice=400;

Boggy b10=new Boggy();
b10.boggyId=10;
b10.boggyType="Sleeper";
b10.seatCount=70;
b10.color="Blue";
b10.manufacturer="BEML";
b10.weight=40.1;
t10.boggy=b10;



Train t11=new Train();
t11.trainId=111;
t11.trainName="Superfast";
t11.source="Pune";
t11.destination="Nagpur";
t11.boggyCount=11;
t11.ticketPrice=650;

Boggy b11=new Boggy();
b11.boggyId=11;
b11.boggyType="AC";
b11.seatCount=72;
b11.color="Blue";
b11.manufacturer="ICF";
b11.weight=40.0;
t11.boggy=b11;


Train t12=new Train();
t12.trainId=112;
t12.trainName="Passenger";
t12.source="Madurai";
t12.destination="Trichy";
t12.boggyCount=8;
t12.ticketPrice=150;

Boggy b12=new Boggy();
b12.boggyId=12;
b12.boggyType="General";
b12.seatCount=100;
b12.color="Brown";
b12.manufacturer="BEML";
b12.weight=42.3;
t12.boggy=b12;


Train t13=new Train();
t13.trainId=113;
t13.trainName="Local";
t13.source="Chennai";
t13.destination="Tambaram";
t13.boggyCount=6;
t13.ticketPrice=50;

Boggy b13=new Boggy();
b13.boggyId=13;
b13.boggyType="General";
b13.seatCount=120;
b13.color="Green";
b13.manufacturer="RWF";
b13.weight=43.1;
t13.boggy=b13;


Train t14=new Train();
t14.trainId=114;
t14.trainName="MetroLink";
t14.source="Delhi";
t14.destination="Noida";
t14.boggyCount=7;
t14.ticketPrice=60;

Boggy b14=new Boggy();
b14.boggyId=14;
b14.boggyType="ChairCar";
b14.seatCount=90;
b14.color="Silver";
b14.manufacturer="BEML";
b14.weight=39.7;
t14.boggy=b14;


Train t15=new Train();
t15.trainId=115;
t15.trainName="NightExpress";
t15.source="Bangalore";
t15.destination="Hyderabad";
t15.boggyCount=12;
t15.ticketPrice=720;

Boggy b15=new Boggy();
b15.boggyId=15;
b15.boggyType="Sleeper";
b15.seatCount=72;
b15.color="Blue";
b15.manufacturer="ICF";
b15.weight=40.8;
t15.boggy=b15;


Train t16=new Train();
t16.trainId=116;
t16.trainName="CoastalExpress";
t16.source="Goa";
t16.destination="Mangalore";
t16.boggyCount=9;
t16.ticketPrice=540;

Boggy b16=new Boggy();
b16.boggyId=16;
b16.boggyType="AC";
b16.seatCount=60;
b16.color="SkyBlue";
b16.manufacturer="ICF";
b16.weight=38.4;
t16.boggy=b16;


Train t17=new Train();
t17.trainId=117;
t17.trainName="CityExpress";
t17.source="Surat";
t17.destination="Ahmedabad";
t17.boggyCount=10;
t17.ticketPrice=300;

Boggy b17=new Boggy();
b17.boggyId=17;
b17.boggyType="ChairCar";
b17.seatCount=80;
b17.color="Grey";
b17.manufacturer="BEML";
b17.weight=39.9;
t17.boggy=b17;


Train t18=new Train();
t18.trainId=118;
t18.trainName="HolidaySpecial";
t18.source="Delhi";
t18.destination="Manali";
t18.boggyCount=14;
t18.ticketPrice=1300;

Boggy b18=new Boggy();
b18.boggyId=18;
b18.boggyType="Sleeper";
b18.seatCount=70;
b18.color="Blue";
b18.manufacturer="ICF";
b18.weight=41.6;
t18.boggy=b18;


Train t19=new Train();
t19.trainId=119;
t19.trainName="TouristExpress";
t19.source="Jaipur";
t19.destination="Udaipur";
t19.boggyCount=8;
t19.ticketPrice=480;

Boggy b19=new Boggy();
b19.boggyId=19;
b19.boggyType="AC";
b19.seatCount=60;
b19.color="Golden";
b19.manufacturer="RWF";
b19.weight=37.6;
t19.boggy=b19;


Train t20=new Train();
t20.trainId=120;
t20.trainName="HillQueen";
t20.source="Kalka";
t20.destination="Shimla";
t20.boggyCount=6;
t20.ticketPrice=300;

Boggy b20=new Boggy();
b20.boggyId=20;
b20.boggyType="ToyCoach";
b20.seatCount=40;
b20.color="Red";
b20.manufacturer="ICF";
b20.weight=25.2;
t20.boggy=b20;


t1.getBoggyDetails();
t2.getBoggyDetails();
t3.getBoggyDetails();
t4.getBoggyDetails();
t5.getBoggyDetails();
t6.getBoggyDetails();
t7.getBoggyDetails();
t8.getBoggyDetails();
t9.getBoggyDetails();
t10.getBoggyDetails();
t11.getBoggyDetails();
t12.getBoggyDetails();
t13.getBoggyDetails();
t14.getBoggyDetails();
t15.getBoggyDetails();
t16.getBoggyDetails();
t17.getBoggyDetails();
t18.getBoggyDetails();
t19.getBoggyDetails();
t20.getBoggyDetails();

}
}