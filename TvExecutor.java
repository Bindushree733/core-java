class TvExecutor{

	public static void main(String[] args){

	Tv tv1=new Tv();
	tv1.tvId=1;
	tv1.brand="Samsung";
	tv1.model="Neo QLED";
	tv1.size=55;
	tv1.displayType="LED";
	tv1.resolution="4K";
	tv1.price=80000;
	tv1.rating=5;

	Channel ch1=new Channel();
	ch1.channelId=101;
	ch1.channelName="Star Sports";
	ch1.category="Sports";
	ch1.language="English";
	ch1.channelNumber=201;
	ch1.owner="Disney";
	ch1.subscriptionPrice=25;
	ch1.hd=true;

	tv1.channel=ch1;


	Tv tv2=new Tv();
	tv2.tvId=2;
	tv2.brand="Sony";
	tv2.model="Bravia";
	tv2.size=50;
	tv2.displayType="LED";
	tv2.resolution="4K";
	tv2.price=75000;
	tv2.rating=5;

	Channel ch2=new Channel();
	ch2.channelId=102;
	ch2.channelName="Discovery";
	ch2.category="Education";
	ch2.language="English";
	ch2.channelNumber=301;
	ch2.owner="Discovery Inc";
	ch2.subscriptionPrice=20;
	ch2.hd=true;

	tv2.channel=ch2;


	Tv tv3=new Tv();
	tv3.tvId=3;
	tv3.brand="LG";
	tv3.model="OLED C2";
	tv3.size=48;
	tv3.displayType="OLED";
	tv3.resolution="4K";
	tv3.price=90000;
	tv3.rating=5;

	Channel ch3=new Channel();
	ch3.channelId=103;
	ch3.channelName="National Geographic";
	ch3.category="Documentary";
	ch3.language="English";
	ch3.channelNumber=302;
	ch3.owner="Disney";
	ch3.subscriptionPrice=22;
	ch3.hd=true;

	tv3.channel=ch3;


	Tv tv4=new Tv();
	tv4.tvId=4;
	tv4.brand="Panasonic";
	tv4.model="Viera";
	tv4.size=43;
	tv4.displayType="LED";
	tv4.resolution="Full HD";
	tv4.price=45000;
	tv4.rating=4;

	Channel ch4=new Channel();
	ch4.channelId=104;
	ch4.channelName="Zee TV";
	ch4.category="Entertainment";
	ch4.language="Hindi";
	ch4.channelNumber=101;
	ch4.owner="Zee Network";
	ch4.subscriptionPrice=18;
	ch4.hd=true;

	tv4.channel=ch4;


	Tv tv5=new Tv();
	tv5.tvId=5;
	tv5.brand="OnePlus";
	tv5.model="Y Series";
	tv5.size=40;
	tv5.displayType="LED";
	tv5.resolution="Full HD";
	tv5.price=30000;
	tv5.rating=4;

	Channel ch5=new Channel();
	ch5.channelId=105;
	ch5.channelName="Cartoon Network";
	ch5.category="Kids";
	ch5.language="English";
	ch5.channelNumber=401;
	ch5.owner="Warner Bros";
	ch5.subscriptionPrice=15;
	ch5.hd=true;

	tv5.channel=ch5;
	
		Tv tv6=new Tv();
	tv6.tvId=6;
	tv6.brand="TCL";
	tv6.model="QLED Pro";
	tv6.size=55;
	tv6.displayType="QLED";
	tv6.resolution="4K";
	tv6.price=60000;
	tv6.rating=4;

	Channel ch6=new Channel();
	ch6.channelId=106;
	ch6.channelName="Sony Sports";
	ch6.category="Sports";
	ch6.language="English";
	ch6.channelNumber=202;
	ch6.owner="Sony";
	ch6.subscriptionPrice=24;
	ch6.hd=true;

	tv6.channel=ch6;


	Tv tv7=new Tv();
	tv7.tvId=7;
	tv7.brand="MI";
	tv7.model="X Series";
	tv7.size=50;
	tv7.displayType="LED";
	tv7.resolution="4K";
	tv7.price=45000;
	tv7.rating=4;

	Channel ch7=new Channel();
	ch7.channelId=107;
	ch7.channelName="HBO";
	ch7.category="Movies";
	ch7.language="English";
	ch7.channelNumber=501;
	ch7.owner="Warner";
	ch7.subscriptionPrice=30;
	ch7.hd=true;

	tv7.channel=ch7;


	Tv tv8=new Tv();
	tv8.tvId=8;
	tv8.brand="Philips";
	tv8.model="Ambilight";
	tv8.size=55;
	tv8.displayType="LED";
	tv8.resolution="4K";
	tv8.price=70000;
	tv8.rating=4;

	Channel ch8=new Channel();
	ch8.channelId=108;
	ch8.channelName="Star Movies";
	ch8.category="Movies";
	ch8.language="English";
	ch8.channelNumber=502;
	ch8.owner="Disney";
	ch8.subscriptionPrice=28;
	ch8.hd=true;

	tv8.channel=ch8;


	Tv tv9=new Tv();
	tv9.tvId=9;
	tv9.brand="Realme";
	tv9.model="Smart TV S";
	tv9.size=43;
	tv9.displayType="LED";
	tv9.resolution="Full HD";
	tv9.price=28000;
	tv9.rating=4;

	Channel ch9=new Channel();
	ch9.channelId=109;
	ch9.channelName="Nickelodeon";
	ch9.category="Kids";
	ch9.language="English";
	ch9.channelNumber=402;
	ch9.owner="Viacom";
	ch9.subscriptionPrice=16;
	ch9.hd=true;

	tv9.channel=ch9;


	Tv tv10=new Tv();
	tv10.tvId=10;
	tv10.brand="Hisense";
	tv10.model="U7";
	tv10.size=65;
	tv10.displayType="QLED";
	tv10.resolution="4K";
	tv10.price=85000;
	tv10.rating=5;

	Channel ch10=new Channel();
	ch10.channelId=110;
	ch10.channelName="BBC";
	ch10.category="News";
	ch10.language="English";
	ch10.channelNumber=601;
	ch10.owner="BBC";
	ch10.subscriptionPrice=20;
	ch10.hd=true;

	tv10.channel=ch10;


	Tv tv11=new Tv();
	tv11.tvId=11;
	tv11.brand="Sharp";
	tv11.model="Aquos";
	tv11.size=50;
	tv11.displayType="LED";
	tv11.resolution="4K";
	tv11.price=55000;
	tv11.rating=4;

	Channel ch11=new Channel();
	ch11.channelId=111;
	ch11.channelName="CNN";
	ch11.category="News";
	ch11.language="English";
	ch11.channelNumber=602;
	ch11.owner="CNN";
	ch11.subscriptionPrice=22;
	ch11.hd=true;

	tv11.channel=ch11;


	Tv tv12=new Tv();
	tv12.tvId=12;
	tv12.brand="Vu";
	tv12.model="Premium TV";
	tv12.size=55;
	tv12.displayType="LED";
	tv12.resolution="4K";
	tv12.price=50000;
	tv12.rating=4;

	Channel ch12=new Channel();
	ch12.channelId=112;
	ch12.channelName="Animal Planet";
	ch12.category="Documentary";
	ch12.language="English";
	ch12.channelNumber=303;
	ch12.owner="Discovery";
	ch12.subscriptionPrice=21;
	ch12.hd=true;

	tv12.channel=ch12;


	Tv tv13=new Tv();
	tv13.tvId=13;
	tv13.brand="Kodak";
	tv13.model="Smart LED";
	tv13.size=43;
	tv13.displayType="LED";
	tv13.resolution="Full HD";
	tv13.price=25000;
	tv13.rating=3;

	Channel ch13=new Channel();
	ch13.channelId=113;
	ch13.channelName="History TV18";
	ch13.category="History";
	ch13.language="English";
	ch13.channelNumber=304;
	ch13.owner="A&E";
	ch13.subscriptionPrice=20;
	ch13.hd=true;

	tv13.channel=ch13;


	Tv tv14=new Tv();
	tv14.tvId=14;
	tv14.brand="Haier";
	tv14.model="Bezel Less";
	tv14.size=50;
	tv14.displayType="LED";
	tv14.resolution="4K";
	tv14.price=42000;
	tv14.rating=4;

	Channel ch14=new Channel();
	ch14.channelId=114;
	ch14.channelName="Zee Cinema";
	ch14.category="Movies";
	ch14.language="Hindi";
	ch14.channelNumber=503;
	ch14.owner="Zee";
	ch14.subscriptionPrice=18;
	ch14.hd=true;

	tv14.channel=ch14;


	Tv tv15=new Tv();
	tv15.tvId=15;
	tv15.brand="Onida";
	tv15.model="Fire TV";
	tv15.size=43;
	tv15.displayType="LED";
	tv15.resolution="Full HD";
	tv15.price=27000;
	tv15.rating=3;

	Channel ch15=new Channel();
	ch15.channelId=115;
	ch15.channelName="Colors TV";
	ch15.category="Entertainment";
	ch15.language="Hindi";
	ch15.channelNumber=102;
	ch15.owner="Viacom";
	ch15.subscriptionPrice=17;
	ch15.hd=true;

	tv15.channel=ch15;
	
		Tv tv16=new Tv();
	tv16.tvId=16;
	tv16.brand="Motorola";
	tv16.model="Revou";
	tv16.size=55;
	tv16.displayType="LED";
	tv16.resolution="4K";
	tv16.price=48000;
	tv16.rating=4;

	Channel ch16=new Channel();
	ch16.channelId=116;
	ch16.channelName="Star Plus";
	ch16.category="Entertainment";
	ch16.language="Hindi";
	ch16.channelNumber=103;
	ch16.owner="Disney";
	ch16.subscriptionPrice=18;
	ch16.hd=true;

	tv16.channel=ch16;


	Tv tv17=new Tv();
	tv17.tvId=17;
	tv17.brand="Blaupunkt";
	tv17.model="CyberSound";
	tv17.size=50;
	tv17.displayType="LED";
	tv17.resolution="4K";
	tv17.price=46000;
	tv17.rating=4;

	Channel ch17=new Channel();
	ch17.channelId=117;
	ch17.channelName="Sony TV";
	ch17.category="Entertainment";
	ch17.language="Hindi";
	ch17.channelNumber=104;
	ch17.owner="Sony";
	ch17.subscriptionPrice=19;
	ch17.hd=true;

	tv17.channel=ch17;


	Tv tv18=new Tv();
	tv18.tvId=18;
	tv18.brand="Sansui";
	tv18.model="Ultra HD";
	tv18.size=43;
	tv18.displayType="LED";
	tv18.resolution="4K";
	tv18.price=30000;
	tv18.rating=3;

	Channel ch18=new Channel();
	ch18.channelId=118;
	ch18.channelName="MTV";
	ch18.category="Music";
	ch18.language="English";
	ch18.channelNumber=701;
	ch18.owner="Viacom";
	ch18.subscriptionPrice=15;
	ch18.hd=true;

	tv18.channel=ch18;


	Tv tv19=new Tv();
	tv19.tvId=19;
	tv19.brand="Thomson";
	tv19.model="Smart Android";
	tv19.size=40;
	tv19.displayType="LED";
	tv19.resolution="Full HD";
	tv19.price=24000;
	tv19.rating=3;

	Channel ch19=new Channel();
	ch19.channelId=119;
	ch19.channelName="NDTV";
	ch19.category="News";
	ch19.language="English";
	ch19.channelNumber=603;
	ch19.owner="NDTV";
	ch19.subscriptionPrice=14;
	ch19.hd=true;

	tv19.channel=ch19;


	Tv tv20=new Tv();
	tv20.tvId=20;
	tv20.brand="LG";
	tv20.model="NanoCell";
	tv20.size=65;
	tv20.displayType="Nano LED";
	tv20.resolution="8K";
	tv20.price=150000;
	tv20.rating=5;

	Channel ch20=new Channel();
	ch20.channelId=120;
	ch20.channelName="Times Now";
	ch20.category="News";
	ch20.language="English";
	ch20.channelNumber=604;
	ch20.owner="Times Group";
	ch20.subscriptionPrice=16;
	ch20.hd=true;

	tv20.channel=ch20;
	
	tv1.getChannelDetails();
tv2.getChannelDetails();
tv3.getChannelDetails();
tv4.getChannelDetails();
tv5.getChannelDetails();
tv6.getChannelDetails();
tv7.getChannelDetails();
tv8.getChannelDetails();
tv9.getChannelDetails();
tv10.getChannelDetails();
tv11.getChannelDetails();
tv12.getChannelDetails();
tv13.getChannelDetails();
tv14.getChannelDetails();
tv15.getChannelDetails();
tv16.getChannelDetails();
tv17.getChannelDetails();
tv18.getChannelDetails();
tv19.getChannelDetails();
tv20.getChannelDetails();
	}
}
